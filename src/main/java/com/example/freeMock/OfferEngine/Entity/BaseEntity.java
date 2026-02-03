package com.example.freeMock.OfferEngine.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_on")
    private Date createdOn;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_on")
    private Date updatedOn;

    @Column(name = "updated_by")
    private String updatedBy;

    @PrePersist
    public void onPersist() {
        Date d = new Date();
        this.setCreatedOn(d);
        this.setUpdatedOn(d);
    }

    @PreUpdate
    public void onUpdate() {
        this.setUpdatedOn(new Date());
    }
}
