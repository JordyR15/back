package org.example.pruebaspring.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "sala_cine")
@Getter
@Setter
@SQLDelete(sql = "UPDATE sala_cine SET activo = false WHERE id_sala = ?")
@Where(clause = "activo = true")
public class SalaCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sala")
    private Integer id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "activo", nullable = false, columnDefinition = "boolean default true")
    private Boolean activo = true;

    @OneToMany(mappedBy = "salaCine")
    @JsonManagedReference("sala-ref")
    private Set<PeliculaSalacine> peliculaSalacines;
}
