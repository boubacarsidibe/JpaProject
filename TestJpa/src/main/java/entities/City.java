package entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;

@Entity
@Table(name = "city", catalog = "client")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id")
    private Integer cityId;
    @Column(name = "city", nullable = false, length = 50)
    private String city;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;
    @Column(name = "last_update", insertable = false, updatable = false)
    private Timestamp lastUpdate;
    public Timestamp getLastUpdate() { return lastUpdate; }
    public Integer getCityId() { return cityId; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }
}
