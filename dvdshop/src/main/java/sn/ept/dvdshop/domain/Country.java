package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "country")
@Getter @Setter
public class Country extends BaseEntity {
    @Column(nullable = false, unique = true, length = 80)
    private String name;
}
