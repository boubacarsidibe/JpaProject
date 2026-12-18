package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "language")
@Getter @Setter
public class Language extends BaseEntity {
    @Column(nullable = false, unique = true, length = 40)
    private String name;
}
