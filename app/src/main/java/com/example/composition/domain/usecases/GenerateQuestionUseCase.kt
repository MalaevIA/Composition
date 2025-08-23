package com.example.composition.domain.usecases

import com.example.composition.domain.entity.Question
import com.example.composition.domain.repositoy.GameRepository

class GenerateQuestionUseCase(
    private val repository: GameRepository
) {


    operator fun invoke(maxSumValue: Int):Question{
        return repository.generateQuestion(maxSumValue, COUNT_OF_OPTIONS)
    }

    private companion object{
        private const val COUNT_OF_OPTIONS = 6
    }

}