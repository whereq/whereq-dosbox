package com.whereq.dosbox

/**
 * The guest's Num Lock, as far as the app can know it.
 *
 * A guest booted by the app comes up with the BIOS Num Lock flag OFF: DOSBox
 * seeds the flag from the host's modifier state, and it reads that state only
 * once, at startup (`startup_state_numlock`, `src/gui/sdlmain.cpp`). A game
 * that reads the numeric keypad then sees the *cursor* form of every keypad
 * key and no movement key at all - Lode Runner binds MOVE RIGHT to the keypad
 * 6 and its runner stands still.
 *
 * The flag lives in the guest, not in the app, so the app only knows what it
 * has sent: every Num Lock the app pushes flips the guest's flag. A DOS
 * program that changes the flag itself is invisible here, and the user's own
 * Num Lock key is the way to correct that.
 */
object GuestNumLock {

    /** True when the app believes the guest's Num Lock is on. */
    var on: Boolean = false
        private set

    /** The guest booted again, so its Num Lock is back to off. */
    fun reset() {
        on = false
    }

    /** The app pushed a Num Lock key, so the guest's flag flipped. */
    fun toggled() {
        on = !on
    }
}
