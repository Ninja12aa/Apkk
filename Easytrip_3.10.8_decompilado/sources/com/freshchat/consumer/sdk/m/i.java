package com.freshchat.consumer.sdk.m;

import android.content.DialogInterface;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class i implements DialogInterface.OnClickListener {
    final /* synthetic */ f pb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(f fVar) {
        this.pb = fVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
