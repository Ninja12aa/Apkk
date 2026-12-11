package com.google.maps.android.utils.attribution;

import F4.p;
import G4.s;
import O2.b;
import V2.r;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c1.InterfaceC0739b;
import c3.v;
import d3.e;
import d3.f;
import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AttributionIdInitializer implements InterfaceC0739b {
    @Override // c1.InterfaceC0739b
    public final Object a(Context context) {
        l.f(context, "context");
        try {
            v vVar = new v(context);
            if (e.f8449b != null) {
                f fVar = e.f8449b;
                b bVar = new b(context);
                Parcel K5 = fVar.K();
                r.d(K5, bVar);
                K5.writeString("gmp_git_androidmapsutils_v4.1.0");
                fVar.M(K5, 12);
            } else {
                e.f8450c.add(vVar);
            }
        } catch (RemoteException e6) {
            Log.e("r", "Failed to add internal usage attribution id.", e6);
        }
        return p.f1660a;
    }

    @Override // c1.InterfaceC0739b
    public final List dependencies() {
        return s.f1729S;
    }
}
