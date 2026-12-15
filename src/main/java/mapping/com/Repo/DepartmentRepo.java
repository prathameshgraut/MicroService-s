package mapping.com.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mapping.com.Entity.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Integer>{

}
