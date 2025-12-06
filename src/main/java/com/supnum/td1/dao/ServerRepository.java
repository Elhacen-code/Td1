package com.supnum.td1.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.supnum.td1.model.*;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long>{

}
