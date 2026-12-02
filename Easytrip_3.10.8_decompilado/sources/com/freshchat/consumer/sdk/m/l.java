package com.freshchat.consumer.sdk.m;

import androidx.appcompat.widget.AppCompatButton;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.cp;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class l extends cp {
    final /* synthetic */ j pf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(j jVar) {
        this.pf = jVar;
    }

    @Override // com.freshchat.consumer.sdk.j.cp, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        AppCompatButton appCompatButton;
        com.freshchat.consumer.sdk.k.k kVar;
        if (as.a(charSequence)) {
            kVar = this.pf.pc;
            z = kVar.aK(charSequence.toString());
        } else {
            z = false;
        }
        appCompatButton = this.pf.dT;
        appCompatButton.setEnabled(z);
    }
}
