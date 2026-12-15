package ec.edu.uce.com.vehiculos.domain.repository;

import java.util.List;

import ec.edu.uce.com.vehiculos.domain.model.Vehiculo;

public interface VehiculoRepository {

    public Vehiculo consultar(Integer id);

    public void insertar(Vehiculo vehiculo);

    public void eliminar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public Vehiculo buscarPorPlacas(String placa);

    public List<Vehiculo> buscarPorPrecio(Double precio);

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo);

}
