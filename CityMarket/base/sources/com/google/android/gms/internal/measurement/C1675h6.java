package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1675h6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f18045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f18046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f18047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f18048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bundle f18049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f18050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f18051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f18052l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1675h6(C1860s6 c1860s6, Long l9, Long l10, String str, String str2, Bundle bundle, boolean z10, boolean z11) {
        super(c1860s6, true);
        this.f18045e = l9;
        this.f18046f = l10;
        this.f18047g = str;
        this.f18048h = str2;
        this.f18049i = bundle;
        this.f18050j = z10;
        this.f18051k = z11;
        Objects.requireNonNull(c1860s6);
        this.f18052l = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        Long l9 = this.f18045e;
        long jLongValue = l9 == null ? this.f18062a : l9.longValue();
        C1860s6 c1860s6 = this.f18052l;
        if (c1860s6.f18343h < 157) {
            InterfaceC1758m5 interfaceC1758m5 = c1860s6.f18342g;
            C3247p.h(interfaceC1758m5);
            interfaceC1758m5.logEvent(this.f18047g, this.f18048h, this.f18049i, this.f18050j, this.f18051k, jLongValue);
        } else {
            long j10 = this.f18046f == null ? this.f18063b : 0L;
            InterfaceC1758m5 interfaceC1758m6 = c1860s6.f18342g;
            C3247p.h(interfaceC1758m6);
            interfaceC1758m6.logEventWithElapsedTime(this.f18047g, this.f18048h, this.f18049i, this.f18050j, this.f18051k, jLongValue, j10);
        }
    }
}
