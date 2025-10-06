package uzuz_servey_jpa.utils;

import uzuz_servey_jpa.entity.Survey;
import uzuz_servey_jpa.form.SurveyForm;



public class SurveyUtils {
  
  public static Survey convertSurvey( SurveyForm surveyForm ) {
    Survey survey = new Survey();
    survey.setName( surveyForm.getName() );
    survey.setAge( surveyForm.getAge() );
    survey.setSex( surveyForm.getSex() );
    survey.setSatisfactionLevel( surveyForm.getSatisfaction_level() );
    survey.setMessage( surveyForm.getMessage() );
    return survey;
  }
  
  public static SurveyForm convertSurveyForm( Survey survey ) {
    SurveyForm surveyForm = new SurveyForm();
    surveyForm.setName( survey.getName() );
    surveyForm.setAge( survey.getAge() );
    surveyForm.setSex( survey.getSex() );
    surveyForm.setSatisfaction_level( survey.getSatisfactionLevel() );
    surveyForm.setMessage( survey.getMessage() );
    return surveyForm;
  }

}
