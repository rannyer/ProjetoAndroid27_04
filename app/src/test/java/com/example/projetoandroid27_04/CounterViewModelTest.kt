package com.example.projetoandroid27_04

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CounterViewModelTest {


    @Test
    fun `when increment is called, count should increse`() = runTest{
        val viewModel = CounterViewModel()

        viewModel.increment()

        assertEquals(1, viewModel.count.value)
    }

    @Test
    fun `quando drecrementar deve diminuir o contator`() = runTest {
        val viewModel = CounterViewModel()

        viewModel.decrement()

        assertEquals(-1, viewModel.count.value)
    }

    @Test
    fun `quando resetar deve voltar para zero`() = runTest {
        val viewModel = CounterViewModel()

        viewModel.increment()
        viewModel.increment()
        viewModel.increment()
        viewModel.reset()

        assertEquals(0, viewModel.count.value)


    }








}