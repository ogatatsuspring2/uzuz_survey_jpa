package uzuz_servey_jpa.entity;

import java.sql.Timestamp;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.Data;



@Data
@Entity
@Table( name = "survey" )
public class Survey {
  
  @Column( name = "name")
  private String    name ;                //名前
  
  @Column( name = "age" )
  private Integer   age ;                 //年齢
  
  @Column( name = "sex" )
  private Integer   sex ;                 //性別
  
  @Column( name = "satisfaction_level" )
  private Integer   satisfactionLevel;    //満足度
  
  @Column( name = "message" )
  private String    message ;             //メッセージ
  
  @Id
  @Column( name = "time" )
  private Timestamp time ;                //更新時刻
  
  @PrePersist
  void onCreate() {
    if ( time == null ) {
      time = Timestamp.from( Instant.now() );
    }
  }

}
