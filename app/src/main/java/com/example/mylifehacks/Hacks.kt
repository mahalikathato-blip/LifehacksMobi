package com.example.mylifehacks

data class Question(
    val text: String,
    val answer: Boolean
)

object QuestionBank {
    val questions = listOf(
        Question("Putting a wooden spoon over a boiling pot prevents it from overflowing.", true),
        Question("Using a straw is an effective way to remove stems from strawberries.", true),
        Question("Charging your phone in Airplane Mode makes it charge slower.", false),
        Question("Rubbing a walnut on scratched wooden furniture can help hide the scratches.", true),
        Question("A hairdryer can be used to remove water rings from wooden tables.", true),
        Question("Storing tomatoes in the fridge keeps them fresh and flavorful for longer.", false),
        Question("Using a binder clip can help you get every last bit of toothpaste out of the tube.", true),
        Question("Adding salt to water makes it boil significantly faster.", false),
        Question("Cleaning your microwave is easier if you heat a bowl of water with lemon slices first.", true),
        Question("Rice is the best way to dry out a phone that has been dropped in water.", false)
    )
}
