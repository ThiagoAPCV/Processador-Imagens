package next.school.cesar.m5.documentimageprocessor.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import next.school.cesar.m5.documentimageprocessor.entities.ExcelFileEntity;


@Repository
public interface ExcelFileRepository extends JpaRepository<ExcelFileEntity, Long>{

	List<ExcelFileEntity> findAllByOrderByUpdateDateAsc();

}
