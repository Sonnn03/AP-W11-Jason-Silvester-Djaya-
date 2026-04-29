package com.advanced.mysql.Nilai;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NilaiRepository extends CrudRepository<Nilai, Integer> {
}