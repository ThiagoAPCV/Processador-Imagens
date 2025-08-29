package next.school.cesar.m5.documentimageprocessor.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import next.school.cesar.m5.documentimageprocessor.output.ExcelFileOutputDTO;
import next.school.cesar.m5.documentimageprocessor.output.FileBytesOutputDTO;
import next.school.cesar.m5.documentimageprocessor.services.ExcelFileService;

@RestController
@RequestMapping("excel")
public class ExcelFileController {
	
	@Autowired
	private ExcelFileService service;
	
	@PostMapping("add")
	public ResponseEntity<ExcelFileOutputDTO> add (@RequestParam("file") MultipartFile excelFile) {
		
		ExcelFileOutputDTO output = service.saveOrUpdate(excelFile);
		
		return ResponseEntity.ok(output);
	}
		
	@GetMapping("list")
	public ResponseEntity<List<ExcelFileOutputDTO>> getAllFiles() {

	    List<ExcelFileOutputDTO> output = service.getAllFiles();
	    return ResponseEntity.ok(output);
	}
	
	@GetMapping("detail/{excel_id}") 
	public ResponseEntity<ExcelFileOutputDTO> getFileDetailById(@PathVariable("excel_id") long id) {
		ExcelFileOutputDTO output = service.getFileDetailById(id);
	      return ResponseEntity.ok(output);
	}
	
	@GetMapping("file/{excel_id}") 
	public ResponseEntity<ByteArrayResource> getExelFileById(@PathVariable("excel_id") long id) {
		FileBytesOutputDTO output = service.getFileById(id);
		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + output.getName() + "\"");
		header.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(output.getType()))
				.headers(header)
				.body(new ByteArrayResource(output.getBytes()));
	}
	
	
	@DeleteMapping("delete/{excel_id}")
	public ResponseEntity<String> deleteExcelFile(@PathVariable("excel_id") long excel_id) {
	   service.deleteFileById(excel_id);
	   return ResponseEntity.ok("Arquivo deletado com sucesso!");
	   
	}
	

    
}
