package com.example.rectangulo

import com.example.rectangulo.View.Cls_RectanguloView
import com.example.rectangulo.Presenter.Cls_RectanguloPresenter


fun main(){
    println("--- Calculadora Rectangulos ---")
    val vista= Cls_RectanguloView()
    val presenter= Cls_RectanguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}