package com.google.maps.android.utils.attribution;

import G5.i;
import M2.o;
import O0.b;
import U2.k;
import V2.e;
import V2.f;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.List;
import s5.C1686n;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class AttributionIdInitializer implements b {
    @Override // O0.b
    public final List a() {
        return p.f13078H;
    }

    @Override // O0.b
    public final Object b(Context context) {
        i.f("context", context);
        try {
            k kVar = new k(context);
            if (e.f4562b != null) {
                f fVar = e.f4562b;
                F2.b bVar = new F2.b(context);
                Parcel o6 = fVar.o();
                o.d(o6, bVar);
                o6.writeString("gmp_git_androidmapsutils_v4.0.0");
                fVar.r(o6, 12);
            } else {
                e.f4563c.add(kVar);
            }
        } catch (RemoteException e5) {
            Log.e("J5", "Failed to add internal usage attribution id.", e5);
        }
        return C1686n.f12852a;
    }
}
