package com.guandong.management.controller;

import com.guandong.management.model.College;
import com.guandong.management.model.ClassInfo;
import com.guandong.management.model.Major;
import com.guandong.management.service.BasicDataStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    @GetMapping("/summary")
    public Map<String, Integer> summary() {
        Map<String, Integer> result = new LinkedHashMap<>();
        result.put("colleges", colleges.count());
        result.put("majors", majors.count());
        result.put("classes", classes.count());
        return result;
    }

    @GetMapping("/colleges")
    public List<College> listColleges(@RequestParam(value = "keyword", required = false) String keyword) {
        return colleges.list(keyword);
    }

    @PostMapping("/colleges")
    public College addCollege(@RequestBody College college) {
        return colleges.save(college);
    }

    @GetMapping("/majors")
    public List<Major> listMajors(@RequestParam(value = "keyword", required = false) String keyword) {
        return majors.list(keyword);
    }

    @PostMapping("/majors")
    public Major addMajor(@RequestBody Major major) {
        if (!colleges.exists(major.getCollegeId())) {
            throw new IllegalArgumentException("所属学院不存在");
        }
        return majors.save(major);
    }

    @GetMapping("/classes")
    public List<ClassInfo> listClasses(@RequestParam(value = "keyword", required = false) String keyword) {
        return classes.list(keyword);
    }

    @PostMapping("/classes")
    public ClassInfo addClass(@RequestBody ClassInfo classInfo) {
        if (!colleges.exists(classInfo.getCollegeId())) {
            throw new IllegalArgumentException("所属学院不存在");
        }
        if (!majors.exists(classInfo.getMajorId())) {
            throw new IllegalArgumentException("所属专业不存在");
        }
        return classes.save(classInfo);
    }

    @DeleteMapping("/colleges/{id}")
    public ResponseEntity<Void> deleteCollege(@PathVariable("id") Long id) {
        colleges.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/majors/{id}")
    public ResponseEntity<Void> deleteMajor(@PathVariable("id") Long id) {
        majors.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/classes/{id}")
    public ResponseEntity<Void> deleteClass(@PathVariable("id") Long id) {
        classes.delete(id);
        return ResponseEntity.noContent().build();
    }
}
