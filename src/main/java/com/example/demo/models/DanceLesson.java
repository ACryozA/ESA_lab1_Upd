package com.example.demo.models;

import jakarta.persistence.*;




@Entity
@Table(name = "DanceLesson")
public class DanceLesson {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "style")
    private String style;

    @Column(name = "level")
    private String level;

    @Column(name = "schedule")
    private String schedule;

    @Column(name = "teacher_id")
    private int teacher_id;

    public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getStyle() {
    return style;
}

public void setStyle(String style) {
    this.style = style;
}

public String getLevel() {
    return level;
}

public void setLevel(String level) {
    this.level = level;
}

public String getSchedule() {
    return schedule;
}

public void setSchedule(String schedule) {
    this.schedule = schedule;
}

public int getTeacher_id() {
    return teacher_id;
}

public void setTeacher_id(int teacher_id) {
    this.teacher_id = teacher_id;
}

    

}
