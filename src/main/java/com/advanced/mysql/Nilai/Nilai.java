package com.advanced.mysql.Nilai;

import jakarta.persistence.*;

@Entity
@Table(name = "nilai")
public class Nilai {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private String nim;
    private String mata_kuliah;
    private String semester;
    private double nilai_akhir;
    private String grade;
    private String status_lulus;

    public Nilai() {}

    public String getId() { return id; }
    public void setId(String nim2) { this.id = nim2; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getMata_kuliah() { return mata_kuliah; }
    public void setMata_kuliah(String mata_kuliah) { this.mata_kuliah = mata_kuliah; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public double getNilai_akhir() { return nilai_akhir; }
    public void setNilai_akhir(double nilai_akhir) { this.nilai_akhir = nilai_akhir; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getStatus_lulus() { return status_lulus; }
    public void setStatus_lulus(String status_lulus) { this.status_lulus = status_lulus; }
}