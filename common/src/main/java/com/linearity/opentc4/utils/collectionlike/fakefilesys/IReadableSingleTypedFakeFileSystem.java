package com.linearity.opentc4.utils.collectionlike.fakefilesys;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public interface IReadableSingleTypedFakeFileSystem<StoredItem, ReadableType extends IReadableSingleTypedFakeFileSystem<StoredItem, ReadableType>> {
    @Nullable StoredItem getFile(String fileName);

    @Nullable IReadableSingleTypedFakeFileSystem<StoredItem, ReadableType> getFolderReadable(String folderName);

    Collection<StoredItem> getFiles();

    Collection<ReadableType> getFoldersReadable();

    Pattern PATH_SPLITTER = Pattern.compile("[:/]");
    static <S> void handleItemsWithWildcardInPath(
            IReadableSingleTypedFakeFileSystem<S,? extends IReadableSingleTypedFakeFileSystem<S,?>> rootFolder,
            String path,
            Consumer<S> handleWith){
        handleItemsWithWildcardInPath(rootFolder,PATH_SPLITTER.split(path),handleWith);
    }
    static <S> void handleItemsWithWildcardInPath(
            IReadableSingleTypedFakeFileSystem<S,? extends IReadableSingleTypedFakeFileSystem<S,?>> rootFolder,
            String[] path, Consumer<S> handleWith){
        handleItemsWithWildcardInPath(rootFolder,path,0,handleWith);
    }
    //recursive call...well i dont think there should be soooooo many folders makes it deep
    static <S> void handleItemsWithWildcardInPath(
            IReadableSingleTypedFakeFileSystem<S,? extends IReadableSingleTypedFakeFileSystem<S,?>> currentFolder,
            String[] path,int fromIndex, Consumer<S> handleWith
    ){
        if (path.length == 0){
            throw new IllegalArgumentException("path must not be empty");
        }
        if (fromIndex >= path.length){
            OpenTC4.RESOURCE_MANAGER_LOGGER.warn("failed to parse path for {},reason:out of bound", Arrays.toString(path));
            return;
        }
        Objects.checkIndex(fromIndex, path.length);
        var current = path[fromIndex];
        if (fromIndex == path.length - 1){
            if ("*".equals(current)){
                currentFolder.getFiles().forEach(handleWith);
            }else {
                var file = currentFolder.getFile(current);
                if (file != null){
                    handleWith.accept(file);
                }
            }
        } else {
            if ("*".equals(current)){
                for (var folder:currentFolder.getFoldersReadable()){
                    handleItemsWithWildcardInPath(folder,path,fromIndex+1,handleWith);
                }
            } else {
                var folder = currentFolder.getFolderReadable(current);
                if (folder != null) {
                    handleItemsWithWildcardInPath(folder, path, fromIndex + 1, handleWith);
                }
            }
        }
    }
}
