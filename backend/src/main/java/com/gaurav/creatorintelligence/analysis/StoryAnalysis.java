package com.gaurav.creatorintelligence.analysis;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="story_analyses")
public class StoryAnalysis {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(length=100) private String creatorUsername;
 @Column(length=500) private String sourceUrl;
 @Column(length=200) private String brand;
 @Column(length=200) private String product;
 @Column(length=100) private String offer;
 @Column(length=200) private String callToAction;
 @Column(length=500) private String detectedUrl;
 @Column(length=100) private String category;
 @Column(columnDefinition="nvarchar(max)") private String extractedText;
 @Column(columnDefinition="nvarchar(max)") private String rawJson;
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public String getCreatorUsername(){return creatorUsername;} public void setCreatorUsername(String v){creatorUsername=v;}
 public String getSourceUrl(){return sourceUrl;} public void setSourceUrl(String v){sourceUrl=v;}
 public String getBrand(){return brand;} public void setBrand(String v){brand=v;}
 public String getProduct(){return product;} public void setProduct(String v){product=v;}
 public String getOffer(){return offer;} public void setOffer(String v){offer=v;}
 public String getCallToAction(){return callToAction;} public void setCallToAction(String v){callToAction=v;}
 public String getDetectedUrl(){return detectedUrl;} public void setDetectedUrl(String v){detectedUrl=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getExtractedText(){return extractedText;} public void setExtractedText(String v){extractedText=v;}
 public String getRawJson(){return rawJson;} public void setRawJson(String v){rawJson=v;}
 public Instant getCreatedAt(){return createdAt;}
}
