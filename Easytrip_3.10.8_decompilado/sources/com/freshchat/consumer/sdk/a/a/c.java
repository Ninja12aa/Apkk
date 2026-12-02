package com.freshchat.consumer.sdk.a.a;

import android.view.View;
import com.freshchat.consumer.sdk.f.e;

/* loaded from: classes3.dex */
class c implements View.OnClickListener {
    final /* synthetic */ e qW;
    final /* synthetic */ b qX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, e eVar) {
        this.qX = bVar;
        this.qW = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e eVar = this.qW;
        if (eVar != null) {
            eVar.iC();
        }
    }
}
