package es.aragon.wupi.infrastructure.entity;

import javax.persistence.*; // IMPORTANTE: Esto habilita @Entity, @Table, @Id, etc.

@Entity
@Table(name = "USUARIOS")
public class UsuarioEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id; // Hibernate mapeará automáticamente ID (NUMBER)

    @Column(name = "NOMBRE")
    public String nombre;

    @Column(name = "APELLIDOS")
    public String apellidos;

    @Column(name = "DNI")
    public String dni;
}
