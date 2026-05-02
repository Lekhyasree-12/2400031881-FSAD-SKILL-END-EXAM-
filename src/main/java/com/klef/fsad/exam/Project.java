package com.klef.fsad.exam;
import javax.persistence.*;
import java.util.Date;

	@Entity
	@Table(name = "project")
	public class Project {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @Column(name = "name")
	    private String name;

	    @Column(name = "description")
	    private String description;

	    @Temporal(TemporalType.DATE)
	    private Date date;

	    @Column(name = "status")
	    private String status;

	    // Default Constructor
	    public Project() {}

	    // Parameterized Constructor
	    public Project(String name, String description, Date date, String status) {
	        this.name = name;
	        this.description = description;
	        this.date = date;
	        this.status = status;
	    }

	    // Getters & Setters

	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public Date getDate() {
	        return date;
	    }

	    public void setDate(Date date) {
	        this.date = date;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
	}

