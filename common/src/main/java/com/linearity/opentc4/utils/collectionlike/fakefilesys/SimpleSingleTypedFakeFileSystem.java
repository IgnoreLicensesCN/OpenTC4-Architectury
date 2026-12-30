package com.linearity.opentc4.utils.collectionlike.fakefilesys;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.Function;
import java.util.function.Supplier;

public class SimpleSingleTypedFakeFileSystem<StoredItem>
        implements
        IWriteableSingleTypedFakeFileSystem<StoredItem, SimpleSingleTypedFakeFileSystem<StoredItem>> {

    private final Map<String, StoredItem> files;
    private final Map<String, SimpleSingleTypedFakeFileSystem<StoredItem>> folders;
    public final Map<String, StoredItem> filesView;
    public final Map<String, SimpleSingleTypedFakeFileSystem<StoredItem>> foldersView;
    public SimpleSingleTypedFakeFileSystem(){
        this(ConcurrentSkipListMap::new, ConcurrentSkipListMap::new);
    }
    public SimpleSingleTypedFakeFileSystem(
            Supplier<Map<String, StoredItem>> filesMapSupplier,
            Supplier<Map<String, SimpleSingleTypedFakeFileSystem<StoredItem>>> foldersMapSupplier
    ) {
        this.files = filesMapSupplier.get();
        this.folders = foldersMapSupplier.get();
        this.filesView = Collections.unmodifiableMap(this.files);
        this.foldersView = Collections.unmodifiableMap(this.folders);
        this.computeIfAbsentFunction = fName -> new SimpleSingleTypedFakeFileSystem<>(filesMapSupplier, foldersMapSupplier);
    }

    @Override
    public @Nullable StoredItem getFile(String fileName) {
        return files.get(fileName);
    }

    @Override
    public @Nullable SimpleSingleTypedFakeFileSystem<StoredItem> getFolderReadable(String folderName) {
        return folders.get(folderName);
    }

    private final Function<String, SimpleSingleTypedFakeFileSystem<StoredItem>> computeIfAbsentFunction;
    public @NotNull SimpleSingleTypedFakeFileSystem<StoredItem> getOrCreateFolderReadable(String folderName) {
        return folders.computeIfAbsent(
                folderName,
                computeIfAbsentFunction
        );
    }

    @Override
    public Collection<StoredItem> getFiles() {
        return filesView.values();
    }
    @Override
    public Collection<SimpleSingleTypedFakeFileSystem<StoredItem>> getFoldersReadable(){
        return foldersView.values();
    }

    @Override
    public void putFile(String fileName, StoredItem value) {
        files.put(fileName, value);
    }

    public void putFile(String[] path, StoredItem value) {
        if (path.length == 0) {
            throw new IllegalArgumentException("path must not be empty");
        }
        var currentFolder = this;
        for (int i = 0; i < path.length - 1; i++) {
            currentFolder = currentFolder.getOrCreateFolderReadable(path[i]);
        }
        currentFolder.putFile(path[path.length - 1], value);
    }

    @Override
    public void putFolder(String folderName, SimpleSingleTypedFakeFileSystem<StoredItem> value) {
        folders.put(folderName,value);
    }

    @Override
    public void clear() {
        files.clear();
        folders.clear();
    }

    public static boolean LOG_FULLY = false;
    @Override
    public String toString() {
        if (LOG_FULLY) {
            return "SimpleSingleTypedFakeFileSystem{" +
                    "files=" + files +
                    ", folders=" + folders +
                    '}';
        }
        return super.toString();
    }
}
