package vtech.train;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/all")
//@CrossOrigin(origins="http://localhost:4200/")
public class TrainController {
	@Autowired
	
	private TrainServiceImplementation trainService;
	
	@CrossOrigin(origins="http://localhost:3000/")
	
	@GetMapping
	public List<Train> getAll()
	{
		
		return trainService.getAllTrain();
		
	}
	@GetMapping("/find/{Id}")
	public ResponseEntity<Train> getById(@PathVariable Long Id) {
		Train train = trainService.getById(Id);
		if (train== null)
				{
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);				
				}
		return ResponseEntity.ok(train);
 	}
	@CrossOrigin(origins="http://localhost:3000/")
	@PostMapping("/add")
	public ResponseEntity<Train> create(@RequestBody Train train){
		Train tra = trainService.create(train);
		return new ResponseEntity("Created",HttpStatus.CREATED);
	}
	
	@CrossOrigin(origins="http://localhost:3000/")
	@PutMapping("/update/{Id}")
	public ResponseEntity<String> Update(@PathVariable Long Id, @RequestBody Train train){
		
		Train train1 = trainService.update(Id, train);
		return ResponseEntity.ok("Updated");
	}
	
	@CrossOrigin(origins="http://localhost:3000/")
	@DeleteMapping("/delete/{Id}")
	public ResponseEntity<Train> delete(@PathVariable Long Id){
		trainService.delete(Id);
		return new ResponseEntity("Train not found",HttpStatus.NOT_FOUND);
	}
//	@GetMapping("/date/{date}")
//	public ResponseEntity<List<Train>> getTrainDepartDate(@PathVariable LocalDate depDate){
//		List<Train> train = trainService.getTrainDepartDate(depDate);
//		if (train == null)
//				{
//					return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);				
//				}
//		return ResponseEntity.ok(train);
// 	}


}
