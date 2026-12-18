package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
