package com.codegnan.controller;

import java.util.List;

import com.codegnan.exceptions.VehicleNotFoundException;
import com.codegnan.model.Vehicle;
import com.codegnan.service.VehicleService;
import com.codegnan.service.VehicleServiceImpl;

public class VehicleApp {

	public static void main(String[] args) {
		VehicleService service=new VehicleServiceImpl();
  //add vehicles
		service.addVehicle(new Vehicle(101,"Roayl Enfield","Two Wheeler","Black",230000));
		service.addVehicle(new Vehicle(102,"Honda Activa 6G","Two Wheeler","White",87000));
		service.addVehicle(new Vehicle(103,"Maruthi suziki Ertiga","Four Wheeler","Grey",1150000));
		service.addVehicle(new Vehicle(104,"Mahindra Treo","Three Wheeler","White",300000));
		service.addVehicle(new Vehicle(105,"Bajaj Maxima c","Three Wheeler","Green",235000));
		System.out.println("Vehicle details saved succesfully");
		
		
		System.out.println("ID\tNAME\tTYPE\tCOLOR\tPRICE");
		System.out.println("==============================================================================");
		List<Vehicle>allVehicles=service.getAllVehicles();
		for(Vehicle all:allVehicles) {
			System.out.println(all);
		}
		//find by id
		/*System.out.println("Fetch Vehicle with id");
		try {
			Vehicle fetchVehicle=service.getVehicleById(104);
			System.out.println("Found  :" +fetchVehicle);
			
		}catch(VehicleNotFoundException e) {
			e.printStackTrace();
		}*/
		System.out.println("Update vehicle with id");
		try {
		service.updateVehicle(new Vehicle(106,"Toyota Innovs Crysta","Four Wheeler","White",2100000));
		System.out.println("Vehicle updated successfully check your db records");
	}catch(VehicleNotFoundException e) {
		e.printStackTrace();

	}
		//delete by id
		try {
			service.deleteVehicleById(105);
			System.out.println("Vehicle deleted successfully.check your db records");
		}catch(VehicleNotFoundException e) {
			e.printStackTrace();
		}
		
	}
}
