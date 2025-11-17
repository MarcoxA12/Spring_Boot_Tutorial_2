package es.daw.springboottutorial2.controller;

import es.daw.springboottutorial2.dto.CustomerDTO;
import es.daw.springboottutorial2.dto.ErrorDTO;
import es.daw.springboottutorial2.entity.Customer;
import es.daw.springboottutorial2.repository.CustomerRepository;
import es.daw.springboottutorial2.service.CustomerMapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired // Esto instancia el objeto
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerMapperService customerMapperService;

    @PostMapping("/add")
    public ResponseEntity<CustomerDTO> addCustomer(@RequestBody CustomerDTO customerDTO){
        // Mapear el DTO a su correspondiente Entity
//        Customer customerEntity = new Customer();
//        customerEntity.setFirstName(customerDTO.getFirstName());
//        customerEntity.setLastName(customerDTO.getLastName());
//        //customerRepository.save(customer); // noooooooooo porque customer es un DTO
//        customerRepository.save(customerEntity);

        customerRepository.save(customerMapperService.toEntity(customerDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(customerDTO);
    }

    @GetMapping("/list")
    public ResponseEntity<List<CustomerDTO>> getCustomers(){
        return ResponseEntity.ok(customerMapperService.toDTO(customerRepository.findAll()));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> findCustomerById(@PathVariable Integer id) {

        Optional<Customer> customer = customerRepository.findById(id);
        if(customer.isPresent()){
            return ResponseEntity.ok(customerMapperService.toDTO(customer.get()));
        }

        // no exite
        //return ResponseEntity.notFound().build(); // body vacío

        // si no entra el customer devolver un ErrorDTO con un codigo X y una descripcion XXX
        ErrorDTO errorDTO = new ErrorDTO("C-404", "Customer not found with id " + id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDTO);
    }
}
