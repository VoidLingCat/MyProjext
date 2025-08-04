package com.example.demo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.HomeCareInstitution.HomeCareInstitution;
import com.example.demo.HomeCareInstitution.HomeCareInstitutionRepository;

@SpringBootTest
class CsvImportTest {
	@Autowired
	private HomeCareInstitutionRepository repo;

	@Test
	void importCsv() throws Exception {
		try (BufferedReader br = new BufferedReader(new InputStreamReader(
		        getClass().getClassLoader().getResourceAsStream("home_care.csv"), StandardCharsets.UTF_8))) {

		    String line;
		    br.readLine(); // skip header
		    List<HomeCareInstitution> list = new ArrayList<>();
		    while ((line = br.readLine()) != null) {
		        String[] tokens = line.split(",");
		        System.out.println("原始行：" + line);
		        System.out.println("切出欄位數：" + tokens.length);
		        System.out.println(Arrays.toString(tokens));

		        if (tokens.length < 9) continue;

		        HomeCareInstitution hci = new HomeCareInstitution();
		        hci.setCreatorAccount("admin");
		        hci.setCreatedAt(LocalDateTime.now());
		        hci.setModifierAccount("admin");
		        hci.setModifiedAt(LocalDateTime.now());

		        hci.setFacilityCode(tokens[0]);
		        hci.setFacilityName(tokens[1]);
		        hci.setIsResponsible(tokens[2]);
		        hci.setAddress(tokens[3]);
		        hci.setPhone(tokens[4]);
		        hci.setValidFrom(LocalDate.parse(tokens[5], DateTimeFormatter.ofPattern("yyyyMMdd")));
		        hci.setValidUntil(LocalDate.parse(tokens[6], DateTimeFormatter.ofPattern("yyyyMMdd")));
		        hci.setTeamCode(tokens[7]);
		        hci.setTeamName(tokens[8]);

		        list.add(hci);
		    }
		    repo.saveAll(list);
		    System.out.println("✅ 匯入完成，共匯入筆數：" + list.size());
		}
	}
}