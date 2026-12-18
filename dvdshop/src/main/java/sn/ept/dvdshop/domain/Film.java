package sn.ept.dvdshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/** Catalogue partage par toutes les boutiques. Plus de table film_text dupliquee par triggers. */
@Entity
@Table(name = "film")
@Getter @Setter
public class Film extends BaseEntity {
    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer releaseYear;

    private Integer lengthMinutes;

    @Column(nullable = false)
    private int rentalDurationDays = 3;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal rentalRate = BigDecimal.ZERO;

    @Column(nullable = false, precision = 7, scale = 2)
    private BigDecimal replacementCost = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Rating rating;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "language_id")
    private Language language;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "original_language_id")
    private Language originalLanguage;

    /** Remplace le SET MySQL special_features par une table de valeurs portable. */
    @ElementCollection
    @CollectionTable(name = "film_special_feature", joinColumns = @JoinColumn(name = "film_id"))
    @Column(name = "feature", length = 40)
    private Set<String> specialFeatures = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_actor",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_category",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id"))
    private Set<Category> categories = new HashSet<>();
}
