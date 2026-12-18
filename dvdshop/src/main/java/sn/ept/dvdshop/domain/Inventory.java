package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Un exemplaire physique d'un film dans une boutique donnee. */
@Entity
@Table(name = "inventory", indexes = @Index(columnList = "shop_id, film_id"))
@Getter @Setter
public class Inventory extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shop_id")
    private Shop shop;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id")
    private Film film;
}
