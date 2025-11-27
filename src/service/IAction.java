package service;
import repo.RepositoryException;

public interface IAction<T> {
    void executeUndo() throws RepositoryException;
    void executeRedo() throws RepositoryException;

}
