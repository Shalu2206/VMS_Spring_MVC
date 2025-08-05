package com.spring.vms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.spring.vms.entity.Vehicle;
import com.spring.vms.service.VehicleService;

@Controller
public class VehicleController {
	@Autowired
	private VehicleService service;
	
	@RequestMapping(value = "/add-vehicle", method = RequestMethod.POST)
	public ModelAndView addVehicle(Vehicle vehicle) {
		return service.addVehicle(vehicle);
	}
	
	@RequestMapping(value = "/display-all", method = RequestMethod.GET)
	public ModelAndView displayAll() {
		return service.displayAll();
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.GET)
	public ModelAndView deleteVehicle(int id) {
		return service.deleteVehicle(id);
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST )
		public ModelAndView updateVehicle(Vehicle vehicle) {
			return service.updateVehicle(vehicle);
		}
	}
