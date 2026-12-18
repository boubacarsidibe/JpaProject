package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
