package com.example.moodleassignment.data.model

import com.google.gson.annotations.SerializedName

data class CourseDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("shortname") val shortname: String?,
    @SerializedName("fullname") val fullname: String?,
    @SerializedName("enrolledusercount") val enrolledusercount: Int?,
    @SerializedName("idnumber") val idnumber: String?,
    @SerializedName("visible") val visible: Int?,
    @SerializedName("summary") val summary: String?,
    @SerializedName("summaryformat") val summaryformat: Int?,
    @SerializedName("format") val format: String?,
    @SerializedName("showgrades") val showgrades: Boolean?,
    @SerializedName("lang") val lang: String?,
    @SerializedName("enablecompletion") val enablecompletion: Boolean?,
    @SerializedName("completionhaselements") val completionhaselements: Boolean?,
    @SerializedName("completionstrict") val completionstrict: Boolean?,
    @SerializedName("completed") val completed: Boolean?,
    @SerializedName("hasmoodleofficial") val hasmoodleofficial: Boolean?,
    @SerializedName("timeaccess") val timeaccess: Long?,
    @SerializedName("hidden") val hidden: Boolean?,
    @SerializedName("marker") val marker: Int?,
    @SerializedName("showactivitydates") val showactivitydates: Boolean?,
    @SerializedName("showcompletionconditions") val showcompletionconditions: Boolean?,
    @SerializedName("progress") val progress: Double?,
    @SerializedName("courseimage") val courseimage: String?
)
