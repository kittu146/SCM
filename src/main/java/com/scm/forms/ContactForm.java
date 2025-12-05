package com.scm.forms;


import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ContactForm {
    private String name, phone, email, address,password,description;
    private boolean favorite;
    private String  linkedinLink,facebookLink;


    private MultipartFile image;


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public boolean isFavorite() {
		return favorite;
	}


	public void setFavorite(boolean favorite) {
		this.favorite = favorite;
	}


	public String getLinkedinLink() {
		return linkedinLink;
	}


	public void setLinkedinLink(String linkedinLink) {
		this.linkedinLink = linkedinLink;
	}


	public String getFacebookLink() {
		return facebookLink;
	}


	public void setFacebookLink(String facebookLink) {
		this.facebookLink = facebookLink;
	}


	public MultipartFile getImage() {
		return image;
	}


	public void setImage(MultipartFile image) {
		this.image = image;
	}

}
