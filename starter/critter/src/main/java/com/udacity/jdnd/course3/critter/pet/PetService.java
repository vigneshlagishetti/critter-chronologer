package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Pet savePet(Pet pet, Long ownerId) {
        // 1. Find the owner
        Customer customer = customerRepository.findById(ownerId).orElse(null);

        // 2. Set the owner on the pet
        if (customer != null) {
            pet.setCustomer(customer);
            pet = petRepository.save(pet); // Save the pet

            // 3. Add the pet to the owner's list and save the owner
            customer.addPet(pet);
            customerRepository.save(customer);
        }
        return pet;
    }

    public Pet getPet(Long petId) {
        return petRepository.findById(petId).orElse(null);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public List<Pet> getPetsByOwner(Long ownerId) {
        return petRepository.findAllByCustomerId(ownerId);
    }
}