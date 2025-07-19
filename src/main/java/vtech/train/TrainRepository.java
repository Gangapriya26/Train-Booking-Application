package vtech.train;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainRepository extends JpaRepository<Train, Long>{
	
//	@Query("Select t from Train t where t.trainDepartDate =:date") 
//	public List<Train> getTrainDepartDate(LocalDate depDate);

}
