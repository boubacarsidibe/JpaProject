package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}
