package com.project.MotoXpert;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo extends JpaRepository <booking,Long>{
	List<booking> findByservicetype(String servicetype);

}
