package com.advanced.mysql.Alumni;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

@RestController
@RequestMapping(path = "/alumni")
public class AlumniController {

    @Autowired
    private AlumniRepository alumniRepository;

    @GetMapping(path = "/add")
    public String addAlumni(
            @RequestParam String nama,
            @RequestParam String nim,
            @RequestParam int angkatan,
            @RequestParam String campus,
            @RequestParam String jurusan) {

        Alumni a = new Alumni();
        a.setnama(nama);
        a.setnim(nim);
        a.setangkatan(angkatan);
        a.setcampus(campus);
        a.setjurusan(jurusan);

        alumniRepository.save(a);
        return "Saved";
    }

    @GetMapping(path = "/all")
    public Iterable<Alumni> getAllAlumni() {
        return alumniRepository.findAll();
    }

    @GetMapping(path = "/{id}")
    public Alumni getAlumniById(@PathVariable int id) {
        return alumniRepository.findById(id).orElse(null);
    }

    @GetMapping(path = "/update/{id}")
    public String updateAlumni(
            @PathVariable int id,
            @RequestParam String nama,
            @RequestParam String nim,
            @RequestParam int angkatan,
            @RequestParam String campus,
            @RequestParam String jurusan) {

        Alumni a = alumniRepository.findById(id).orElse(null);
        if (a == null) return "Data tidak ditemukan";

        a.setnama(nama);
        a.setnim(nim);
        a.setangkatan(angkatan);
        a.setcampus(campus);
        a.setjurusan(jurusan);

        alumniRepository.save(a);
        return "Updated";
    }

    @GetMapping(path = "/delete/{id}")
    public String deleteAlumni(@PathVariable int id) {
        alumniRepository.deleteById(id);
        return "Deleted";
    }
}