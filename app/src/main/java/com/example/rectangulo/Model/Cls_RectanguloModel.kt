package com.example.rectangulo.Model

import com.example.rectangulo.Contract.RectanguloContract
import kotlin.math.sqrt

class Cls_RectanguloModel: RectanguloContract.RectanguloModel {
    override fun CalcularArea(
        lado1: Float,
        lado2: Float,
    ): Float {
        val area: Float= lado1*lado2
        return area
    }

    override fun CalcularPerimetro(
        lado1: Float,
        lado2: Float,
    ): Float {
        return lado1+lado2+lado1+lado2
    }

    override fun VerificarRectangulo(
        lado1: Float,
        lado2: Float
    ): Boolean {
        return (lado1!=lado2)
    }


}