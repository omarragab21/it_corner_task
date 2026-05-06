package com.example.moodleassignment.data.repository

import com.example.moodleassignment.core.Constants
import com.example.moodleassignment.core.ErrorHandler
import com.example.moodleassignment.core.NetworkResult
import com.example.moodleassignment.data.remote.MoodleApiService
import com.example.moodleassignment.domain.mapper.MoodleMapper
import com.example.moodleassignment.domain.model.Course
import com.example.moodleassignment.domain.model.CourseSection
import com.example.moodleassignment.domain.model.GradeItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MoodleRepositoryImpl(
    private val apiService: MoodleApiService
) : MoodleRepository {

    override suspend fun getCourses(): NetworkResult<List<Course>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCourses(
                token = Constants.WS_TOKEN,
                format = Constants.WS_FORMAT,
                function = Constants.WS_FUNC_COURSES,
                userId = Constants.USER_ID
            )
            NetworkResult.Success(MoodleMapper.mapToCourseList(response))
        } catch (e: Exception) {
            NetworkResult.Error(ErrorHandler.getErrorMessage(e))
        }
    }

    override suspend fun getCourseContents(courseId: Int): NetworkResult<List<CourseSection>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCourseContents(
                token = Constants.WS_TOKEN,
                format = Constants.WS_FORMAT,
                function = Constants.WS_FUNC_COURSE_CONTENTS,
                courseId = courseId
            )
            NetworkResult.Success(MoodleMapper.mapToCourseSectionList(response))
        } catch (e: Exception) {
            NetworkResult.Error(ErrorHandler.getErrorMessage(e))
        }
    }

    override suspend fun getGrades(): NetworkResult<List<GradeItem>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getGrades(
                token = Constants.WS_TOKEN,
                format = Constants.WS_FORMAT,
                function = Constants.WS_FUNC_USER_GRADES,
                userId = Constants.USER_ID
            )
            NetworkResult.Success(MoodleMapper.mapToGradeItemList(response))
        } catch (e: Exception) {
            NetworkResult.Error(ErrorHandler.getErrorMessage(e))
        }
    }
}
