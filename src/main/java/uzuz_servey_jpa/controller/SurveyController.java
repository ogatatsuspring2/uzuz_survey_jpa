package uzuz_servey_jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import uzuz_servey_jpa.entity.Survey;
import uzuz_servey_jpa.form.SurveyForm;
import uzuz_servey_jpa.service.SurveyService;
import uzuz_servey_jpa.utils.SurveyUtils;;

@Controller
public class SurveyController {
  
  private final SurveyService surveyService;
  
  public SurveyController( SurveyService surveyService ) {
    this.surveyService = surveyService;
  }
  
  
  
  @GetMapping( "/InputSurvey" )
//  public String inputSurvey( Model model ) {
  public String inputSurvey( SurveyForm surveyForm ) {
//    SurveyForm surveyForm = new SurveyForm();
//    model.addAttribute( surveyForm );
    return "surveyForm";
  }
  
  
  
  @PostMapping( "/SaveSurvey" )
  public String saveSurvey(
    @Validated SurveyForm surveyForm,
    BindingResult bindingResult ) {
    
    if ( bindingResult.hasErrors() ) {
      return "surveyForm";
    }
    
    Survey survey = SurveyUtils.convertSurvey( surveyForm );
    surveyService.insertSurvey( survey );
    return "redirect:/html/finish.html";
  }
  
  
  
  @GetMapping( "/ShowAllSurvey" )
  public String showAllSurvey( Model model ) {
    model.addAttribute( "surveys", surveyService.findAllSurvey() );
    return "surveyList";
  }

}
