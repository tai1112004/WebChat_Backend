package WebChat.API;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class test {
	@Autowired
    private SimpMessagingTemplate messagingTemplate;
@GetMapping("/api/webchat/test")
public String testAPI()
	{
		return "done" ;
	}
@GetMapping("/test-direct-message")
public String testDirectMessage() {
    Map<String, Object> testData = new HashMap<>();
    testData.put("id", 999L);
    testData.put("content", "TEST MESSAGE FROM ENDPOINT");
    testData.put("createAt", LocalDate.now().toString());
    testData.put("sender", "SYSTEM");
    
    System.out.println(" Sending test message directly to tai1");
    messagingTemplate.convertAndSendToUser("tai1", "/queue/chatUpdates", testData);
    
    return "Test message sent";
}
}
