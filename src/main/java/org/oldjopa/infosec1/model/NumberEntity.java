package org.oldjopa.infosec1.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "numbers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NumberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = 0L;

    @Column(name = "vl")
    private Integer value = 0;

    public NumberEntity(Integer value) {
        this.value = value;
    }
}