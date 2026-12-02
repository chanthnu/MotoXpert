package com.project.MotoXpert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {
	
	@Autowired
	service service;
	
	@PostMapping("/users/carshow")
	public String book(@RequestParam("name") String name,
			@RequestParam("phone") String phone,
			@RequestParam("date")String date,
			@RequestParam("fromtime")String fromtime,
			@RequestParam("totime")String totime,
			@RequestParam("place")String place,
			@RequestParam("servicetype") String servicetype,
			@RequestParam("servicetypename") String servicetypename){
		 return service.book(name,phone,date,fromtime,totime,place,servicetype,servicetypename);
	}
	
	@PostMapping("/users/washing")
	public String washingbook(@RequestParam("name") String name,
			@RequestParam("phone") String phone,
			@RequestParam("date")String date,
			@RequestParam("servicetype") String servicetype,
			@RequestParam("servicetypename") String servicetypename){
		 return service.washingbook(name,phone,date,servicetype,servicetypename);
	}
	
	@PostMapping("/users/modify")
	public String modifybook(@RequestParam("name") String name,
			@RequestParam("phone") String phone,
			@RequestParam("date")String date,
			@RequestParam("servicetype") String servicetype,
			@RequestParam("servicetypename") String servicetypename){
		 return service.modifybook(name,phone,date,servicetype,servicetypename);
	}
	
	@PostMapping("/users/painting")
	public String paintingbook(@RequestParam("name") String name,
			@RequestParam("phone") String phone,
			@RequestParam("date")String date,
			@RequestParam("servicetype") String servicetype,
			@RequestParam("servicetypename") String servicetypename){
		 return service.paintingbook(name,phone,date,servicetype,servicetypename);
	}

	@GetMapping("/admin/bookings/servicetype")
	public List<booking> getbookingsbyservice(@RequestParam("servicetype")String servicetype){
		return service.findbyservicetype(servicetype);
	}
	
	@GetMapping("/admin/bookings")
	public List<booking> allbookings(){
		return service.allbookings();
	}
	
}
