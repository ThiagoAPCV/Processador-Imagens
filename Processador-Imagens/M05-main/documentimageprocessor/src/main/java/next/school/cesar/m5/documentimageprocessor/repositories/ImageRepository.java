package next.school.cesar.m5.documentimageprocessor.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import next.school.cesar.m5.documentimageprocessor.entities.ImageEntity;

@Repository
public interface ImageRepository extends JpaRepository<ImageEntity, Long>{

	List<ImageEntity> findAllByExcelfile_ExcelId(long id);

}
