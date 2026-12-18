package entities;

import java.io.Serializable;
import java.util.Objects;

/** Cle primaire composee (film_id, category_id) de la table film_category. */
public class FilmCategoryId implements Serializable {
    private Integer filmId;
    private Integer categoryId;

    public FilmCategoryId() { }
    public FilmCategoryId(Integer filmId, Integer categoryId) { this.filmId = filmId; this.categoryId = categoryId; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FilmCategoryId)) return false;
        FilmCategoryId that = (FilmCategoryId) o;
        return Objects.equals(filmId, that.filmId) && Objects.equals(categoryId, that.categoryId);
    }
    @Override public int hashCode() { return Objects.hash(filmId, categoryId); }
}
