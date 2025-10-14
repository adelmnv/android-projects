package com.example.sis2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class Post (
    var imgUrl: String,
    var category: String,
    var header: String,
    var author: String,
    var isSaved: Boolean = false
) : Parcelable
