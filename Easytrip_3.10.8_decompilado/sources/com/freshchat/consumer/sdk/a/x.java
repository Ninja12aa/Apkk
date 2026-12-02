package com.freshchat.consumer.sdk.a;

import android.view.View;
import com.freshchat.consumer.sdk.a.w;
import com.freshchat.consumer.sdk.beans.fragment.StaticTemplateFragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class x implements View.OnClickListener {
    final /* synthetic */ StaticTemplateFragment jC;
    final /* synthetic */ w jD;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(w wVar, StaticTemplateFragment staticTemplateFragment) {
        this.jD = wVar;
        this.jC = staticTemplateFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        w.b bVar;
        String str;
        bVar = this.jD.jA;
        StaticTemplateFragment staticTemplateFragment = this.jC;
        str = this.jD.jB;
        bVar.a(view, staticTemplateFragment, str);
    }
}
