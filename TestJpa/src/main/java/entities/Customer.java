package entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;

@Entity
@Table(name = "customer", catalog = "client")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Integer customerId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;
    @Column(name = "email", length = 50)
    private String email;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
    @Column(name = "active", nullable = false)
    private Boolean active;
    @Column(name = "create_date", nullable = false)
    private LocalDateTime createDate;
    @Column(name = "last_update", insertable = false, updatable = false)
    private Timestamp lastUpdate;
    public Timestamp getLastUpdate() { return lastUpdate; }
    public Integer getCustomerId() { return customerId; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Boolean getActive() { return active; }
    public LocalDateTime getCreateDate() { return createDate; }
}
