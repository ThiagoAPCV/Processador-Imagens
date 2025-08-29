package next.school.cesar.m5.documentimageprocessor.entities;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "image")

public class ImageEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long imageId;
	
	@Column(name="name_img", nullable = false)
	private String name;
	
	@Column(name="type", nullable = false)
	private String type;
	
    @Lob
    @Column(name = "image_file", columnDefinition="LONGBLOB")
    private byte[] imageBytes;

	@ManyToOne
	@JoinColumn(name = "excel_id", referencedColumnName = "excel_id") 
	private ExcelFileEntity excelfile;
	
	@CreatedDate
	@Column(name="create_date", nullable = false, updatable = false)
	private LocalDateTime createDate;

	public long getImageId() {
		return imageId;
	}

	public void setImageId(long image_id) {
		this.imageId = image_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public byte[] getImageBytes() {
		return imageBytes;
	}

	public void setImageBytes(byte[] imageBytes) {
		this.imageBytes = imageBytes;
	}

	public ExcelFileEntity getExcelfile() {
		return excelfile;
	}

	public void setExcelfile(ExcelFileEntity excelfile) {
		this.excelfile = excelfile;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}
	
	
}
