package application;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		SellerDao sellerDao = DaoFactory.createSellerDao();
		DepartmentDao departmentDao = DaoFactory.createDepartmentDao();
		
		System.out.println("--- Test Seller ---");

		System.out.println("--- Test 1: seller findById:");

		Seller seller = sellerDao.findById(1);
		System.out.println(seller);

		System.out.println("\n--- Test 2: seller findByIdDepartment:");
		Department department = new Department(2, null);
		List<Seller> list = sellerDao.findByDepartment(department);
		for (Seller obj : list) {
			System.out.println(obj);
		}

		System.out.println("\n--- Test 3: seller findAll:");
		list = sellerDao.findAll();
		for (Seller obj : list) {
			System.out.println(obj);
		}

		System.out.println("\n--- Test 4: seller insert:");
		Seller newSeller = new Seller ( null, "Greg", "greg@gmail.com", new Date(), 4000.0, department);
		sellerDao.insert(newSeller);
		System.out.println("Inserted! New id = " + newSeller.getId());
		
		System.out.println("\n--- Test 5: seller update:");
		seller = sellerDao.findById(2);
		seller.setName("Wilson");
		sellerDao.update(seller);
		System.out.println("Update completed");
		
		
		System.out.println("\n--- Test 6: seller delete ---");
		System.out.println("Enter id for delete test: ");
		int id = sc.nextInt();
		sellerDao.deleteById(id);
		System.out.println("Delete completed");
		
		///////////////////////////////////////////////////////////////////////////
		
		System.out.println("\n--- Test Department ---");
		
		System.out.println("\n--- Test 1: department findById:");
		
		Department dp = departmentDao.findById(2);
		System.out.println(dp);
		
		System.out.println("\n--- Test 2: department findAll:");
		List<Department> listDep = departmentDao.findAll();
		for(Department dep : listDep) {
			System.out.println(dep);
		}
		
		System.out.println("\n--- Test 3: department insert:");
		Department newDepartment = new Department (null, "Marketing");
		departmentDao.insert(newDepartment);
		System.err.println("Inserted! New id = " + newDepartment.getId());
		
		System.out.println("\n--- Test 4: department update:");
		department = departmentDao.findById(2);
		department.setName("Games");
		departmentDao.update(department);
		System.err.println("Update completed!");
		
		System.out.println("\n--- Test 5: department delete:");
		System.out.println("Enter id for delete test: ");
		int deleteId = sc.nextInt();
		departmentDao.deleteById(deleteId);
		System.err.println("Delete completed!");
		
		sc.close();
	}
}
