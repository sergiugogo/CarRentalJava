package repo;

import domain.Identifiable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MemoryRepository<ID, T extends Identifiable> implements IRepository<ID, T> {
    protected Map<ID, T> elements;

    public MemoryRepository() {
        this.elements = new HashMap<>();
    }

    @Override
    public void add(ID id, T entity) throws RepositoryException {
        if (this.elements.containsKey(id)) {
            throw new RepositoryException("Entity with ID " + id + " already exists");
        }
        this.elements.put(id, entity);
    }

    @Override
    public Optional<T> delete(ID id) {
        return Optional.ofNullable(this.elements.remove(id));
    }

    @Override
    public void modify(ID id, T entity) throws RepositoryException {
        if (!this.elements.containsKey(id)) {
            throw new RepositoryException("Entity with ID " + id + " does not exist");
        }
        this.elements.put(id, entity);
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(this.elements.get(id));
    }

    @Override
    public Iterable<T> getAll() {
        return this.elements.values();
    }
}
