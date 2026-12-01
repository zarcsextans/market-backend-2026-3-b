package mx.edu.tecdesoftware.market_backend_2026_3_b.persistence;

import mx.edu.tecdesoftware.market_backend_2026_3_b.domain.Category;
import mx.edu.tecdesoftware.market_backend_2026_3_b.domain.repository.CategoryRepository;
import mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.crud.ICategoriaCrudRepository;
import mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.entity.Categoria;
import mx.edu.tecdesoftware.market_backend_2026_3_b.persistence.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoriaRepository implements CategoryRepository {

    @Autowired
    private ICategoriaCrudRepository categoriaCrudRepository;

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> getAllActive() {

        List<Categoria> categorias = categoriaCrudRepository.findByEstadoTrue();

        return categorias.stream()
                .map(categoryMapper::toCategory)
                .toList();
    }
}
