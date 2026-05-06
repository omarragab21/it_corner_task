package com.example.moodleassignment.data.model

import com.google.gson.annotations.SerializedName

data class CourseContentDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("visible") val visible: Int?,
    @SerializedName("summary") val summary: String?,
    @SerializedName("summaryformat") val summaryformat: Int?,
    @SerializedName("section") val section: Int?,
    @SerializedName("hiddenbynumsections") val hiddenbynumsections: Int?,
    @SerializedName("uservisible") val uservisible: Boolean?,
    @SerializedName("modules") val modules: List<ModuleDto>?
)

data class ModuleDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("url") val url: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("instance") val instance: Int?,
    @SerializedName("contextid") val contextid: Int?,
    @SerializedName("visible") val visible: Int?,
    @SerializedName("uservisible") val uservisible: Boolean?,
    @SerializedName("visibleoncoursepage") val visibleoncoursepage: Int?,
    @SerializedName("modicon") val modicon: String?,
    @SerializedName("modname") val modname: String?,
    @SerializedName("modplural") val modplural: String?,
    @SerializedName("indent") val indent: Int?,
    @SerializedName("onclick") val onclick: String?,
    @SerializedName("afterlink") val afterlink: String?,
    @SerializedName("customdata") val customdata: String?,
    @SerializedName("noviewlink") val noviewlink: Boolean?,
    @SerializedName("completion") val completion: Int?
)
