package com.google.android.material.snackbar;

import android.view.View;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes.dex */
public class Snackbar_SnackbarActionClickImplementor implements IGCUserPeer, View.OnClickListener {
    private ArrayList refList;

    private native void n_onClick(View view);

    public Snackbar_SnackbarActionClickImplementor() {
        if (getClass() == Snackbar_SnackbarActionClickImplementor.class) {
            TypeManager.Activate("Google.Android.Material.Snackbar.Snackbar+SnackbarActionClickImplementor, Xamarin.Google.Android.Material", "", this, new Object[0]);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback.onClick_enter(view);
        try {
            n_onClick(view);
        } finally {
            Callback.onClick_exit();
        }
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
