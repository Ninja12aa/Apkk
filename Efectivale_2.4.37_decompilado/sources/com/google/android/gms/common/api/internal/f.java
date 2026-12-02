package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements PendingResult.StatusListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f7208a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f7209b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(h hVar, BasePendingResult basePendingResult) {
        this.f7209b = hVar;
        this.f7208a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void a(Status status) {
        Map map;
        map = this.f7209b.f7215a;
        map.remove(this.f7208a);
    }
}
