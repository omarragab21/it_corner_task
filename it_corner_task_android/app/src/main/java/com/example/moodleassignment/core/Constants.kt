package com.example.moodleassignment.core

object Constants {
    const val BASE_URL = "https://moodle.itcorner.qzz.io/"
    const val WS_TOKEN = "c269d73b8ec3265227714bf37f4dd2e4"
    const val USER_ID = 1003
    const val WS_FORMAT = "json"

    // WS Functions
    const val WS_FUNC_COURSES = "core_enrol_get_users_courses"
    const val WS_FUNC_COURSE_CONTENTS = "core_course_get_contents"
    const val WS_FUNC_USER_GRADES = "gradereport_user_get_grade_items"
}
