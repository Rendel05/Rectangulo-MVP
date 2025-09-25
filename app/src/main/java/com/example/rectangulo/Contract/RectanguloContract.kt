package com.example.rectangulo.Contract

interface RectanguloContract {
    interface RectanguloModel{
        fun CalcularArea(lado1: Float, lado2:Float): Float
        fun CalcularPerimetro(lado1: Float, lado2:Float): Float
        fun VerificarRectangulo(lado1: Float,lado2: Float): Boolean
    }
    interface RectanguloPresenter{
        fun CalculaArea(lado1: Float,lado2: Float)
        fun CalculaPerimetro(lado1: Float, lado2: Float)
    }
    interface RectanguloVista{
        //fun ShowMenu()
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowError()
    }
}