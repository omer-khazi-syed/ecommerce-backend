package com.omer.ecommercebackend.service.impl;

import com.omer.ecommercebackend.dto.ProductDTO;
import com.omer.ecommercebackend.entity.Product;
import com.omer.ecommercebackend.repository.ProductRepository;
import com.omer.ecommercebackend.service.ProductService;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ProductServiceImpl implements ProductService {


    @Autowired
    private ProductRepository productRepository;


    @Autowired
    private ModelMapper modelMapper;



    @Override
    public ProductDTO saveProduct(ProductDTO productDTO) {

        Product product = modelMapper.map(productDTO, Product.class);

        Product savedProduct = productRepository.save(product);

        return modelMapper.map(savedProduct, ProductDTO.class);
    }



    @Override
    public List<ProductDTO> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }



    @Override
    public ProductDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));

        return modelMapper.map(product, ProductDTO.class);
    }




    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {


        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));


        existingProduct.setName(productDTO.getName());
        existingProduct.setDescription(productDTO.getDescription());
        existingProduct.setPrice(productDTO.getPrice());
        existingProduct.setQuantity(productDTO.getQuantity());


        Product updatedProduct = productRepository.save(existingProduct);


        return modelMapper.map(updatedProduct, ProductDTO.class);
    }




    @Override
    public void deleteProduct(Long id) {


        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));


        productRepository.delete(product);
    }





    @Override
    public Page<ProductDTO> getProductsWithPagination(int page, int size) {


        Page<Product> products =
                productRepository.findAll(PageRequest.of(page,size));


        return products.map(product ->
                modelMapper.map(product, ProductDTO.class));
    }





    @Override
    public Page<ProductDTO> searchProducts(String keyword, int page, int size) {


        Page<Product> products =
                productRepository.searchProducts(
                        keyword,
                        PageRequest.of(page,size)
                );


        return products.map(product ->
                modelMapper.map(product, ProductDTO.class));
    }

}