package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
