package com.gaurav.creatorintelligence.analysis;
import com.fasterxml.jackson.databind.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;
@RestController @RequestMapping("/api/analyses")
public class AnalysisController {
 private final StoryAnalysisRepository repo; private final ObjectMapper mapper=new ObjectMapper();
 @Value("${app.ai-service-url}") private String aiUrl;
 public AnalysisController(StoryAnalysisRepository repo){this.repo=repo;}
 @GetMapping public List<StoryAnalysis> all(){return repo.findAll();}
 @PostMapping("/upload") public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
   @RequestParam(required=false) String creatorUsername,@RequestParam(required=false) String sourceUrl) throws Exception {
  if(file.isEmpty()) return ResponseEntity.badRequest().body("Image file is required");
  if(file.getSize()>15*1024*1024) return ResponseEntity.badRequest().body("Maximum upload size is 15 MB");
  String type=file.getContentType()==null?"":file.getContentType();
  if(!type.startsWith("image/")) return ResponseEntity.badRequest().body("Only image uploads are supported in this starter");
  ByteArrayResource resource=new ByteArrayResource(file.getBytes()) { public String getFilename(){return file.getOriginalFilename()==null?"story-image":file.getOriginalFilename();}};
  MultiValueMap<String,Object> body=new LinkedMultiValueMap<>(); body.add("file",resource);
  HttpHeaders headers=new HttpHeaders(); headers.setContentType(MediaType.MULTIPART_FORM_DATA);
  Map result=new RestTemplate().postForObject(aiUrl+"/analyze",new HttpEntity<>(body,headers),Map.class);
  StoryAnalysis a=new StoryAnalysis(); a.setCreatorUsername(creatorUsername); a.setSourceUrl(sourceUrl);
  a.setBrand(str(result,"brand")); a.setProduct(str(result,"product")); a.setOffer(str(result,"offer"));
  a.setCallToAction(str(result,"call_to_action")); a.setDetectedUrl(str(result,"detected_url"));
  a.setCategory(str(result,"category")); a.setExtractedText(str(result,"extracted_text"));
  a.setRawJson(mapper.writeValueAsString(result));
  StoryAnalysis saved=repo.save(a);
  Map<String,Object> response=new LinkedHashMap<>(result); response.put("analysis_id",saved.getId()); response.put("created_at",saved.getCreatedAt().toString());
  return ResponseEntity.ok(response);
 }
 private String str(Map m,String k){Object v=m.get(k); return v==null?null:String.valueOf(v);}
}
