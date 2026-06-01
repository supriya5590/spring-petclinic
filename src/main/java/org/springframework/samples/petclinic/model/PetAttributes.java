package org.springframework.samples.petclinic.model;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class PetAttributes extends BaseEntity {

	private String temperament;

	private int weight;

	private int length;

	public PetAttributes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PetAttributes(String temperament, int weight, int length) {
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

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	@Override
	public String toString() {
		return "PetAttributes [temperament=" + temperament + ", weight=" + weight + ", length=" + length + "]";
	}

}
