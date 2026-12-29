package com.linearity.opentc4.utils.collectionlike.fakefilesys;

public interface IWriteableSingleTypedFakeFileSystem<StoredItem, WriteableType
        extends IWriteableSingleTypedFakeFileSystem<StoredItem, WriteableType>>
        extends IReadableSingleTypedFakeFileSystem<StoredItem, WriteableType> {
    void putFile(String path, StoredItem fileName);

    void putFolder(String path, WriteableType folderName);

    //        Collection<StoredItem> getFiles();
//        @Nullable IWriteableSingleTypedFakeFileSystem<StoredItem> getFolderWriteable(String path);
//        Collection<? extends IWriteableSingleTypedFakeFileSystem<StoredItem>> getFoldersWriteable();
    void clear();
}
