package ec.edu.uce.com.vehiculos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.com.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.com.vehiculos.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Vehiculo consultar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {

        this.entityManager.persist(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {

        this.entityManager.remove(this.consultar(id));

    }

    @Override
    public void actualizar(Vehiculo vehiculo) {

        this.entityManager.merge(vehiculo);
    }

    @Override
    public Vehiculo buscarPorPlacas(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        query.setParameter("placa", placa);
        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {

        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscraPrecioSuperior",
                Vehiculo.class);
        query.setParameter("precio", precio);
        return query.getResultList();

    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteriaQuery = criteriaBuilder.createQuery(Vehiculo.class);
        Root<Vehiculo> entidad = criteriaQuery.from(Vehiculo.class);

        List<Predicate> predicados = new ArrayList<>();
        if (marca != null) {
            Predicate condicionMarca = criteriaBuilder.equal(entidad.get("marca"), marca);
            predicados.add(condicionMarca);
        }
        if (modelo != null) {
            Predicate condicionModelo = criteriaBuilder.like(entidad.get("modelo"), "%" + modelo + "%");
            predicados.add(condicionModelo);
        }
        if (anioFabricacion != null) {
            Predicate condicionAnioFabricacion = criteriaBuilder.greaterThanOrEqualTo(entidad.get("anioFabricacion"),
                    anioFabricacion);
            predicados.add(condicionAnioFabricacion);
        }
        if (precioMaximo != null) {
            Predicate condicionPrecioMaximo = criteriaBuilder.lessThanOrEqualTo(entidad.get("precio"), precioMaximo);
            predicados.add(condicionPrecioMaximo);
        }

        criteriaQuery.select(entidad).where(predicados);

        TypedQuery<Vehiculo> mQuery = this.entityManager.createQuery(criteriaQuery);
        return mQuery.getResultList();
    }

}
