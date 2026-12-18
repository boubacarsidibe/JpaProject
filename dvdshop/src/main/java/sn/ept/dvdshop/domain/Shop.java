package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Boutique : c'est la nouvelle entite qui permet de gerer plusieurs boutiques dans une seule base. */
@Entity
@Table(name = "shop")
@Getter @Setter
public class Shop extends BaseEntity {
    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address address;

    /** Responsable de la boutique : relation nullable pour casser la boucle shop <-> staff. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Staff manager;
}
