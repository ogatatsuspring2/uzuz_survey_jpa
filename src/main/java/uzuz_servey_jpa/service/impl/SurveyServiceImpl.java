package uzuz_servey_jpa.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uzuz_servey_jpa.entity.Survey;
import uzuz_servey_jpa.repository.SurveyRepository;
import uzuz_servey_jpa.service.SurveyService;;

@Service
@Transactional
public class SurveyServiceImpl implements SurveyService {
  
  private final SurveyRepository surveyRepository;
  
  public SurveyServiceImpl( SurveyRepository surveyRepository ) {
    this.surveyRepository = surveyRepository;
  }
  
  
  
  @Override
  public List<Survey> findAllSurvey() {
    return surveyRepository.findAllOrderByTime();
  }

  
  
  @Override
  public boolean insertSurvey( Survey survey ) {
    surveyRepository.save( survey );
    return true;
  }

}
