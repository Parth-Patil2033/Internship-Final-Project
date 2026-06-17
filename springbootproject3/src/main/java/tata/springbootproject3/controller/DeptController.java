package tata.springbootproject3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject3.entity.Dept;
import tata.springbootproject3.serviceimple.DeptServiceImple;

@RestController
@RequestMapping("/Dept")
public class DeptController {
		@Autowired
		private DeptServiceImple deptServiceImple;
		
		public DeptController(DeptServiceImple deptServiceImple) {
			super();
			this.deptServiceImple = deptServiceImple;
		}

		public DeptController() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		   @GetMapping("/All")
		    public ResponseEntity<List<Dept>> allData() {

		        List<Dept> l1 = deptServiceImple.fetchData();

		        return new ResponseEntity<List<Dept>>(l1, HttpStatus.OK);
		    }

		    @GetMapping("/single/{id}")
		    public ResponseEntity<Dept> singleData(@PathVariable int id) {

		        Dept d1 = deptServiceImple.fetchData(id);

		        return new ResponseEntity<Dept>(d1, HttpStatus.OK);
		    }

		    @PutMapping("/update/{id}")
		    public ResponseEntity<Dept> updateDept(@RequestBody Dept dept,
		            @PathVariable int id) {

		        Dept d1 = deptServiceImple.updateData(dept, id);

		        return new ResponseEntity<Dept>(d1, HttpStatus.CREATED);
		    }

		    @PostMapping("/save")
		    public ResponseEntity<Dept> saveDept(@RequestBody Dept dept) {

		        Dept d1 = deptServiceImple.saveData(dept);

		        return new ResponseEntity<Dept>(d1, HttpStatus.CREATED);
		    }

		    @DeleteMapping("/delete/{id}")
		    public ResponseEntity<String> deleteDept(@PathVariable int id) {

		        deptServiceImple.deleteData(id);

		        return new ResponseEntity<String>(
		                "Dept Deleted Successfully",
		                HttpStatus.OK);
		    }
		
}
