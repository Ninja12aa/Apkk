package io.flutter.plugins.googlemaps;

import O2.N6;
import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8035a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8036b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final V0.a f8037c;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f8038d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8039e;

    /* renamed from: f, reason: collision with root package name */
    public final AssetManager f8040f;

    public H0(V0.a aVar, AssetManager assetManager, float f2) {
        this.f8040f = assetManager;
        this.f8037c = aVar;
        this.f8039e = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [M2.i] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void a(List list) {
        ?? aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            float f2 = this.f8039e;
            C1063a c1063a = new C1063a(f2, 2);
            String k6 = N6.k(v0Var, c1063a, this.f8040f, f2);
            W2.t tVar = (W2.t) c1063a.f8089d;
            boolean z3 = c1063a.f8088c;
            io.sentry.internal.debugmeta.b bVar = this.f8038d;
            bVar.getClass();
            try {
                v2.v.h("PolylineOptions must not be null", tVar);
                V2.g gVar = (V2.g) bVar.f9933L;
                Parcel o6 = gVar.o();
                M2.o.c(o6, tVar);
                Parcel n6 = gVar.n(o6, 9);
                IBinder readStrongBinder = n6.readStrongBinder();
                int i6 = M2.h.f2108f;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                    if (queryLocalInterface instanceof M2.i) {
                        aVar = (M2.i) queryLocalInterface;
                    } else {
                        aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 4);
                    }
                }
                n6.recycle();
                W2.s sVar = new W2.s(aVar);
                this.f8035a.put(k6, new F0(sVar, z3, f2));
                this.f8036b.put(sVar.a(), k6);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
    }
}
