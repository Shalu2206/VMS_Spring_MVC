package com.spring.vms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.spring.vms.entity.Vehicle;
import com.spring.vms.repository.VehicleRepository;

@Service
public class VehicleService {
	
	@Autowired
	private VehicleRepository repository;
	
	public ModelAndView addVehicle(Vehicle vehicle) {
		
		repository.addVehicle(vehicle);
		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("index.jsp");
		return mav;		
	}

	public ModelAndView displayAll() {
		
		List<Vehicle> vehiclesList = repository.displayAll();
		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("displayall.jsp");
		mav.addObject("vehicles",vehiclesList);
		return mav;
	}

	public ModelAndView deleteVehicle(int id) {
		
		repository.deleteVehicle(id);
		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("index.jsp");
		mav.addObject("id",id);
		
		return mav;
	}

	public ModelAndView updateVehicle(Vehicle vehicle) {
		repository.updateVehicle(vehicle);
		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("Update.jsp");
		mav.addObject("vehicles",vehicle);
		
		return mav;
	}
}
