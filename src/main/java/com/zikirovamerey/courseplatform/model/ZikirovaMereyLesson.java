package com.zikirovamerey.courseplatform.model;

import jakarta.persistence.*;

@Entity
@Table(name = "zm_lessons")
public class ZikirovaMereyLesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 4000)
    private String content;

    private Integer orderIndex;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private ZikirovaMereyCourse course;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Integer getOrderIndex() { return orderIndex; }
    public void setOrderIndex(Integer orderIndex) { this.orderIndex = orderIndex; }

    public ZikirovaMereyCourse getCourse() { return course; }
    public void setCourse(ZikirovaMereyCourse course) { this.course = course; }
}
