package br.com.erolkss.coffeeshop.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import br.com.erolkss.coffeeshop.Domain.BannerModel
import br.com.erolkss.coffeeshop.Domain.CategoryModel
import br.com.erolkss.coffeeshop.Domain.ItemsModel
import br.com.erolkss.coffeeshop.repository.MainRepository

class MainViewModel : ViewModel() {
    private val repository = MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>> {
        return repository.loadBanner()
    }

    fun loadCategory(): LiveData<MutableList<CategoryModel>> {
        return repository.loadCategory()
    }

    fun loadPopular(): LiveData<MutableList<ItemsModel>> {
        return repository.loadPopular()
    }

    fun loadItems(categoryId: String): LiveData<MutableList<ItemsModel>> {
        return repository.loadItemCategory(categoryId)
    }
}