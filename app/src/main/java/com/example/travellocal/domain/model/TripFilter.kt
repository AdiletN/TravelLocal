package com.example.travellocal.domain.model

enum class SortType {
    Difficulty, Time, Review, Metr
}

enum class SortOrder {
    Ascending, Descending
}

data class FilterOption(
    val display: String,
    val type: SortType,
    val order: SortOrder
)

val AllFilterOptions = listOf(
    FilterOption("Difficulty: Easy to Hard", SortType.Difficulty, SortOrder.Ascending),
    FilterOption("Difficulty: Hard to Easy", SortType.Difficulty, SortOrder.Descending),
    FilterOption("Time: Shortest to Longest", SortType.Time, SortOrder.Ascending),
    FilterOption("Time: Longest to Shortest", SortType.Time, SortOrder.Descending),
    FilterOption("Review: Low to High (0 to 5)", SortType.Review, SortOrder.Ascending),
    FilterOption("Review: High to Low (5 to 0)", SortType.Review, SortOrder.Descending),
    FilterOption("Altitude: Low to High", SortType.Metr, SortOrder.Ascending),
    FilterOption("Altitude: High to Low", SortType.Metr, SortOrder.Descending)
)

val DifficultyMap = mapOf(
    "Easy" to 1,
    "Medium" to 2,
    "Hard" to 3
)
