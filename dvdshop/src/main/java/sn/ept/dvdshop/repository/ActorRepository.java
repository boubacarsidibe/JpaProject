package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {
}
