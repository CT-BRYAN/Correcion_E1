package ec.edu.uce.com.vehiculos.infraestructure.persistence.repository;

import ec.edu.uce.com.vehiculos.domain.model.Auditoria;
import ec.edu.uce.com.vehiculos.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Auditoria auditoria) {
        this.entityManager.persist(auditoria);

    }

}
