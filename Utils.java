package sn.hina.l2gl.app.model;

import java.util.Optional;

public class Utils {

    public static <T extends Identifiable> Optional<T> readOpt(InMemoryCrud<T> crud, String id) {
        return Optional.ofNullable(crud.read(id));
    }
}