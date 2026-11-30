package mx.edu.tecdesoftware.market_backend_2026_3_b.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.tecdesoftware.market_backend_2026_3_b.domain.Product;

import mx.edu.tecdesoftware.market_backend_2026_3_b.domain.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/products")
@Tag(name = "Product", description = "Manage products in the store")
public class ProductController {

    @Autowired
    private ProductService productService;



    @GetMapping("/all")
    @Operation(summary = "Get all products",
        description = "Return a list of all available products")
    @ApiResponse(responseCode = "200",
    description = "Successful retrieval of products")
    @ApiResponse(responseCode =  "500",
    description = "Internal server error")
    public ResponseEntity<List<Product>> findAll(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get products by ID",
            description = "Return a product by its ID if it exists")
    @ApiResponse(responseCode = "200",
            description = "product found")
    @ApiResponse(responseCode = "404",
        description = "product not found")
    @ApiResponse(responseCode =  "500",
            description = "Internal server error")
    public ResponseEntity<Product> getProduct(
            @Parameter(description = "ID of the product to be retrieved",
            example = "7", required = true)
            @PathVariable("id")int productId) {
        return productService.getProduct(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{categoryId}")
    @Operation(
            summary = "Get products by category",
            description = "Returns all products in a specific category"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Product(s) found in the category"
    )
    @ApiResponse(
            responseCode = "404",
            description = "No products found in the category"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    public ResponseEntity<List<Product>> getProductByCategory(
            @Parameter(
                    description = "Category ID",
                    example = "7",
                    required = true
            )
            @PathVariable int categoryId) {

        return productService.getByCategory(categoryId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new product",
            description = "Register a new product and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Product",
                                    value = """
                                        {
                                            "name": "Helado",
                                            "categoryId": 5,
                                            "price": "19.50",
                                            "stock": 300,
                                            "active": true
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Product created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid product data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Product conflict (duplicate code or SKU)")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Product> save(@RequestBody Product product) {
        return ResponseEntity
                .status(201)
                .body(productService.save(product));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a product",
            description = "Updates an existing product by its ID"
    )
    @ApiResponse(responseCode = "200", description = "Product updated successfully")
    @ApiResponse(responseCode = "404", description = "Product not found")
    @ApiResponse(responseCode = "400", description = "Invalid product data")
    public ResponseEntity<Product> update(
            @Parameter(
                    description = "ID of the product to update",
                    example = "7",
                    required = true
            )
            @PathVariable("id") int productId,
            @RequestBody Product product) {

        return productService.update(productId, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a product by ID",
            description = "Deletes a product if it exists"
    )
    @ApiResponse(responseCode = "200", description = "Product deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid product ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Product not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "ID of the product to be deleted",
                    example = "7",
                    required = true
            )
            @PathVariable("id") int productId) {

        if (productService.delete(productId)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }


}