package service;

import domain.Identifiable;
import repo.IRepository;
import repo.RepositoryException;

public class ActionRemove<ID, T extends Identifiable> implements IAction<T> {
    private IRepository<ID, T> repo;
    private T entity;

    public ActionRemove(IRepository<ID, T> repo, T entity) {
        this.repo = repo;
        this.entity = entity;
    }

    @Override
    public void executeUndo() throws RepositoryException {
        repo.add((ID) entity.getID(), entity);
    }

    @Override
    public void executeRedo() throws RepositoryException {
        repo.delete((ID) entity.getID());
    }
}
