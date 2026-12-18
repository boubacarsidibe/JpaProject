package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.City;

public interface CityRepository extends JpaRepository<City, Long> {
}
