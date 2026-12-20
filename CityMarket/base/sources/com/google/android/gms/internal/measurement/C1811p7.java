package com.google.android.gms.internal.measurement;

import S5.AbstractC1174s;
import S5.C1178s3;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1811p7 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1844r7 f18229e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1811p7(C1844r7 c1844r7, S5.X3 x10) {
        super(x10);
        Objects.requireNonNull(c1844r7);
        this.f18229e = c1844r7;
    }

    @Override // S5.AbstractC1174s
    public final void a() {
        C1844r7 c1844r7 = this.f18229e;
        c1844r7.c().f7003n.a("[sgtm] Starting client upload from DelayedRunnable");
        S5.R4 r10 = c1844r7.f7124a.f7587m;
        C1178s3.l(r10);
        r10.n(new Runnable() { // from class: com.google.android.gms.internal.measurement.o7
            @Override // java.lang.Runnable
            public final void run() {
                this.f18207a.f18229e.c().f7003n.a("[sgtm] Finished client uploading job from DelayedRunnable.");
            }
        });
    }
}
