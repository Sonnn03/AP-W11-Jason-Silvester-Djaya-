package com.advanced.mysql.Alumni;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumniRepository extends CrudRepository<Alumni, Integer> {
}