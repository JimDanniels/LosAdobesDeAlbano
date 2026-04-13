package com.example.losadobesdealbano.model

class CuentaMesa (val mesa: Int) {
    // Lista privada... (se mantiene igual)
    private val _items: MutableList<ItemMesa> = mutableListOf()

    // Variable propina... (se mantiene igual)
    var aceptaPropina: Boolean = true

    // --- NUEVA FUNCIÓN ---
    // Limpia la lista antes de un nuevo cálculo en tiempo real
    fun limpiarItems() {
        _items.clear()
    }

    // Agrega un item... (se mantiene igual)
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val nuevoItem = ItemMesa(itemMenu, cantidad)
        _items.add(nuevoItem)
    }

    // Calcula la suma... (se mantiene igual)
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    // Calcula el 10%... (se mantiene igual)
    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            (calcularTotalSinPropina() * 0.1).toInt()
        } else {
            0
        }
    }

    // Resultado final... (se mantiene igual)
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}