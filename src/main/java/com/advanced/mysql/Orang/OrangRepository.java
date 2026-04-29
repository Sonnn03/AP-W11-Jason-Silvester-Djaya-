package com.advanced.mysql.Orang;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrangRepository extends CrudRepository<Orang, Integer> {
    
}