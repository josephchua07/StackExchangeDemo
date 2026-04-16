package com.example.stackexchangedemo.presentation.userdetail

import com.example.stackexchangedemo.domain.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserDetailViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    // "Apr 17, 2026" = 1_776_384_000
    private val testUser = User(
        userId = 1,
        displayName = "Joseph Chua",
        reputation = 1_000,
        profileImageUrl = "https://example.com/avatar.jpg",
        location = "Manila, Philippines",
        creationDate = 1_776_384_000L
    )

    lateinit var viewModel: UserDetailViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = UserDetailViewModel(testUser)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }



    @Test
    fun `init sets user in state`() {
        assertEquals(testUser, viewModel.state.value.user)
    }

    @Test
    fun `init formats creation date correctly`() {
        assertNotNull(viewModel.state.value.formattedDate)
        assertEquals("Apr 17, 2026", viewModel.state.value.formattedDate)
    }

    @Test
    fun `init with zero epoch produces a non-blank formatted date`() {
        val user = testUser.copy(creationDate = 0L)
        val viewModel = UserDetailViewModel(user)
        assert(viewModel.state.value.formattedDate.isNotBlank())
    }
}