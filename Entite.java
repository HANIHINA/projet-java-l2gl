package sn.hina.l2gl.app.model;

public abstract class Entite {
    private final Long id;

    public Entite(Long id) {
        if (id == null || id <= 0)
            throw new IllegalArgumentException("ID invalide");
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public abstract String afficher();
}