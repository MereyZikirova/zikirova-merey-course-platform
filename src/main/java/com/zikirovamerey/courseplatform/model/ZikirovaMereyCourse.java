package com.zikirovamerey.courseplatform.model;

import jakarta.persistence.*;

@Entity
@Table(name = "zm_courses")
public class ZikirovaMereyCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private Double price;

    private Integer durationHours;

    private String coverFileName;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private ZikirovaMereyCategory category;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private ZikirovaMereyUser instructor;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getDurationHours() { return durationHours; }
    public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }

    public String getCoverFileName() { return coverFileName; }
    public void setCoverFileName(String coverFileName) { this.coverFileName = coverFileName; }

    public ZikirovaMereyCategory getCategory() { return category; }
    public void setCategory(ZikirovaMereyCategory category) { this.category = category; }

    public ZikirovaMereyUser getInstructor() { return instructor; }
    public void setInstructor(ZikirovaMereyUser instructor) { this.instructor = instructor; }
}
