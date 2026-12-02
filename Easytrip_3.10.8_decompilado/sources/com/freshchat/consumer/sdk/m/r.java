package com.freshchat.consumer.sdk.m;

import android.view.View;
import com.freshchat.consumer.sdk.a.l;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class r implements com.freshchat.consumer.sdk.service.c<List<l.b>> {
    final /* synthetic */ n pl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(n nVar) {
        this.pl = nVar;
    }

    @Override // com.freshchat.consumer.sdk.service.c
    public void b(com.freshchat.consumer.sdk.service.b<List<l.b>> bVar) {
        View view;
        this.pl.a((com.freshchat.consumer.sdk.service.b<List<l.b>>) bVar);
        view = this.pl.ra;
        view.post(new s(this));
    }
}
