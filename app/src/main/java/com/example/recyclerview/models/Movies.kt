package com.example.recyclerview.models

class Movies {
    var image : Int? = null
    lateinit var name : String
    lateinit var year : String

    constructor(image: Int, name: String, year: String) {
        this.image = image
        this.name = name
        this.year = year
    }
}