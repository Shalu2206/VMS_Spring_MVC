package com.spring.vms.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.ModelAndView;

import com.spring.vms.entity.Vehicle;

@Repository
public class VehicleRepository {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");
	
	public void addVehicle(Vehicle vehicle) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(vehicle);
		et.commit();
		em.close();
	}

	public List<Vehicle> displayAll() {
		EntityManager em = emf.createEntityManager();
		Query query = em.createQuery("from Vehicle", Vehicle.class);
		List<Vehicle> vehiclesList = query.getResultList();
		em.close();
		return vehiclesList;
	}

	public void deleteVehicle(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createNativeQuery("delete from Vehicle where id=?1 ",Vehicle.class);
		query.setParameter(1, id);
		query.executeUpdate();
		et.commit();
		em.close();
	}

	public void updateVehicle(Vehicle vehicle) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createNativeQuery("update Vehicle set model=?2, brand=?3, type=?4, price=?5 where id=?1 ",Vehicle.class);
		query.setParameter(1, vehicle.getId());
		query.setParameter(2, vehicle.getModel());
		query.setParameter(3, vehicle.getBrand());
		query.setParameter(4, vehicle.getType());
		query.setParameter(5, vehicle.getPrice());
		query.executeUpdate();
		et.commit();
		em.close();
		
	}
	
}
