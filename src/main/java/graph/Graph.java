package graph;

public interface Graph<T> {

    Set<T> vertices();

    Set<T> neighboursOf(T vertex);

}
