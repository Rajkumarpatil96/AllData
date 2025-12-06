
package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product;
import com.example.demo.services.ProductServices;

@RequestMapping("/product")
@RestController
public class ProductController {
	ProductServices productServices;

	@GetMapping("/getallproduct")
	public List getAllproduct() {
		return new ProductServices().AllProduct();

	}

	@GetMapping("/getallproduct/{id}")
	public Product getProductById(@PathVariable(value = "id") int id) {
		return new ProductServices().getaProductById(id);

	}

	@PostMapping("/addproduct")
	public Product Addproduct(@RequestBody Product pro) {
		return new ProductServices().Addproduct(pro);

	}

	@PutMapping("/product")
	public Product updateproduct(@RequestBody Product pro) {
		return new ProductServices().UpdateProduct(pro);

	}

	@DeleteMapping("/deleteproduct/{id}")
	public Addresponse deleteProduct(@PathVariable(value = "id") int id) {
		return new ProductServices().deleteProduct(id);

	}

}
