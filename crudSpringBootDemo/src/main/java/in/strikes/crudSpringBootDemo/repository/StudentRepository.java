package in.strikes.crudSpringBootDemo.repository;

import in.strikes.crudSpringBootDemo.entity.student;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<student , Long> {

    Optional<student> findByIdAndDeletedIsFalse(Long id);
    List<student> findByDeletedIsFalse();
}





// SQL --> methods (spring JPA)
// create -- > save()  --> Insert into student();
// Read All --> findAll --> select +from student;
//Read one --> find() --> select
// Delete --> deleteById()
// Update --> save()
//   --> existsById()
// repository --> JPArepo






