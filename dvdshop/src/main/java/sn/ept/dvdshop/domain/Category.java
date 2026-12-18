package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "category")
@Getter @Setter
public class Category extends BaseEntity {
    @Column(nullable = false, unique = true, length = 40)
    private String name;
}
