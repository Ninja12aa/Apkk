package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BinderC1707j5 f17429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17430h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G5(C1860s6 c1860s6, String str, String str2, BinderC1707j5 binderC1707j5) {
        super(c1860s6, true);
        this.f17427e = str;
        this.f17428f = str2;
        this.f17429g = binderC1707j5;
        Objects.requireNonNull(c1860s6);
        this.f17430h = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17430h.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.getConditionalUserProperties(this.f17427e, this.f17428f, this.f17429g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void b() {
        this.f17429g.s(null);
    }
}
