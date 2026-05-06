package com.example.moodleassignment.data.model

import com.google.gson.annotations.SerializedName

data class GradeReportDto(
    @SerializedName("usergrades") val usergrades: List<UserGradeDto>?,
    @SerializedName("warnings") val warnings: List<WarningDto>?
)

data class UserGradeDto(
    @SerializedName("courseid") val courseid: Int?,
    @SerializedName("courseidnumber") val courseidnumber: String?,
    @SerializedName("userid") val userid: Int?,
    @SerializedName("userfullname") val userfullname: String?,
    @SerializedName("useridnumber") val useridnumber: String?,
    @SerializedName("maxdepth") val maxdepth: Int?,
    @SerializedName("gradeitems") val gradeitems: List<GradeItemDto>?
)

data class GradeItemDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("itemname") val itemname: String?,
    @SerializedName("itemtype") val itemtype: String?,
    @SerializedName("itemmodule") val itemmodule: String?,
    @SerializedName("iteminstance") val iteminstance: Int?,
    @SerializedName("itemnumber") val itemnumber: Int?,
    @SerializedName("idnumber") val idnumber: String?,
    @SerializedName("categoryid") val categoryid: Int?,
    @SerializedName("outcomeid") val outcomeid: Int?,
    @SerializedName("scaleid") val scaleid: Int?,
    @SerializedName("locked") val locked: Boolean?,
    @SerializedName("cmid") val cmid: Int?,
    @SerializedName("weightraw") val weightraw: Double?,
    @SerializedName("weightformatted") val weightformatted: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("graderaw") val graderaw: Double?,
    @SerializedName("gradedatesubmitted") val gradedatesubmitted: Long?,
    @SerializedName("gradedategraded") val gradedategraded: Long?,
    @SerializedName("gradehiddenbydate") val gradehiddenbydate: Boolean?,
    @SerializedName("gradeneedsupdate") val gradeneedsupdate: Boolean?,
    @SerializedName("gradeishidden") val gradeishidden: Boolean?,
    @SerializedName("gradeislocked") val gradeislocked: Boolean?,
    @SerializedName("gradeisoverridden") val gradeisoverridden: Boolean?,
    @SerializedName("gradeformatted") val gradeformatted: String?,
    @SerializedName("grademin") val grademin: Double?,
    @SerializedName("grademax") val grademax: Double?,
    @SerializedName("rangeformatted") val rangeformatted: String?,
    @SerializedName("percentageformatted") val percentageformatted: String?,
    @SerializedName("lettergradeformatted") val lettergradeformatted: String?,
    @SerializedName("rank") val rank: Int?,
    @SerializedName("numusers") val numusers: Int?,
    @SerializedName("averageformatted") val averageformatted: String?,
    @SerializedName("feedback") val feedback: String?,
    @SerializedName("feedbackformat") val feedbackformat: Int?
)

data class WarningDto(
    @SerializedName("item") val item: String?,
    @SerializedName("itemid") val itemid: Int?,
    @SerializedName("warningcode") val warningcode: String?,
    @SerializedName("message") val message: String?
)
