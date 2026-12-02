package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class da implements Runnable {
    final /* synthetic */ Context iI;
    final /* synthetic */ bg.b ny;

    /* JADX INFO: Access modifiers changed from: package-private */
    public da(Context context, bg.b bVar) {
        this.iI = context;
        this.ny = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.iI == null) {
            ai.e("FRESHCHAT_WARNING", "context cannot be null while broadcasting event.");
            return;
        }
        try {
            com.freshchat.consumer.sdk.b.a.a(this.iI, bg.a(this.ny.gy()));
        } catch (Exception e) {
            q.a(e);
        }
    }
}
