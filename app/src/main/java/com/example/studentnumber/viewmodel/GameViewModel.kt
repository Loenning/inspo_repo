package com.example.studentnumber.viewmodel

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs: SharedPreferences = application.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val questions: List<String>
    private val answers: List<String>
    private var questionIndices: List<Int> = emptyList()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    private val _userInput = MutableStateFlow("")
    val userInput: StateFlow<String> = _userInput

    private val _feedback = MutableStateFlow("")
    val feedback: StateFlow<String> = _feedback

    private val _gameFinished = MutableStateFlow(false)
    val gameFinished: StateFlow<Boolean> = _gameFinished

    private val _sessionQuestions = MutableStateFlow<List<String>>(emptyList())
    val sessionQuestions: StateFlow<List<String>> = _sessionQuestions

    private val _sessionAnswers = MutableStateFlow<List<String>>(emptyList())
    val sessionAnswers: StateFlow<List<String>> = _sessionAnswers

    init {
        val res = application.resources
        questions = res.getStringArray(R.array.math_questions).toList()
        answers = res.getStringArray(R.array.math_answers).toList()
        startNewGame()
    }

    fun getNumQuestions(): Int = prefs.getInt("num_questions", 5)

    fun setNumQuestions(num: Int) {
        prefs.edit().putInt("num_questions", num).apply()
    }

    fun startNewGame() {
        val numQuestions = getNumQuestions().coerceAtMost(questions.size)
        questionIndices = questions.indices.shuffled().take(numQuestions)
        _sessionQuestions.value = questionIndices.map { questions[it] }
        _sessionAnswers.value = questionIndices.map { answers[it] }
        _currentQuestionIndex.value = 0
        _score.value = 0
        _userInput.value = ""
        _feedback.value = ""
        _gameFinished.value = false
    }

    fun inputNumber(num: String) {
        if (_userInput.value.length < 3) {
            _userInput.value += num
        }
    }

    fun clearInput() {
        _userInput.value = ""
    }

    fun submitAnswer() {
        val idx = _currentQuestionIndex.value
        val correct = _sessionAnswers.value[idx]
        if (_userInput.value == correct) {
            _score.value += 1
            _feedback.value = getApplication<Application>().getString(R.string.correct_feedback)
        } else {
            _feedback.value = getApplication<Application>().getString(R.string.incorrect_feedback, correct)
        }
        viewModelScope.launch {
            kotlinx.coroutines.delay(1000)
            nextQuestion()
        }
    }

    private fun nextQuestion() {
        if (_currentQuestionIndex.value + 1 < _sessionQuestions.value.size) {
            _currentQuestionIndex.value += 1
            _userInput.value = ""
            _feedback.value = ""
        } else {
            _gameFinished.value = true
        }
    }
}

