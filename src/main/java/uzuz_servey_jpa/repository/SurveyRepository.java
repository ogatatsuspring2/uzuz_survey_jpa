package uzuz_servey_jpa.repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import uzuz_servey_jpa.entity.Survey;

public interface SurveyRepository extends JpaRepository<Survey, Timestamp> {

  default List<Survey> findAllOrderByTime() {
    return findAll( Sort.by(  "time"  ) );
    
  }
  
}
