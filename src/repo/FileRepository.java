package repo;

import domain.Identifiable;
import java.util.Optional;

public abstract class FileRepository<ID, T extends Identifiable> extends MemoryRepository<ID, T> {
    protected String FileName;
    protected abstract void readFromFile();
    protected abstract void writeToFile();

    public FileRepository(String FileName) {
        super();
        this.FileName = FileName;
        readFromFile();
    }

    @Override
    public void add(ID id, T elem) throws RepositoryException {
        super.add(id, elem);
        writeToFile();
    }

    @Override
    public Optional<T> delete(ID id) {
        Optional<T> deleted = super.delete(id);
        if (deleted.isPresent()) {
            writeToFile();
        }
        return deleted;
    }

    @Override
    public void modify(ID id, T elem) throws RepositoryException {
        super.modify(id, elem);
        writeToFile();
    }
}
