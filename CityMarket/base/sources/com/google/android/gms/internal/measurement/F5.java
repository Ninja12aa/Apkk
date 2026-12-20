package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f17405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17406h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F5(C1860s6 c1860s6, String str, String str2, Bundle bundle) {
        super(c1860s6, true);
        this.f17403e = str;
        this.f17404f = str2;
        this.f17405g = bundle;
        Objects.requireNonNull(c1860s6);
        this.f17406h = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17406h.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.clearConditionalUserProperty(this.f17403e, this.f17404f, this.f17405g);
    }
}
