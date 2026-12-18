package sn.ept.dvdshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.dvdshop.domain.Language;

public interface LanguageRepository extends JpaRepository<Language, Long> {
}
