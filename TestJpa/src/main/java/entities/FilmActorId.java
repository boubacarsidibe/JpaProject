package entities;

import java.io.Serializable;
import java.util.Objects;

/** Cle primaire composee (actor_id, film_id) de la table film_actor. */
public class FilmActorId implements Serializable {
    private Integer actorId;
    private Integer filmId;

    public FilmActorId() { }
    public FilmActorId(Integer actorId, Integer filmId) { this.actorId = actorId; this.filmId = filmId; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FilmActorId)) return false;
        FilmActorId that = (FilmActorId) o;
        return Objects.equals(actorId, that.actorId) && Objects.equals(filmId, that.filmId);
    }
    @Override public int hashCode() { return Objects.hash(actorId, filmId); }
}
