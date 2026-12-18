package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Client commun a toutes les boutiques (plus de store_id fige comme dans l'ancien modele). */
@Entity
@Table(name = "customer")
@Getter @Setter
public class Customer extends BaseEntity {
    @Column(nullable = false, length = 60)
    private String firstName;

    @Column(nullable = false, length = 60)
    private String lastName;

    @Column(unique = true, length = 120)
    private String email;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address address;

    /** Boutique ou le client s'est inscrit (information, non restrictive). */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "home_shop_id")
    private Shop homeShop;
}
