package com.example.losadobesdealbano

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.losadobesdealbano.model.CuentaMesa
import com.example.losadobesdealbano.model.ItemMenu
import java.text.NumberFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    // 1. Declaración de Vistas (Inputs)
    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var swPropina: Switch

    // 2. Declaración de Vistas (Resultados Individuales)
    private lateinit var tvTotalPastelLine: TextView
    private lateinit var tvTotalCazuelaLine: TextView

    // 3. Declaración de Vistas (Resultados Finales)
    private lateinit var tvSubtotal: TextView
    private lateinit var tvPropina: TextView
    private lateinit var tvTotal: TextView

    // 4. Modelos de Negocio
    private val platoPastel = ItemMenu("Pastel de Choclo", 12000)
    private val platoCazuela = ItemMenu("Cazuela", 10000)
    private val cuentaMesa1 = CuentaMesa(1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- ENLACE SINTÁCTICO CORRECTO (Input) ---
        etCantPastel = findViewById(R.id.cantchoclo)
        etCantCazuela = findViewById(R.id.cantcazuela)
        swPropina = findViewById(R.id.SWpropina)

        // --- ENLACE SINTÁCTICO CORRECTO (Output Individual) ---
        // Aquí estaba el error fatal. Ahora apuntan a los TextView, no a las cajas de texto.
        tvTotalPastelLine = findViewById(R.id.tvTotalPastel)
        tvTotalCazuelaLine = findViewById(R.id.tvTotalCazuela)

        // --- ENLACE SINTÁCTICO CORRECTO (Output Final) ---
        tvSubtotal = findViewById(R.id.subtotal)
        tvPropina = findViewById(R.id.propina)
        tvTotal = findViewById(R.id.total)


        // --- LISTENERS (Sistema Nervioso) ---
        etCantPastel.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { actualizarCalculos() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        etCantCazuela.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { actualizarCalculos() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa1.aceptaPropina = isChecked
            actualizarCalculos()
        }

        // Ejecución inicial para estabilizar la UI
        actualizarCalculos()
    }

    // --- CAPA LÓGICA (Controlador) ---
    private fun actualizarCalculos() {
        // 1. Prevención de Bucle de Memoria
        cuentaMesa1.limpiarItems()

        // 2. Extracción y validación de datos
        val cantPastelStr = etCantPastel.text.toString()
        val cantCazuelaStr = etCantCazuela.text.toString()

        val cantPastel = if (cantPastelStr.isNotEmpty()) cantPastelStr.toInt() else 0
        val cantCazuela = if (cantCazuelaStr.isNotEmpty()) cantCazuelaStr.toInt() else 0

        // 3. Inyección al Modelo
        if (cantPastel > 0) cuentaMesa1.agregarItem(platoPastel, cantPastel)
        if (cantCazuela > 0) cuentaMesa1.agregarItem(platoCazuela, cantCazuela)

        // 4. Matemática Individual
        val totalIndividualPastel = cantPastel * platoPastel.precio
        val totalIndividualCazuela = cantCazuela * platoCazuela.precio

        // 5. Formateo y Renderizado
        val formatCLP = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))

        // Renderizado de Líneas Individuales
        tvTotalPastelLine.text = formatCLP.format(totalIndividualPastel)
        tvTotalCazuelaLine.text = formatCLP.format(totalIndividualCazuela)

        // Renderizado de Totales Maestros
        tvSubtotal.text = formatCLP.format(cuentaMesa1.calcularTotalSinPropina())
        tvPropina.text = formatCLP.format(cuentaMesa1.calcularPropina())
        tvTotal.text = formatCLP.format(cuentaMesa1.calcularTotalConPropina())
    }
}