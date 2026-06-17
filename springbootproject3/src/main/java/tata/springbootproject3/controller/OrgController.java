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

import tata.springbootproject3.entity.Org;
import tata.springbootproject3.serviceimple.OrgserviceImple;

@RestController
@RequestMapping("/Org")
public class OrgController {
	@Autowired
	private OrgserviceImple orgserviceImple;

	public OrgController() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OrgController(OrgserviceImple orgserviceImple) {
		super();
		this.orgserviceImple = orgserviceImple;
	}
	
    @GetMapping("/All")
    public ResponseEntity<List<Org>> allData() {

        List<Org> l1 = orgserviceImple.fetchData();

        return new ResponseEntity<List<Org>>(l1, HttpStatus.OK);
    }

    @GetMapping("/single/{id}")
    public ResponseEntity<Org> singleData(@PathVariable int id) {

        Org o1 = orgserviceImple.fetchData(id);

        return new ResponseEntity<Org>(o1, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Org> updateOrg(@RequestBody Org org,
            @PathVariable int id) {

        Org o1 = orgserviceImple.updateData(org, id);

        return new ResponseEntity<Org>(o1, HttpStatus.CREATED);
    }

    @PostMapping("/save")
    public ResponseEntity<Org> saveOrg(@RequestBody Org org) {

        Org o1 = orgserviceImple.saveData(org);

        return new ResponseEntity<Org>(o1, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrg(@PathVariable int id) {

        orgserviceImple.deleteData(id);

        return new ResponseEntity<String>(
                "Org Deleted Successfully",
                HttpStatus.OK);
    }
}
	