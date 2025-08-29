package next.school.cesar.m5.documentimageprocessor.services;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.ss.usermodel.PictureData;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import next.school.cesar.m5.documentimageprocessor.entities.ExcelFileEntity;
import next.school.cesar.m5.documentimageprocessor.entities.ImageEntity;
import next.school.cesar.m5.documentimageprocessor.exception.NextApplicationException;
import next.school.cesar.m5.documentimageprocessor.input.ImageInputDTO;
import next.school.cesar.m5.documentimageprocessor.output.ExcelFileOutputDTO;
import next.school.cesar.m5.documentimageprocessor.output.FileBytesOutputDTO;
import next.school.cesar.m5.documentimageprocessor.repositories.ExcelFileRepository;
import next.school.cesar.m5.documentimageprocessor.repositories.ImageRepository;

@Service
public class ExcelFileService {
	
	@Autowired
	public  ExcelFileRepository repository;
	
	@Autowired
	public ImageRepository imageRepository;
	
	public ExcelFileOutputDTO saveOrUpdate(MultipartFile excelFile) {
		
		//validar e pegar a lista de imagens com seus contentTypes ( criar ImageInputDTO --> criar package )
		List<ImageInputDTO> imageList = validateExcelFile(excelFile);
		
		// construir o que vai ser salvo no banco partir da entrada (new ExcelFileEntity)
		// Salvar ExcelEntityFile no banco
		ExcelFileEntity savedExcelFileEntity = saveExcelFileEntity(excelFile); 
		
		// salvar todas as imagens da lista da validação, ligando a elas a savedExcelFileEntity
		saveImages(imageList, savedExcelFileEntity);
		
		// construir a saída (nova classe - package outputs)   
		return buildOutputDTO(savedExcelFileEntity);
	}

	private void saveImages(List<ImageInputDTO> imageList, ExcelFileEntity savedExcelFileEntity) {
		List<ImageEntity> imagesToSave = new ArrayList<>();
		for (ImageInputDTO imageInputDTO : imageList) {
			ImageEntity image = new ImageEntity();
			image.setType(imageInputDTO.getType());
			image.setName(imageInputDTO.getName());
			image.setImageBytes(imageInputDTO.getImageBytes());
			image.setExcelfile(savedExcelFileEntity);
			imagesToSave.add(image);
		}
		imageRepository.saveAll(imagesToSave);
	}
	
	private List<ImageInputDTO> validateExcelFile(MultipartFile file) throws NextApplicationException {
        
		List<ImageInputDTO> output = new ArrayList<>();
		
		// Verifica se o arquivo está vazio (zero bytes)
        if (file.isEmpty()) {
            throw new NextApplicationException("O arquivo está vazio (zero bytes).") ;
        }

        // Verifica se o arquivo tem a extensão correta (.xlsx)
        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.endsWith(".xlsx")) {
        	throw new NextApplicationException ("O arquivo não é um arquivo Excel válido com a extensão .xlsx.");
        }
        
		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())){
			
			int cont = 0;
			List<? extends PictureData> list = workbook.getAllPictures();
			for (PictureData pictureData : list) {
				cont ++;
				ImageInputDTO imageInput = new ImageInputDTO();
				imageInput.setType(pictureData.getMimeType());
				imageInput.setName("imagem" + cont + "." + pictureData.suggestFileExtension());
				imageInput.setImageBytes(pictureData.getData());
				output.add(imageInput);
			}
		
		} catch (Exception e) {
			throw new NextApplicationException(e.getMessage());
		}
		if (output.isEmpty()) {
			throw new NextApplicationException("O arquivo não contém imagens.");
		}
        return output;
	}

	private ExcelFileOutputDTO buildOutputDTO(ExcelFileEntity input) {
		ExcelFileOutputDTO output = new ExcelFileOutputDTO();
		output.setExcelId(input.getExcelId());
		output.setName(input.getName());
		output.setUploadDate(input.getUploadDate());
		output.setUpdateDate(input.getUpdateDate());
		return output;
	}

	private ExcelFileEntity saveExcelFileEntity(MultipartFile excelFile) throws NextApplicationException {
		try {
			ExcelFileEntity input = new ExcelFileEntity();
			input.setName(excelFile.getOriginalFilename());
			input.setFileBytes(excelFile.getBytes());
			return repository.save(input);
			 
		} catch (Exception e) {
			throw new NextApplicationException(e.getMessage());
		}
	}
	
	public List<ExcelFileOutputDTO> getAllFiles(){
		List<ExcelFileOutputDTO> output = new ArrayList<ExcelFileOutputDTO>();
		List<ExcelFileEntity> excelFileEntities = repository.findAllByOrderByUpdateDateAsc();
		excelFileEntities.forEach(excel_file -> output.add(this.buildOutputDTO(excel_file)));
		return output;
		
	}
	
	
	public ExcelFileOutputDTO getFileDetailById(long excel_id) {
		try { ExcelFileEntity input = getExcelFileEntityById(excel_id); 
		return buildOutputDTO(input);
		} catch (Exception e) {
		      throw new NextApplicationException ("Arquivo não encontrado com id : " + excel_id);
		    }
			
	}

	private ExcelFileEntity getExcelFileEntityById(long excel_id) {
		return repository.findById(excel_id).orElseThrow(() -> new NextApplicationException("Arquivo não encontrado com  id : " + excel_id)); 
	}
	

	public FileBytesOutputDTO getFileById(long id) {
		ExcelFileEntity input = getExcelFileEntityById(id);
		FileBytesOutputDTO output = new FileBytesOutputDTO();
		output.setType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		output.setName(input.getName());
		output.setBytes(input.getFileBytes());
		return output;
	}
	
	public void deleteFileById(long excel_id) {
		ExcelFileEntity file = repository.findById(excel_id)
                .orElseThrow(() -> new NextApplicationException("Arquivo não encontrado com id : " + excel_id));
		
		
		   repository.deleteById(excel_id);
		}
	

}
