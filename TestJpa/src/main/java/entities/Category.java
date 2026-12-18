package entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "category", catalog = "stock")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Short categoryId;
    @Column(name = "name", nullable = false, length = 25)
    private String name;
    @Column(name = "last_update", nullable = false, insertable = false, updatable = false)
    private Timestamp lastUpdate;

    public Short getCategoryId() { return categoryId; }
    public void setCategoryId(Short categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Timestamp getLastUpdate() { return lastUpdate; }
}
