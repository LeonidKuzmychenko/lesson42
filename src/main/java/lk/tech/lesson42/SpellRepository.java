package lk.tech.lesson42;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpellRepository extends JpaRepository<SpellEntity, Long>, JpaSpecificationExecutor<SpellEntity> {

    List<SpellEntity> findSpellEntitiesByElementEndsWith(String elementPart);

//    @Query("from SpellEntity s where s.element = :element")
//    @Query(value = "select * from spells s where s.element = :element", nativeQuery = true)
//    List<SpellEntity> findByElement(@Param("element") String element);
}
