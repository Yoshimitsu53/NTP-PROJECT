package storage;

public interface Storable {
    void kaydet() throws StorageException;
        void yukle() throws StorageException;
}
