package next.school.cesar.m5.documentimageprocessor.output;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExcelFileOutputDTO {

	private long excelId;
	private String name;
	private LocalDateTime uploadDate;
	private LocalDateTime updateDate;
	
	
	
	
}
