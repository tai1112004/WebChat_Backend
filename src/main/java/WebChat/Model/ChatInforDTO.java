package WebChat.Model;

import java.util.List;

public class ChatInforDTO {
	long id , idRecevice;
	
	public String name , file_image, type; 
	List<ChatDetailsDTO> chatDetails  ;
	
	public long getIdRecevice() {
		return idRecevice;
	}
	public void setIdRecevice(long idRecevice) {
		this.idRecevice = idRecevice;
	}
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getFile_image() {
		return file_image;
	}
	public void setFile_image(String file_image) {
		this.file_image = file_image;
	}
	public List<ChatDetailsDTO> getChatDetails() {
		return chatDetails;
	}
	public void setChatDetails(List<ChatDetailsDTO> chatDetails) {
		this.chatDetails = chatDetails;
	} 
	
}
