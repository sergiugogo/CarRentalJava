package service;

import repo.RepositoryException;

import java.util.ArrayList;
import java.util.List;

public class MultipleAction implements IAction<Object> {
    private List<IAction<?>> actions;

    public MultipleAction() {
        this.actions = new ArrayList<>();
    }

    public MultipleAction(List<IAction<?>> actions) {
        this.actions = new ArrayList<>(actions);
    }

    public void addAction(IAction<?> action) {
        this.actions.add(action);
    }

    @Override
    public void executeUndo() throws RepositoryException {
        for (int i = actions.size() - 1; i >= 0; i--) {
            actions.get(i).executeUndo();
        }
    }

    @Override
    public void executeRedo() throws RepositoryException {
        for (IAction<?> action : actions) {
            action.executeRedo();
        }
    }
}
