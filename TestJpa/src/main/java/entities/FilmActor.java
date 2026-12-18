package entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;

@Entity
@Table(name = "film_actor", catalog = "stock")
@IdClass(FilmActorId.class)
public class FilmActor {
    @Id
    @Column(name = "actor_id")
    private Integer actorId;
    @Id
    @Column(name = "film_id")
    private Integer filmId;
    @Column(name = "last_update", insertable = false, updatable = false)
    private Timestamp lastUpdate;
    public Timestamp getLastUpdate() { return lastUpdate; }
    public Integer getActorId() { return actorId; }
    public void setActorId(Integer actorId) { this.actorId = actorId; }
    public Integer getFilmId() { return filmId; }
    public void setFilmId(Integer filmId) { this.filmId = filmId; }
}
