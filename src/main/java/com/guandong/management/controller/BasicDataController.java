package com.guandong.management.controller;

import com.guandong.management.model.College;
import com.guandong.management.model.ClassInfo;
import com.guandong.management.model.Major;
import com.guandong.management.service.BasicDataStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BasicDataController {
    private final BasicDataStore<College> colleges = new BasicDataStore<>();
    private final BasicDataStore<Major> majors = new BasicDataStore<>();
    private final BasicDataStore<ClassInfo> classes = new BasicDataStore<>();

    public BasicDataController() {
        College college = new College();
        college.setCode("COL001");
        college.setName("人工智能与大数据学院");
        college.setShortName("智能学院");
        college.setLeader("孙鹏");
        college.setStatus("0");
        colleges.add(college);

        Major major = new Major();
        major.setCode("MAJ001");
        major.setName("计算机应用技术");
        major.setCollegeId(1L);
        major.setEducationLevel("专科");
        major.setLengthOfSchooling(3);
        major.setStatus("0");
        majors.add(major);

        ClassInfo classInfo = new ClassInfo();
        classInfo.setCode("CLS001");
        classInfo.setName("计应2401班");
        classInfo.setCollegeId(1L);
        classInfo.setMajorId(1L);
        classInfo.setGrade("2024");
        classInfo.setHeadTeacher("孙鹏");
        classInfo.setStudentCount(45);
        classInfo.setStatus("0");
        classes.add(classInfo);
    }

    @GetMapping("/colleges")
    public List<College> listColleges() {
        return colleges.list();
    }

    @PostMapping("/colleges")
    public College addCollege(@RequestBody College college) {
        return colleges.add(college);
    }

    @GetMapping("/majors")
    public List<Major> listMajors() {
        return majors.list();
    }

    @PostMapping("/majors")
    public Major addMajor(@RequestBody Major major) {
        return majors.add(major);
    }

    @GetMapping("/classes")
    public List<ClassInfo> listClasses() {
        return classes.list();
    }

    @PostMapping("/classes")
    public ClassInfo addClass(@RequestBody ClassInfo classInfo) {
        return classes.add(classInfo);
    }
}
