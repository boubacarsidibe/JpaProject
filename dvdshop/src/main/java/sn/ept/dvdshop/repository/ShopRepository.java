package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Shop;

public interface ShopRepository extends JpaRepository<Shop, Long> {
}
