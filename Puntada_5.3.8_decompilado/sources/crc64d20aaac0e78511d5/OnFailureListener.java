package crc64d20aaac0e78511d5;

import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnFailureListener implements IGCUserPeer, com.google.android.gms.tasks.OnFailureListener {
    public static final String __md_methods = "n_onFailure:(Ljava/lang/Exception;)V:GetOnFailure_Ljava_lang_Exception_Handler:Android.Gms.Tasks.IOnFailureListenerInvoker, Xamarin.GooglePlayServices.Tasks\n";
    private ArrayList refList;

    private native void n_onFailure(Exception exc);

    static {
        Runtime.register("Plugin.Firebase.Core.Platforms.Android.OnFailureListener, Plugin.Firebase.Core", OnFailureListener.class, __md_methods);
    }

    public OnFailureListener() {
        if (getClass() == OnFailureListener.class) {
            TypeManager.Activate("Plugin.Firebase.Core.Platforms.Android.OnFailureListener, Plugin.Firebase.Core", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        n_onFailure(exc);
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
