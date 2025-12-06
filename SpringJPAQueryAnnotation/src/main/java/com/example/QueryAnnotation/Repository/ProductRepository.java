package com.example.QueryAnnotation.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.QueryAnnotation.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
	@Query(value=" from Product where id= :id")
	//@Query(value="select * from Products where id=?",nativeQuery = true)//native Query
	public Product getproductByid(int id);
	
	@Query(value="from Product where name=:Name")
	public Product findProductByName(String Name);
	
	@Query(value="from Product where name=:Name or description=:Description")
	public  List<Product>FindByNameOrDescription(String Name,String Description);
	
	@Query(value="from Product where name=:Name and description=:Description")
	public List<Product>FindByNameAndDescription(String Name,String Description);
	
	@Query(value=" select max(Price) from products")
	public Product maxsallary();
	
	
	

}
