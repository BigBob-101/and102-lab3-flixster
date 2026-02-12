package com.codepath.nationalparks

import com.google.gson.annotations.SerializedName

/**
 * The Model for storing a single park from the National Parks API.
 *
 * SerializedName tags MUST match the JSON response for the
 * object to correctly parse with the gson library.
 */
class NationalPark {

    // Name field
    @JvmField
    @SerializedName("title")
    var name: String? = null

    // Description field
    @JvmField
    @SerializedName("overview")
    var description: String? = null

    //TODO parkImageUrl
    @SerializedName("poster_path")
    var posterpath: String? = null

    // Convenience property to access the first image’s URL
    val imageUrl: String? get() = posterpath?.let{
        "https://image.tmdb.org/t/p/w500$it"
    }

    //TODO-STRETCH-GOALS
}
