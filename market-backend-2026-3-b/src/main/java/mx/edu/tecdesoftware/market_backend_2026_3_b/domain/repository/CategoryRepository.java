package mx.edu.tecdesoftware.market_backend_2026_3_b.domain.repository;

import mx.edu.tecdesoftware.market_backend_2026_3_b.domain.Category;

import java.util.List;

public interface CategoryRepository {

    List<Category> getAllActive();

}
