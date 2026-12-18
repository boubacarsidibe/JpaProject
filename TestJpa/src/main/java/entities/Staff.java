package entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;

@Entity
@Table(name = "staff", catalog = "boutique")
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id")
    private Integer staffId;
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
    @Column(name = "picture", columnDefinition = "blob")
    private byte[] picture;
    @Column(name = "email", length = 50)
    private String email;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;
    @Column(name = "active", nullable = false)
    private Boolean active;
    @Column(name = "username", nullable = false, length = 16)
    private String username;
    @Column(name = "password", length = 40)
    private String password;
    @Column(name = "last_update", insertable = false, updatable = false)
    private Timestamp lastUpdate;
    public Timestamp getLastUpdate() { return lastUpdate; }
    public Integer getStaffId() { return staffId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Address getAddress() { return address; }
    public String getEmail() { return email; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public Boolean getActive() { return active; }
    public String getUsername() { return username; }
}
