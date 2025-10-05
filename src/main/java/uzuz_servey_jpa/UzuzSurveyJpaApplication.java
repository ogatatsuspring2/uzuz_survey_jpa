package uzuz_servey_jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import uzuz_servey_jpa.entity.Survey;
import uzuz_servey_jpa.repository.SurveyRepository;
import uzuz_servey_jpa.service.SurveyService;

@SpringBootApplication
public class UzuzSurveyJpaApplication implements CommandLineRunner {

  public static void main(String[] args) {
    SpringApplication.run(UzuzSurveyJpaApplication.class, args);
  }
  
  
  
  private final SurveyRepository surveyRepository;
  private final SurveyService surveyService;
  
  public UzuzSurveyJpaApplication( SurveyRepository surveyRepository, SurveyService surveyService ) {
    this.surveyRepository = surveyRepository;
    this.surveyService = surveyService;
  }
  
  
  
  @Override
  public void run( String... args ) throws Exception {
    
    System.out.println( "\n*** surveyテーブル全件出力 ***(Repositoryから)" );
    for ( Survey survey: surveyRepository.findAllOrderByTime() ) {
      System.out.println( survey );
    }
    
    System.out.println( "\n*** surveyテーブル全件出力 ***(Serviceから)" );
    for ( Survey survey: surveyService.findAllSurvey() ) {
      System.out.println( survey );
    }
    
    
  }

}
