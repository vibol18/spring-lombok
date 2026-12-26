    package com.example.spring_lombok.controller;

    import java.util.List;

    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;
    import com.example.spring_lombok.entity.Product;
    import com.example.spring_lombok.entity.dto.*;
    import com.example.spring_lombok.repository.ProductsRepository;
    import jakarta.validation.Valid;
    import org.springframework.web.bind.annotation.GetMapping;
    @RestController
    @RequestMapping("/products")
    @CrossOrigin(origins = "*")
    public class ProductsController {
        private  final ProductsRepository productsRepository;
        public  ProductsController (ProductsRepository productsRepository){
            this.productsRepository = productsRepository;
        }
        @GetMapping("/getProduct")
        List<Product> getAll(){
            return  productsRepository.findAll();
        }
        //create
        @PostMapping("/create")
        public ResponseEntity<ProductResponce> create(@Valid @RequestBody ProductsRequest request){
            //request
            Product p = new Product();
            p.setName(request.getName());
            p.setPrice(request.getPrice());
            p.setStock(request.getStock());
            //responce
            Product saved = productsRepository.save(p);
            ProductResponce responce = new ProductResponce();
            responce.setId(saved.getId());
            responce.setName(saved.getName());
            responce.setStock(saved.getStock());
            responce.setPrice(saved.getPrice());
            return  ResponseEntity.status(HttpStatus.CREATED).body(responce);
        }
        @PutMapping("/update/{id}")
        public ResponseEntity <ProductResponce> update(@PathVariable long id, @RequestBody ProductsRequest request){
            Product product = productsRepository.findById(id).orElseThrow(()->new RuntimeException());
            product.setName(request.getName());
            product.setPrice(request.getPrice());
            product.setStock(request.getStock());
            Product update = productsRepository.save(product);
            ProductResponce responce = new  ProductResponce();
            responce.setId(update.getId());
            responce.setName(update.getName());
            responce.setStock(update.getStock());
            return  ResponseEntity.ok(responce);
        }

        @GetMapping("/getId/{id}")
        public ResponseEntity<ProductResponce>getById(@PathVariable long id){
            Product product = productsRepository.findById(id).orElseThrow(()->new RuntimeException("Products Not Found!"));
            ProductResponce responce = new ProductResponce();
            responce.setId(product.getId());
            responce.setName(product.getName());
            responce.setPrice(product.getPrice());
            responce.setStock(product.getStock());
            return ResponseEntity.ok(responce);
        }
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<ProductResponce> delete(@PathVariable long id){
            Product pro = productsRepository.findById(id).orElseThrow(()->new RuntimeException("Product" + id + "Not Found"));
            productsRepository.delete(pro);
            return null;
        }
    }
