package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
