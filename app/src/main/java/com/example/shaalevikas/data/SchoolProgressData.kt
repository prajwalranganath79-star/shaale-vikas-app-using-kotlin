package com.example.shaalevikas.data

import android.content.Context

fun saveProgress(
    context: Context,
    roofProgress: Float,
    deskProgress: Float,
    libraryProgress: Float
) {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)

    sharedPreferences.edit()
        .putFloat("roof_progress", roofProgress)
        .putFloat("desk_progress", deskProgress)
        .putFloat("library_progress", libraryProgress)
        .apply()
}

fun getRoofProgress(context: Context): Float {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getFloat("roof_progress", 0.60f)
}

fun getDeskProgress(context: Context): Float {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getFloat("desk_progress", 0.35f)
}

fun getLibraryProgress(context: Context): Float {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getFloat("library_progress", 0.80f)
}

fun saveNeedTitles(
    context: Context,
    firstNeed: String,
    secondNeed: String,
    thirdNeed: String
) {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)

    sharedPreferences.edit()
        .putString("first_need", firstNeed)
        .putString("second_need", secondNeed)
        .putString("third_need", thirdNeed)
        .apply()
}

fun getFirstNeedTitle(context: Context): String {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getString("first_need", "Classroom Roof Leakage") ?: "Classroom Roof Leakage"
}

fun getSecondNeedTitle(context: Context): String {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getString("second_need", "Broken Student Desks") ?: "Broken Student Desks"
}

fun getThirdNeedTitle(context: Context): String {
    val sharedPreferences = context.getSharedPreferences("school_progress", Context.MODE_PRIVATE)
    return sharedPreferences.getString("third_need", "Library Paint Work") ?: "Library Paint Work"
}
