package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.d f7211a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f7212b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(h hVar, com.google.android.gms.tasks.d dVar) {
        this.f7212b = hVar;
        this.f7211a = dVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void a(com.google.android.gms.tasks.c cVar) {
        Map map;
        map = this.f7212b.f7216b;
        map.remove(this.f7211a);
    }
}
