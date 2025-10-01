package org.example.pruebaspring.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "pelicula")
@Getter
@Setter
@SQLDelete(sql = "UPDATE pelicula SET activo = false WHERE id_pelicula = ?")
@Where(clause = "activo = true")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pelicula")
    private Integer id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "duracion")
    private Integer duracion;

    @Column(name = "activo", nullable = false, columnDefinition = "boolean default true")
    private Boolean activo = true;

    @OneToMany(mappedBy = "pelicula")
    @JsonManagedReference("pelicula-ref")
    private Set<PeliculaSalacine> peliculaSalacines;
}
