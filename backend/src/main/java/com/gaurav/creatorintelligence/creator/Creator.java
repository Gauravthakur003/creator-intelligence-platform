package com.gaurav.creatorintelligence.creator;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.Instant;
@Entity @Table(name="creators", indexes={@Index(name="idx_creator_username", columnList="username", unique=true)})
public class Creator {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false, unique=true, length=80) private String username;
 @Column(length=500) private String profileUrl;
 @Column(length=120) private String displayName;
 @Column(length=100) private String niche;
 private Long followers;
 @Column(length=500) private String notes;
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public String getProfileUrl(){return profileUrl;} public void setProfileUrl(String v){profileUrl=v;}
 public String getDisplayName(){return displayName;} public void setDisplayName(String v){displayName=v;}
 public String getNiche(){return niche;} public void setNiche(String v){niche=v;}
 public Long getFollowers(){return followers;} public void setFollowers(Long v){followers=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
 public Instant getCreatedAt(){return createdAt;}
}
