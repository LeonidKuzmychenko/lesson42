package lk.tech.lesson42;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "spells")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class SpellEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = false, nullable = false)
    private String element;

    @Column(unique = false, nullable = true)
    private Integer damage;
}