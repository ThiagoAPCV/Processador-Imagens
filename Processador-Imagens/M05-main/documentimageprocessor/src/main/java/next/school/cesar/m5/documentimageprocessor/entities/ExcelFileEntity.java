package next.school.cesar.m5.documentimageprocessor.entities;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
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
@Table(name = "excelfile")
@SequenceGenerator(name = "excelId", allocationSize = 2)
//@


public class ExcelFileEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "excel_id")
	private long excelId;
	
	@Column(name="name_xlsx", nullable = false)
	private String name;
	
    @Lob
    @Column(name = "file_xlsx", columnDefinition="LONGBLOB")
    private byte[] fileBytes;
    
	@OneToMany (mappedBy = "imageId")
	private Set<ImageEntity> images= new HashSet<ImageEntity>();
	
	@CreatedDate
	@Column(name="upload_date", nullable = false, updatable = false)
	private LocalDateTime uploadDate;
	
	@LastModifiedDate
	@Column(name="update_date",nullable = false)
	private LocalDateTime updateDate;

	public long getExcelId() {
		return excelId;
	}

	public void setExcelId(long excelId) {
		this.excelId = excelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public byte[] getFileBytes() {
		return fileBytes;
	}

	public void setFileBytes(byte[] fileBytes) {
		this.fileBytes = fileBytes;
	}

	public Set<ImageEntity> getImages() {
		return images;
	}

	public void setImages(Set<ImageEntity> images) {
		this.images = images;
	}

	public LocalDateTime getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(LocalDateTime uploadDate) {
		this.uploadDate = uploadDate;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

}
