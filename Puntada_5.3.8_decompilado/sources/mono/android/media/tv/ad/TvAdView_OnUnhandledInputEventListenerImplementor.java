package mono.android.media.tv.ad;

import android.media.tv.ad.TvAdView;
import android.view.InputEvent;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class TvAdView_OnUnhandledInputEventListenerImplementor implements IGCUserPeer, TvAdView.OnUnhandledInputEventListener {
    public static final String __md_methods = "n_onUnhandledInputEvent:(Landroid/view/InputEvent;)Z:GetOnUnhandledInputEvent_Landroid_view_InputEvent_Handler:Android.Media.TV.Ads.TvAdView/IOnUnhandledInputEventListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native boolean n_onUnhandledInputEvent(InputEvent inputEvent);

    static {
        Runtime.register("Android.Media.TV.Ads.TvAdView+IOnUnhandledInputEventListenerImplementor, Mono.Android", TvAdView_OnUnhandledInputEventListenerImplementor.class, __md_methods);
    }

    public TvAdView_OnUnhandledInputEventListenerImplementor() {
        if (getClass() == TvAdView_OnUnhandledInputEventListenerImplementor.class) {
            TypeManager.Activate("Android.Media.TV.Ads.TvAdView+IOnUnhandledInputEventListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public boolean onUnhandledInputEvent(InputEvent inputEvent) {
        return n_onUnhandledInputEvent(inputEvent);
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
