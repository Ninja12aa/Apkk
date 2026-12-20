package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1725k6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f18113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5 f18114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1843r6 f18115g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1725k6(C1843r6 c1843r6, Bundle bundle, B5 b10) {
        super(c1843r6.f18302a, true);
        this.f18113e = bundle;
        this.f18114f = b10;
        Objects.requireNonNull(c1843r6);
        this.f18115g = c1843r6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        Bundle bundle;
        Bundle bundle2 = this.f18113e;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC1758m5 interfaceC1758m5 = this.f18115g.f18302a.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.onActivityCreatedByScionActivityInfo(this.f18114f, bundle, this.f18063b);
    }
}
