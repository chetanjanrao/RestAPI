package com.springBoot.RestApi.LearningRestApi.respository;

import com.springBoot.RestApi.LearningRestApi.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface StudentRepository extends JpaRepository<Students,Long> {


}
