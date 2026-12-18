package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Film;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
