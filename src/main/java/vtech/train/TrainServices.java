package vtech.train;

import java.time.LocalDate;
import java.util.List;

public interface TrainServices {
	
	List<Train>getAllTrain();
	Train getById(Long id);
	Train create(Train train);
	Train update(Long id,Train train);
	 void delete(Long id);
//	 List<Train> getTrainDepartDate(LocalDate depDate);
	 
}
