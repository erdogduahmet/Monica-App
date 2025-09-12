package com.ahmeterdogdu.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoIU {
	
	@NotEmpty(message = "firstName alanı boş bırakılamaz")
	@Size(min = 3,max = 3,message = "firstname3 -30 karakter arası olmalıdır")
	private String firstName;
	
	@Size(min = 3,max = 30,message = "lastName alanı 3 ve 30 karakter arasında olmalıdır")
	private String lastName;
	
	@Email(message = "Lütfen eMail formatında bir mail adresi giriniz")
	private String eMail;
	
	@Size(min = 10,max = 10,message = "telefon numarası sıfırdan sonraki 10 karakter girilmelidir")
	private String phone;

}
