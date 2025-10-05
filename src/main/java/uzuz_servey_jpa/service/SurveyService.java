package uzuz_servey_jpa.service;

import java.util.List;

import uzuz_servey_jpa.entity.Survey;

public interface SurveyService {
  List<Survey> findAllSurvey();
  boolean insertSurvey( Survey survey );
}
