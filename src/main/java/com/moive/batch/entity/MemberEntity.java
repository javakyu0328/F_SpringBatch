package com.moive.batch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "member_table")
@Getter
@Setter
@NoArgsConstructor
public class MemberEntity {

    @Id
    private String id;

    private String name;

    private String birth;

    private String password;

    private String email;

    @Column(name = "join_date")
    private LocalDate joinDate;

    private String grade;


}
