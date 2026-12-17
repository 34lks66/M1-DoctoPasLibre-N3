package model.Recherche;

import java.util.ArrayList;
import java.util.List;

public class Recherche <T> {

    public List<T> filtrer(List<T> elements, Filter<T> filtre) {
        List<T> result = new ArrayList<>();
        for (T e : elements) {
            if (filtre.matches(e))
                result.add(e);
        }
        return result;
    }
}
