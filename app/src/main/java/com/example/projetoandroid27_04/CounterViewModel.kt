package com.example.projetoandroid27_04

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.DEFAULT_CONCURRENCY
import kotlinx.coroutines.flow.MutableStateFlow

class CounterViewModel: ViewModel() {

    private val _count = MutableStateFlow(0)

    val count = _count

    fun increment(){
        _count.value++
    }

    fun decrement(){
        _count.value--
    }

    fun reset(){
        _count.value = 0
    }



}