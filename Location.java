package sn.hina.l2gl.app;

import sn.hina.l2gl.app.model.*;
import java.time.LocalDate;
import java.util.Optional;

public class Location {

    public static void main(String[] args) {

        Vehicule v1 = new Vehicule(1L, "Toyota", 10000);
        Vehicule v2 = new Vehicule(2L, "BMW", 20000);

        System.out.println(v1.afficher());
        System.out.println(v2.afficher());

        InMemoryCrud<Vehicule> crud = new InMemoryCrud<>(5);

        crud.create(v1);
        crud.create(v2);

        System.out.println("Read: " + crud.read("1"));

        Optional<Vehicule> opt = Utils.readOpt(crud, "1");

        opt.ifPresent(v -> System.out.println("Trouvé: " + v.afficher()));

        Vehicule def = opt.orElse(new Vehicule(99L, "Default", 0));

        try {
            Utils.readOpt(crud, "10")
                .orElseThrow(() -> new RuntimeException("Non trouvé"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        LigneRapport r = new LigneRapport("1", v1.getMarque(), v1.getKm());
        System.out.println("Rapport: " + r);

        Location loc = new Location(LocalDate.now());
        loc.terminer(LocalDate.now().plusDays(3));

        System.out.println("Durée location: " + loc.dureeJours());
    }
}
