package crc64f9cf19485bf7e9d8;

import androidx.biometric.BiometricPrompt;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AuthCallback extends BiometricPrompt.AuthenticationCallback implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onAuthenticationError(int i, CharSequence charSequence);

    private native void n_onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult);

    public AuthCallback() {
        if (getClass() == AuthCallback.class) {
            TypeManager.Activate("Plugin.Maui.Biometric.AuthCallback, Plugin.Maui.Biometric", "", this, new Object[0]);
        }
    }

    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        n_onAuthenticationSucceeded(authenticationResult);
    }

    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        n_onAuthenticationError(i, charSequence);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
