package service;

import domain.Identifiable;
import repo.RepositoryException;
import repo.IRepository;


public class ActionUpdate<ID, T extends Identifiable> implements IAction<T> {
    private IRepository<ID, T> repo;
    private T newEntity;
    private T oldEntity;

    public ActionUpdate(IRepository<ID, T> repo, T entity, T oldEntity) {
        this.repo  = repo;
        this.newEntity = entity;
        this.oldEntity = oldEntity;
    }


    @Override
    public void executeUndo() throws RepositoryException {
        repo.modify((ID)oldEntity.getID(), oldEntity);
    }

    @Override
    public void executeRedo() throws RepositoryException {
        repo.modify((ID)newEntity.getID(), newEntity);
    }
}
