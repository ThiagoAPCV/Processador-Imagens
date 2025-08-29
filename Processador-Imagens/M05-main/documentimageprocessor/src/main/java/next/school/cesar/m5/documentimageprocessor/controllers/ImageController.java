package next.school.cesar.m5.documentimageprocessor.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import next.school.cesar.m5.documentimageprocessor.output.FileBytesOutputDTO;
import next.school.cesar.m5.documentimageprocessor.output.ImageFileOutputDTO;
import next.school.cesar.m5.documentimageprocessor.services.ImageService;

@RestController
@RequestMapping("images")
public class ImageController {
	
	@Autowired
	private ImageService service;
	
	@GetMapping("{image_id}")
	public ResponseEntity<Resource> getImageById(@PathVariable("image_id") long id) {
		FileBytesOutputDTO image = service.getImageById(id);
		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + image.getName() + "\"");
		header.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(image.getType()))
				.headers(header)
				.body(new ByteArrayResource(image.getBytes()));
	}
	@GetMapping("list/{excel_id}")
	public ResponseEntity<List<ImageFileOutputDTO>> getImageListById(@PathVariable("excel_id") long id) {
		List<ImageFileOutputDTO> output = service.getImageListById(id);
		
		return ResponseEntity.ok(output);
	}
	

}
