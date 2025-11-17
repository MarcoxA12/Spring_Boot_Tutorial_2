package es.daw.springboottutorial2.repository;

import es.daw.springboottutorial2.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
//public interface CustomerRepository extends CrudRepository<Customer, Integer> {

    //Customer findCustomerById(Integer id);

    //Optional<Customer> findCustomerByFirstNameAndLastName(String firstName, String lastName);
}
