package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f17817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BinderC1707j5 f17818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17819i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X5(C1860s6 c1860s6, String str, String str2, boolean z10, BinderC1707j5 binderC1707j5) {
        super(c1860s6, true);
        this.f17815e = str;
        this.f17816f = str2;
        this.f17817g = z10;
        this.f17818h = binderC1707j5;
        Objects.requireNonNull(c1860s6);
        this.f17819i = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17819i.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.getUserProperties(this.f17815e, this.f17816f, this.f17817g, this.f17818h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void b() {
        this.f17818h.s(null);
    }
}
