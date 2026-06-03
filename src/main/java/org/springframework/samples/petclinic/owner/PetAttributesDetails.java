package org.springframework.samples.petclinic.owner;

import org.springframework.samples.petclinic.model.PetAttributes;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pet_attributes")
public class PetAttributesDetails extends PetAttributes {

}
