package repo;

import domain.Identifiable;
import filter.AbstractFilter;
import java.util.ArrayList;
import java.util.List;

public class    FilteredRepository<ID, T extends Identifiable> extends MemoryRepository<ID, T> {
    private AbstractFilter<T> filter;

    public FilteredRepository() {
        super();
        this.filter = null;
    }

    public void setFilter(AbstractFilter<T> filter) {
        this.filter = filter;
    }

    public AbstractFilter<T> getFilter() {
        return this.filter;
    }

    @Override
    public Iterable<T> getAll() {
        if (this.filter == null) {
            return super.getAll();
        }

        List<T> result = new ArrayList<>();
        for (T entity : super.getAll()) {
            if (this.filter.accept(entity)) {
                result.add(entity);
            }
        }
        return result;
    }
}
