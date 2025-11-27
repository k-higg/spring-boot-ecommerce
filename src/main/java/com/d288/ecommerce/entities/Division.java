package com.d288.ecommerce.entities;

import lombok.*;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="divisions")

public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="division_id")
    private Long id;

    @Column(name="division")
    private String division_name;

    @CreationTimestamp
    @Column(name="create_date")
    private Date create_date;

    @UpdateTimestamp
    @Column(name="last_update")
    private Date last_update;

    @ManyToOne
    @JoinColumn(name="country_id")
    private Country country;

    @Column(name="country_id", insertable=false, updatable=false)
    private Long country_id;

    @OneToMany(mappedBy="division", cascade=CascadeType.ALL, fetch=FetchType.LAZY)
    private Set<Customer> customers;

    public void setCountry(Country country) {
        if(country != null) {
            this.country = country;
            this.country_id = country.getId();
        }
    }
}