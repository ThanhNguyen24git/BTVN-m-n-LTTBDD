package com.example.btvn004

/**
 * Singleton Object (Data Management) to transfer data between Activities
 */
object DataHolder {
    // Variable to store Email (from screen 1)
    var userEmail: String? = null

    // Variable to store new Password (from screen 3 - not used in Firebase default flow)
    var newPassword: String? = null
}
