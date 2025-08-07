package vtech.train;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrainServiceImplementation implements TrainServices {
	@Autowired
	public TrainRepository repo;
	

	@Override
	public List<Train> getAllTrain() {
		return repo.findAll();
	}

	@Override
	public Train getById(Long id) {
		return repo.findById(id)
				.orElse(null);
				
	}

	@Override
	public Train create(Train train) {
		return repo.save(train);
	}

	@Override
	public Train update(Long id,Train train) {
		Train  existingtrain = getById(id);
		existingtrain.setTrainName(train.getTrainName());
		existingtrain.setSource(train.getSource());
		existingtrain.setDestination(train.getDestination());
		existingtrain.setStartTime(train.getStartTime());
		repo.save(existingtrain);
		return train;
	}

	@Override
	public void delete(Long id) {
		repo.deleteById(id);
		
	}
	

//	@Override
//	public List<Train> getTrainDepartDate(LocalDate depDate) {
//		return repo.getTrainDepartDate(depDate)	}
	

}
