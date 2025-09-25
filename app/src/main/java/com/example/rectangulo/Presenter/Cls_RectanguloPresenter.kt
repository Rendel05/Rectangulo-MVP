package com.example.rectangulo.Presenter
import com.example.rectangulo.Contract.RectanguloContract
import com.example.rectangulo.Model.Cls_RectanguloModel
import com.example.rectangulo.View.Cls_RectanguloView

class Cls_RectanguloPresenter (private val vista: Cls_RectanguloView): RectanguloContract.RectanguloPresenter {

    private val model: RectanguloContract.RectanguloModel = Cls_RectanguloModel()

    override fun CalculaArea(lado1: Float, lado2: Float) {
        if (model.VerificarRectangulo(lado1, lado2)) {
            val a = model.CalcularArea(lado1, lado2)
            vista.ShowArea(a)
        } else {
            vista.ShowError()
        }
    }


        override fun CalculaPerimetro(lado1: Float, lado2: Float) {
            if(model.VerificarRectangulo(lado1,lado2)){
                val p=model.CalcularPerimetro(lado1,lado2)
                vista.ShowPerimetro(p)
            }else{
                vista.ShowError()
            }

        }


    }


