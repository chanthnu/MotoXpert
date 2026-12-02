package com.project.MotoXpert;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsrepo extends JpaRepository<Users,Integer>{
  Users  getByUsername(String username);
}
