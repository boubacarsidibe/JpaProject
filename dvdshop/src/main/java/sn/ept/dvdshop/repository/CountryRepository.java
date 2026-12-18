package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Country;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
