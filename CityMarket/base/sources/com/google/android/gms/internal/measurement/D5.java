package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f17348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f17349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17350i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D5(C1860s6 c1860s6, String str, String str2, Object obj, boolean z10) {
        super(c1860s6, true);
        this.f17346e = str;
        this.f17347f = str2;
        this.f17348g = obj;
        this.f17349h = z10;
        Objects.requireNonNull(c1860s6);
        this.f17350i = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17350i.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.setUserProperty(this.f17346e, this.f17347f, A5.c.U3(this.f17348g), this.f17349h, this.f18062a);
    }
}
