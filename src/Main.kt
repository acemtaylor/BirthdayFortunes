fun main(args: Array<String>) {
    print("Please enter your name")
    val name = readLine()
    println("Hello $name")
    val birthday = getBirthday()
    getFortuneCookie(birthday)
}

fun getBirthday(): String? {
    println("Enter your birthday in Day Month format (e.g., 13 September):")
    val birthday = readLine()

    // Check if birthday is not null
    if (birthday != null) {
        // Split the input and check there's a month provided
        val monthName = birthday.split(" ").getOrNull(1)
        val months = listOf(
            "January", "February", "March", "April", "May",
            "June", "July", "August", "September", "October",
            "November", "December"
        )

        if (monthName != null && monthName in months) {
            println("Thank you for entering your birthday!")
            return monthName // Return the month for fortune cookie
        } else {
            println("Invalid month entered.")
            return null
        }
    } else {
        println("Please enter a valid date.")
        return null
    }
}

fun getFortuneCookie(month: String?) {
    val fortunes = mapOf(
        "January" to "You will have a great day!",
        "February" to "Things will go well for you today.",
        "March" to "Enjoy a wonderful day of success.",
        "April" to "Be humble and all will turn out well.",
        "May" to "Today is a good day for exercising restraint.",
        "June" to "Take it easy and enjoy life!",
        "July" to "Treasure your friends because they are your greatest fortune.",
        "August" to "You will have a great day!",
        "September" to "Things will go well for you today.",
        "October" to "Enjoy a wonderful day of success.",
        "November" to "Be humble and all will turn out well.",
        "December" to "Today is a good day for exercising restraint."
    )

    if (month != null && month in fortunes) {
        val fortune = fortunes[month]
        println("Your fortune is: $fortune")
    } else {
        println("Unable to determine fortune.")
    }
}
