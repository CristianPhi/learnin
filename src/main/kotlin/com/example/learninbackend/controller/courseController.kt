package com.example.learninbackend.controller

import com.example.learninbackend.model.Course
import com.example.learninbackend.repository.CourseRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/courses")
class CourseController(private val courseRepository: CourseRepository) {
    @GetMapping
    fun getAllCourses(@RequestParam(required = false) category: String?):
            ResponseEntity<List<Course>>{
        val result = if(category != null && category != "") {
            courseRepository.findByCategory(category)
        }
        else{
            courseRepository.findAll()
        }
        return ResponseEntity.ok(result)
    }

    @PostMapping
    fun addCourse (@RequestBody course:Course): ResponseEntity<Course> {
        return ResponseEntity.ok(courseRepository.save(course))
    }

}