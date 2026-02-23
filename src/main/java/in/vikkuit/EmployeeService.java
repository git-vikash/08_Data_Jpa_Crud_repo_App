package in.vikkuit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	private EmployeeRepo empRepo;
	
	
	//@Autowired   //commented as an arg-constructor does not need autowired annotation.
	public EmployeeService(EmployeeRepo empRepo) {
		super();
		this.empRepo = empRepo;
		System.out.println("EmployeeService arg-constructor");
	}

	public void saveEmp() {
		Employee emp=new Employee();
		emp.setId(111);
		emp.setDepartment("CSE");
		emp.setGender("Male");
		emp.setName("Vikash");
		emp.setSalary(125d);
		
		empRepo.save(emp);
	}
	
	public void saveAllEmp() {
		Employee emp1=new Employee();
		emp1.setId(112);
		emp1.setDepartment("CSE");
		emp1.setGender("Male");
		emp1.setName("Bikash");
		emp1.setSalary(123d);
		
		Employee emp2=new Employee();
		emp2.setId(113);
		emp2.setDepartment("Mech");
		emp2.setGender("Female");
		emp2.setName("Radha");
		emp2.setSalary(123120d);
		
		List<Employee> list=Arrays.asList(emp1,emp2);
		
		empRepo.saveAll(list);
		System.out.println(empRepo.count());
		
	}
	
	
	public void remove() {
		
		Employee emp2=new Employee();
		emp2.setGender("Male");;
		
		empRepo.delete(emp2);
	}
	
	public void removeById() {
		empRepo.deleteById(113);
	}
	
	public void removeAllById() {
		
		
		List<Integer> emps=new ArrayList<>();
		emps.add(112);
		emps.add(113);
		
		
		empRepo.deleteAllById(emps);
		
	}
	
	public void removeEmp() {
		Employee emp=new Employee();
		emp.setId(112);
		
		empRepo.delete(emp);
	}
	
	public void removeAll() {
		empRepo.deleteAll();
	}
	
	public void findEmps() {
		List<Integer> list=Arrays.asList(112,113);
		
		Iterable<Employee> itr=empRepo.findAllById(list);
		itr.forEach(t -> System.out.println(t));
		
	}
	
	public void findEmp() {
		Optional<Employee> emp=empRepo.findById(112);
		
		if(emp.isPresent()) {
			Employee em=emp.get();
			System.out.println(em);
		}
	}
	
	public void findAllEmps() {
		Iterable<Employee> itr=empRepo.findAll();
		itr.forEach(System.out::println);
	}
	public void checkPresence() {
		int id=111;
		if(empRepo.existsById(id))System.out.println("Employee available with id "+id);
		else System.out.println("not available with id "+id);
	}
	
	
	
	
	
	

}
