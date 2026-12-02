package com.project.MotoXpert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class service {
	
	@Autowired
	repo repo;

	public String book(String name, String phone,String date, String fromtime, String totime, String place,String servicetype,String servicetypename) {
		 booking book = new booking();

		    book.setName(name);
		    book.setPhone(phone);
		    book.setDate(date);
		    book.setFromtime(fromtime);
		    book.setTotime(totime);
		    book.setPlace(place);
		    book.setServicetype(servicetype);
		    book.setServicetypename(servicetypename);

		    repo.save(book);
		    return name + " your booking was noted on " + date + " we shortly contact you soon as possible";
	}

	public String washingbook(String name, String phone, String date,String servicetype,String servicetypename) {
		 booking book = new booking();

		    book.setName(name);
		    book.setPhone(phone);
		    book.setDate(date);
		    book.setServicetype(servicetype);
		    book.setServicetypename(servicetypename);
		    

		    repo.save(book);
		    return name + " your booking was noted on " + date + " we shortly contact you soon as possible";
	}

	public String modifybook(String name, String phone, String date,String servicetype,String servicetypename) {
		 booking book = new booking();

		    book.setName(name);
		    book.setPhone(phone);
		    book.setDate(date);
		    book.setServicetype(servicetype);
		    book.setServicetypename(servicetypename);

		    repo.save(book);
		    return name + " your booking was noted on " + date + " we shortly contact you soon as possible";
	}

	public String paintingbook(String name, String phone, String date, String servicetype,String servicetypename) {
		 booking book = new booking();

		    book.setName(name);
		    book.setPhone(phone);
		    book.setDate(date);
		    book.setServicetype(servicetype);
		    book.setServicetypename(servicetypename);

		    repo.save(book);
		    return name + " your booking was noted on " + date + " we shortly contact you soon as possible";
	}

	public List<booking> allbookings() {
		return repo.findAll();
	}

	public List<booking> findbyservicetype(String servicetype) {
		return repo.findByservicetype(servicetype);
	}

	}

