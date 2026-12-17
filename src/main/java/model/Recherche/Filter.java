package model.Recherche;

@FunctionalInterface
public interface Filter<T> {

    public boolean matches(T obj);

}
