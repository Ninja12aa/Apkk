package com.google.android.gms.internal.measurement;

import W5.C1246k;
import android.content.Context;
import android.os.Parcel;
import android.util.Pair;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W9 extends p243p5.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f17797k = 0;

    static {
        Pair.create(Y9.a(), W5.m.e(null));
    }

    public W9(Context context) {
        super(context, (p243p5.a<p5.a.d.c>) I9.f17487a, p5.a.d.f34407a, p5.g.a.f34431c);
    }

    public final W5.K i(final String str) {
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.measurement.O9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                int i10 = W9.f17797k;
                V9 v10 = new V9(c1246k, null);
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                Parcel parcelM3 = c1594ca.M3();
                Q4.c(parcelM3, v10);
                parcelM3.writeString(str);
                c1594ca.T3(5, parcelM3);
            }
        };
        return h(0, aVarA.a());
    }
}
