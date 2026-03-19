package com.example.composesimple.data

data class Articulo(
    val id:Long = System.currentTimeMillis(),
    val nombre:String,
    val precio:Float
)
