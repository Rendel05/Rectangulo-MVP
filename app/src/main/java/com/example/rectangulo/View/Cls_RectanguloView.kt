package com.example.rectangulo.View

import com.example.rectangulo.Contract.RectanguloContract

class Cls_RectanguloView: RectanguloContract.RectanguloVista {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter) {
        presenter = presentador
    }

    fun inicio() {
        println("--- Calculadora de Rectángulos ---")
        println("Captura el lado 1 del rectángulo")
        val l1 = readln().toFloat()
        println("Captura el lado 2 del rectángulo")
        val l2 = readln().toFloat()

        println("--- Menú de opciones...")
        println("[1]    Calcular el Área...")
        println("[2]    Calcular el Perímetro...")
        println("Elije una opción...")
        val op = readln().toString()

        when (op) {
            "1" -> presenter.CalculaArea(l1, l2)
            "2" -> presenter.CalculaPerimetro(l1, l2)
        }
    }

    override fun ShowArea(Area: Float) {
        println("El área del rectángulo es : ${Area} m2")
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perímetro del rectángulo es : ${Perimetro}")
    }

    override fun ShowError() {
        println("Los lados capturados no forman un rectángulo válido")
    }
}
