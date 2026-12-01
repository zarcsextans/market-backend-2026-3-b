package mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.crud;

import mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.entity.Categoria;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ICategoriaCrudRepository extends CrudRepository<Categoria, Integer> {

    List<Categoria> findByEstadoTrue();

}
