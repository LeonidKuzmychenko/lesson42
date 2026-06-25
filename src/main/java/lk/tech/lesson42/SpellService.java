package lk.tech.lesson42;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service

@RequiredArgsConstructor
public class SpellService {

    private final SpellRepository spellRepository;

    @Transactional(isolation = Isolation.REPEATABLE_READ, readOnly = true, propagation = Propagation.NESTED)
    public Page<SpellEntity> findAll(Pageable pageable) {
        return spellRepository.findAll(pageable);
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public List<SpellEntity> findByElement(String element) {

        Specification<SpellEntity> specification = (entity, query, cb) -> cb.equal(entity.get("element"), element);


        return spellRepository.findAll(specification);
    }
}
