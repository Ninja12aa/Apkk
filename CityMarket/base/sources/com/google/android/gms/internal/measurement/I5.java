package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5 f17481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f17483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17484h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I5(C1860s6 c1860s6, B5 b10, String str, String str2) {
        super(c1860s6, true);
        this.f17481e = b10;
        this.f17482f = str;
        this.f17483g = str2;
        Objects.requireNonNull(c1860s6);
        this.f17484h = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17484h.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.setCurrentScreenByScionActivityInfo(this.f17481e, this.f17482f, this.f17483g, this.f18062a);
    }
}
