package entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;

@Entity
@Table(name = "address", catalog = "client")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Integer addressId;
    @Column(name = "address", nullable = false, length = 50)
    private String address;
    @Column(name = "address2", length = 50)
    private String address2;
    @Column(name = "district", nullable = false, length = 20)
    private String district;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;
    @Column(name = "postal_code", length = 10)
    private String postalCode;
    @Column(name = "phone", nullable = false, length = 20)
    private String phone;
    /** Colonne GEOMETRY de MySQL : lue comme octets, non modifiee par JPA. */
    @Column(name = "location", columnDefinition = "geometry", insertable = false, updatable = false)
    private byte[] location;
    @Column(name = "last_update", insertable = false, updatable = false)
    private Timestamp lastUpdate;
    public Timestamp getLastUpdate() { return lastUpdate; }
    public Integer getAddressId() { return addressId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getAddress2() { return address2; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
    public String getPostalCode() { return postalCode; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
