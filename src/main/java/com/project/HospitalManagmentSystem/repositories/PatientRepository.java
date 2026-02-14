package com.project.HospitalManagmentSystem.repositories;

import com.project.HospitalManagmentSystem.dto.BloodGroupStats;
import com.project.HospitalManagmentSystem.dto.CPatientInfo;
import com.project.HospitalManagmentSystem.dto.IPatientInfo;
import com.project.HospitalManagmentSystem.entity.type.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    @Query("select p.id as id,p.email as email,p.name as name from Patient p")
    public List<IPatientInfo> getAllPAtientInfo();//read only

    @Query("select new com.project.HospitalManagmentSystem.dto.CPatientInfo(p.id,p.name) from Patient p")
    public List<CPatientInfo> getAllPatientInfoConcrete();//can be update also

    @Query("select new com.project.HospitalManagmentSystem.dto.BloodGroupStats(p.bloodGroup,COUNT(p))" +
            "from Patient p group by p.bloodGroup order by COUNT(p) DESC")
    public List<BloodGroupStats> getBloodCount();
     @Transactional
     @Modifying
     @Query("UPDATE Patient p set p.name=:name where p.id=:id")
     int updateRows(@Param("name")String name,@Param("id")Long id);


}
