

package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class MultipartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Lob
    private byte[] projectFile;

    @Lob
    private byte[] images;

	public void setProjectFile(byte[] bytes) {
		// TODO Auto-generated method stub
		this.projectFile=bytes;
		
	}

	public void setName(String name) {
		this.name=name;

	}

	public void setImages(byte[] bytes) {
		this.images=bytes;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public byte[] getProjectFile() {
		return projectFile;
	}

	public byte[] getImages() {
		return images;
	}
}
