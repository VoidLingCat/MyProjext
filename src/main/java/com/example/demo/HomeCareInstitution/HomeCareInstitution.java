package com.example.demo.HomeCareInstitution;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class HomeCareInstitution {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    private String creatorAccount;
	    private LocalDateTime createdAt;
	    private String modifierAccount;
	    private LocalDateTime modifiedAt;

	    private String facilityCode;
	    private String facilityName;
	    private String isResponsible;
	    private String address;
	    private String phone;
	    private LocalDate validFrom;
	    private LocalDate validUntil;
	    private String teamCode;
	    private String teamName;
}
