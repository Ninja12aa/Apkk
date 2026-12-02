package com.freshchat.consumer.sdk.m;

import androidx.core.widget.NestedScrollView;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class x implements Runnable {
    final /* synthetic */ t pp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(t tVar) {
        this.pp = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        NestedScrollView nestedScrollView;
        nestedScrollView = this.pp.jH;
        nestedScrollView.fullScroll(Opcodes.IXOR);
    }
}
