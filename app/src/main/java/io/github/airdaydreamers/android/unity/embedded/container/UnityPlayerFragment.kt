package io.github.airdaydreamers.android.unity.embedded.container

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import com.unity3d.player.IUnityPermissionRequestSupport
import com.unity3d.player.IUnityPlayerLifecycleEvents
import com.unity3d.player.IUnityPlayerSupport
import com.unity3d.player.PermissionRequest
import com.unity3d.player.UnityPlayer
import com.unity3d.player.UnityPlayerForActivityOrService
import io.github.airdaydreamers.android.unity.embedded.databinding.UnityContainerFragmentBinding

class UnityPlayerFragment : Fragment(), IUnityPlayerLifecycleEvents, IUnityPermissionRequestSupport,
    IUnityPlayerSupport {
    private lateinit var unityPlayer: UnityPlayerForActivityOrService

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val binding = UnityContainerFragmentBinding.inflate(inflater, container, false)

        unityPlayer = UnityPlayerForActivityOrService(requireContext(), this)

        @Suppress("INACCESSIBLE_TYPE")
        binding.unityContainer.addView(
            unityPlayer.frameLayout,
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )

        unityPlayer.frameLayout.requestFocus()
        unityPlayer.windowFocusChanged(true)

        return binding.root
    }

    // If the activity is in multi window mode or resizing the activity is allowed we will use
    // onStart/onStop (the visibility callbacks) to determine when to pause/resume.
    // Otherwise it will be done in onPause/onResume as Unity has done historically to preserve
    // existing behavior.
    override fun onStop() {
        super.onStop()
        unityPlayer.onStop()
    }

    override fun onStart() {
        super.onStart()
        unityPlayer.onStart()
    }

    // Pause Unity
    override fun onPause() {
        super.onPause()
        unityPlayer.onPause()
    }

    // Resume Unity
    override fun onResume() {
        super.onResume()
        unityPlayer.onResume()
    }

    override fun onDestroyView() {
        unityPlayer.destroy()
        super.onDestroyView()
    }

    //region unity
    override fun requestPermissions(p0: PermissionRequest?) {
        //Not necessary
    }

    override fun onUnityPlayerUnloaded() {
        //Not necessary
    }

    override fun onUnityPlayerQuitted() {
        //Not necessary
    }

    override fun getUnityPlayerConnection(): UnityPlayer {
        return unityPlayer
    }
    //endregion
}