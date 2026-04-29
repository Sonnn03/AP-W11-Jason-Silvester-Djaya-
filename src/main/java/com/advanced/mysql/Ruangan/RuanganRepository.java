package com.advanced.mysql.Ruangan;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RuanganRepository extends CrudRepository<Ruangan, Integer> {
}