package com.example.moodleassignment.domain.mapper

import com.example.moodleassignment.data.model.CourseContentDto
import com.example.moodleassignment.data.model.CourseDto
import com.example.moodleassignment.data.model.GradeReportDto
import com.example.moodleassignment.domain.model.Course
import com.example.moodleassignment.domain.model.CourseSection
import com.example.moodleassignment.domain.model.GradeItem

object MoodleMapper {

    fun mapToCourseList(dtos: List<CourseDto>?): List<Course> {
        return dtos?.map { dto ->
            Course(
                id = dto.id ?: 0,
                shortName = dto.shortname.orEmpty(),
                fullName = dto.fullname.orEmpty(),
                progress = dto.progress,
                courseImage = dto.courseimage
            )
        } ?: emptyList()
    }

    fun mapToCourseSectionList(dtos: List<CourseContentDto>?): List<CourseSection> {
        return dtos?.map { dto ->
            CourseSection(
                id = dto.id ?: 0,
                name = dto.name.orEmpty(),
                modulesCount = dto.modules?.size ?: 0
            )
        } ?: emptyList()
    }

    fun mapToGradeItemList(dto: GradeReportDto?): List<GradeItem> {
        val gradeItems = mutableListOf<GradeItem>()
        dto?.usergrades?.forEach { userGrade ->
            val courseName = userGrade.courseidnumber ?: "Unknown Course"
            userGrade.gradeitems?.forEach { item ->
                if (item.itemtype != "course") { // Filter out the overall course grade if preferred, or keep it. Let's keep all or just valid ones.
                    gradeItems.add(
                        GradeItem(
                            id = item.id ?: 0,
                            name = item.itemname ?: "Overall Grade",
                            gradeFormatted = item.gradeformatted,
                            percentageFormatted = item.percentageformatted,
                            feedback = item.feedback,
                            courseName = courseName
                        )
                    )
                }
            }
        }
        return gradeItems
    }
}
