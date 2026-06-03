package org.springframework.samples.petclinic.model;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class PetAttributes extends BaseEntity {

	private String temperament;

	private String weight;

	private String length;

	public PetAttributes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PetAttributes(String temperament, String weight, String length) {
		super();
		this.temperament = temperament;
		this.weight = weight;
		this.length = length;
	}

	public String getTemperament() {
		return temperament;
	}

	public void setTemperament(String temperament) {
		this.temperament = temperament;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	@Override
	public String toString() {
		return "PetAttributes [temperament=" + temperament + ", weight=" + weight + ", length=" + length + "]";
	}

}
