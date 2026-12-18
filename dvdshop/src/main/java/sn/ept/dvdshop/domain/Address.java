package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "address")
@Getter @Setter
public class Address extends BaseEntity {
    @Column(nullable = false, length = 120)
    private String line1;

    @Column(length = 120)
    private String line2;

    @Column(length = 60)
    private String district;

    @Column(length = 15)
    private String postalCode;

    @Column(length = 30)
    private String phone;

    private Double latitude;
    private Double longitude;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id")
    private City city;
}
