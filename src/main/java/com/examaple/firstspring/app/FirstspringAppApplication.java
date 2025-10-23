package com.examaple.firstspring.app;

import com.examaple.firstspring.app.model.Address;
import com.examaple.firstspring.app.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstspringAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstspringAppApplication.class, args);


		Employee emp1 = new Employee();
		emp1.id = 12;
		emp1.name="hari";
		emp1.email="hari123@gmail.com";
		emp1.designation="ele";

		Address ad=new Address();
		ad.doorNo=123;
		ad.streetname="Balajinagar";
		emp1.address=ad;
		System.out.println("emp1 details:"+emp1);


	}

}
