package next.school.cesar.m5.documentimageprocessor.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import next.school.cesar.m5.documentimageprocessor.entities.ImageEntity;
import next.school.cesar.m5.documentimageprocessor.exception.NextApplicationException;
import next.school.cesar.m5.documentimageprocessor.output.FileBytesOutputDTO;
import next.school.cesar.m5.documentimageprocessor.output.ImageFileOutputDTO;
import next.school.cesar.m5.documentimageprocessor.repositories.ImageRepository;

@Service
public class ImageService {
	
	@Autowired
	public  ImageRepository repository;
	
	public FileBytesOutputDTO getImageById(long image_id) {
		ImageEntity input = repository.findById(image_id).orElseThrow(() -> new NextApplicationException("Imagem não encontrada!")); //pesquisar orElseThrow -> ou captura a exceção ou retorna classe de output
		FileBytesOutputDTO output = new FileBytesOutputDTO();
		output.setType(input.getType());
		output.setName(input.getName());
		output.setBytes(input.getImageBytes());
		return output;
		
	}

	public List<ImageFileOutputDTO> getImageListById(long id) {
		List<ImageEntity>input = repository.findAllByExcelfile_ExcelId(id);
		List<ImageFileOutputDTO> output = new ArrayList<>();
		for (ImageEntity imageFileOutputDTO : input) {
			ImageFileOutputDTO item = new ImageFileOutputDTO();
			item.setId(imageFileOutputDTO.getImageId());
			item.setName(imageFileOutputDTO.getName());
			item.setType(imageFileOutputDTO.getType());
			output.add(item);
		}
		return output;
	}
	
}
