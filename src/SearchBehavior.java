public interface SearchBehavior<T, S> {
    // T is the object that contains the data
    // S is the search value
    boolean search(T obj, S v);
}
