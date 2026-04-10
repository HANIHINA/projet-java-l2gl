package sn.hina.l2gl.app.model;

@SuppressWarnings("unchecked")
public class InMemoryCrud<T extends Identifiable> implements Crud<T> {

    private final T[] data;
    private int taille;

    public InMemoryCrud(int size) {
        data = (T[]) new Identifiable[size];
        taille = 0;
    }

    @Override
    public void create(T obj) {
        if (obj == null)
            throw new IllegalArgumentException("Objet null interdit");

        if (read(obj.identifiant()) != null)
            throw new IllegalArgumentException("ID déjà existant");

        data[taille++] = obj;
    }

    @Override
    public T read(String id) {
        for (int i = 0; i < taille; i++) {
            if (data[i].identifiant().equals(id))
                return data[i];
        }
        return null;
    }

    @Override
    public void update(T obj) {
        delete(obj.identifiant());
        create(obj);
    }

    @Override
    public void delete(String id) {
        for (int i = 0; i < taille; i++) {
            if (data[i].identifiant().equals(id)) {
                data[i] = data[taille - 1];
                data[taille - 1] = null;
                taille--;
                return;
            }
        }
    }

    @Override
    public T[] findAll() {
        return data;
    }
}