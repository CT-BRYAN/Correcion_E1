package ec.edu.uce.com.vehiculos.application;

import java.util.List;

import ec.edu.uce.com.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.com.vehiculos.domain.repository.VehiculoRepository;
import ec.edu.uce.com.vehiculos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository repository;

    @Auditar
    public Vehiculo consultar(Integer id) {
        return this.repository.consultar(id);

    }

    @Auditar

    public void insertar(Vehiculo vehiculo) {

        this.repository.insertar(vehiculo);
    }

    @Auditar

    public void eliminar(Integer id) {
        this.repository.eliminar(id);
    }

    @Auditar

    public void actualizar(Vehiculo vehiculo) {
        this.repository.actualizar(vehiculo);
    }

    public Vehiculo buscarPorPlacas(String placa) {
        return this.repository.buscarPorPlacas(placa);
    }

    public List<Vehiculo> buscarPorPrecio(Double precio) {
        return this.repository.buscarPorPrecio(precio);
    }

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        return this.repository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMaximo);
    }
}
