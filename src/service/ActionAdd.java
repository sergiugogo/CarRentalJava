package service;

import domain.Identifiable;
import repo.RepositoryException;
import repo.IRepository;

public class ActionAdd<ID, T extends Identifiable> implements IAction<T>{
    private IRepository<ID, T> repo;
    private T entity;

    public ActionAdd(IRepository<ID, T> repo , T entity){
        this.repo = repo;
        this.entity = entity;

    }

    @Override
    public void executeUndo() throws RepositoryException{
        repo.delete((ID) entity.getID());
    }

    @Override
    public void executeRedo() throws RepositoryException{
        repo.add((ID) entity.getID(), entity);
    }

}
