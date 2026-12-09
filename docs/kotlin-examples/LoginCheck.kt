package docs.kotlinexamples

fun isValidLogin(username: String, password: String): Boolean {
    val normalizedUsername = username.trim()

    return normalizedUsername.isNotEmpty() &&
        password.length >= 8
}

fun main() {
    val username = "octoacme"
    val password = "welcome123"

    println("Login valid: ${isValidLogin(username, password)}")
}
