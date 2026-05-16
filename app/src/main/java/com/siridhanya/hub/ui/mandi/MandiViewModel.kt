package com.siridhanya.hub.ui.mandi

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.siridhanya.hub.data.model.MandiPrice
import com.siridhanya.hub.data.repository.DataRepository

class MandiViewModel : ViewModel() {

    private val allPrices = DataRepository.getMandiPrices()

    private val _prices = MutableLiveData<List<MandiPrice>>(allPrices)
    val prices: LiveData<List<MandiPrice>> = _prices

    private val _selectedFilter = MutableLiveData<String>("All")
    val selectedFilter: LiveData<String> = _selectedFilter

    val milletFilters = listOf("All", "Navane", "Sajje", "Baragu", "Ragi")

    fun filterByMillet(milletName: String) {
        _selectedFilter.value = milletName
        _prices.value = if (milletName == "All") {
            allPrices
        } else {
            allPrices.filter { it.milletName.contains(milletName, ignoreCase = true) }
        }
    }

    fun getPriceById(id: Int): MandiPrice? = allPrices.find { it.id == id }
}
