package com.example.stackexchangedemo.presentation.search

import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val repository = mockk<UserRepository>()

    private lateinit var viewModel: SearchViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = SearchViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `QueryChanged updates query in state`() {
        viewModel.onAction(SearchAction.QueryChanged("test"))
        assertEquals("test", viewModel.state.value.query)
    }

    @Test
    fun `SearchClicked with blank query does not trigger loading`() = runTest {
        viewModel.onAction(SearchAction.SearchClicked)
        assertFalse(viewModel.state.value.isLoading)
        assertTrue(viewModel.state.value.users.isEmpty())
    }

    @Test
    fun `SearchClicked with whitespace-only query does not trigger loading`() = runTest {
        viewModel.onAction(SearchAction.QueryChanged("   "))
        viewModel.onAction(SearchAction.SearchClicked)
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun `SearchClicked with valid query shows results on success`() = runTest {
        val users = listOf(
            User(1, "User One", 10, null, null, 0L),
            User(2, "User Two", 20, null, "Manila", 0L)
        )
        coEvery { repository.searchUsers(any()) } returns Result.success(users)

        viewModel.onAction(SearchAction.QueryChanged("User"))
        viewModel.onAction(SearchAction.SearchClicked)

        assertEquals(users, viewModel.state.value.users)
        assertFalse(viewModel.state.value.isLoading)
        assertNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun `SearchClicked on network failure shows error message`() = runTest {
        coEvery { repository.searchUsers(any()) } returns Result.failure(RuntimeException("Network error"))

        viewModel.onAction(SearchAction.QueryChanged("Error"))
        viewModel.onAction(SearchAction.SearchClicked)

        assertEquals("Network error", viewModel.state.value.errorMessage)
        assertFalse(viewModel.state.value.isLoading)
        assertTrue(viewModel.state.value.users.isEmpty())
    }

    @Test
    fun `SearchClicked clears previous results before new search`() = runTest {
        val firstResults = listOf(User(1, "First", 100, null, null, 0L))
        val secondResults = listOf(User(2, "Second", 200, null, null, 0L))
        coEvery { repository.searchUsers("first") } returns Result.success(firstResults)
        coEvery { repository.searchUsers("second") } returns Result.success(secondResults)

        viewModel.onAction(SearchAction.QueryChanged("first"))
        viewModel.onAction(SearchAction.SearchClicked)
        assertEquals(firstResults, viewModel.state.value.users)

        viewModel.onAction(SearchAction.QueryChanged("second"))
        viewModel.onAction(SearchAction.SearchClicked)
        assertEquals(secondResults, viewModel.state.value.users)
    }

}