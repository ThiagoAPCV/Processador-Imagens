package next.school.cesar.m5.documentimageprocessor.input;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageInputDTO {
		
		private String name;
		private String type;
		private byte[] imageBytes;

	}
