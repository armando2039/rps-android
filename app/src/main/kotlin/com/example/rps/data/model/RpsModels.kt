package com.example.rps.data.model

enum class RpsMove { ROCK, PAPER, SCISSORS }

enum class RpsOutcome { WIN, LOSE, DRAW }

enum class RpsRule { DRAW, ROCK_BEATS_SCISSORS, PAPER_BEATS_ROCK, SCISSORS_BEATS_PAPER }

data class RpsPlayResponse(
    val playerMove: RpsMove,
    val serverMove: RpsMove,
    val outcome: RpsOutcome,
    val message: String,
    val rule: RpsRule,
    val timestamp: String
)
