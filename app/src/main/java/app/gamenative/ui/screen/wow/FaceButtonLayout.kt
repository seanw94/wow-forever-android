package app.gamenative.ui.screen.wow

import android.content.Context
import android.os.Build
import com.winlator.inputcontrols.ExternalController

/**
 * WoW's controller UI draws its face buttons Xbox-style (Y top, X left, B right, A bottom). Handhelds labelled
 * Nintendo-style (X top, Y left, A right, B bottom), such as the Retroid Pocket G2, then fire the button drawn in a
 * different place. Swapping A/B and X/Y makes each physical position match the button drawn there.
 */
object FaceButtonLayout {
    private const val PREFS = "wow_controller"
    private const val KEY_SWAP = "swap_face_buttons"

    /** Devices known to use Nintendo-style face button labels. */
    private fun hasNintendoStyleLabels(): Boolean = Build.MODEL.contains("Retroid Pocket G2", ignoreCase = true)

    fun swapped(context: Context): Boolean = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        .getBoolean(KEY_SWAP, hasNintendoStyleLabels())

    fun setSwapped(context: Context, swapped: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(KEY_SWAP, swapped).apply()
        apply(context)
    }

    fun apply(context: Context) {
        ExternalController.swapFaceButtons = swapped(context)
    }
}
