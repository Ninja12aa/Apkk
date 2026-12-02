package com.freshchat.consumer.sdk.m;

import android.view.View;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes3.dex */
class w implements View.OnClickListener {
    final /* synthetic */ t pp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(t tVar) {
        this.pp = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentManager fragmentManager = this.pp.getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
        }
    }
}
