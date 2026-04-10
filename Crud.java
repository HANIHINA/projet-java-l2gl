package sn.hina.l2gl.app.model;

public interface Crud<T extends Identifiable> {
    void create(T obj);
    T read(String id);
    void update(T obj);
    void delete(String id);
    T[] findAll();
}