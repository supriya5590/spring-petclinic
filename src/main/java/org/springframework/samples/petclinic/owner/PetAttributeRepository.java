package org.springframework.samples.petclinic.owner;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PetAttributeRepository extends JpaRepository<PetAttributesDetails, Integer> {

	@Query("SELECT pattribute FROM PetAttributesDetails pattribute ORDER BY pattribute.id")
	List<PetAttributesDetails> findPetAttributesDetails();

}
