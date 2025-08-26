package org.iclass.spring_7jpa.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Table(name = "user_account")
@Entity
public class UserAccountEntity {

  @Id
  private String userid;

  @Column(nullable = false)
  private String username;

  private String password;

  private LocalDate birth;

  // DB 컬럼을 VARCHAR2(10)로 맞췄으므로 길이를 명시해 validate 경고 방지
  @Enumerated(EnumType.STRING)
  @Column(length = 10, nullable = true)
  private Gender gender;   // 값: M, F

  private String email;

  private LocalDate regdate;

  @PrePersist
  public void createRegDate() {
    this.regdate = LocalDate.now();
  }
}
