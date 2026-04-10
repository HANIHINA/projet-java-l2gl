package sn.hina.l2gl.app.model;

public class Vehicule extends Entite implements Identifiable {
    private String marque;
    private int km;

    public Vehicule(Long id, String marque, int km) {
        super(id);
        if (marque == null || marque.isEmpty())
            throw new IllegalArgumentException("Marque invalide");
        this.marque = marque;
        this.km = km;
    }

    @Override
    public String identifiant() {
        return getId().toString();
    }

    @Override
    public String afficher() {
        return "Vehicule ID=" + getId() + ", marque=" + marque + ", km=" + km;
    }

    public int getKm() {
        return km;
    }

    public String getMarque() {
        return marque;
    }
