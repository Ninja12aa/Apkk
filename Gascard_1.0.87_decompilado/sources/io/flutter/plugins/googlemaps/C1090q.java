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
import p4.C1546a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1090q {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8242a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8243b;

    /* renamed from: c, reason: collision with root package name */
    public final V0.a f8244c;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f8245d;

    /* renamed from: e, reason: collision with root package name */
    public final AssetManager f8246e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8247f;

    /* renamed from: g, reason: collision with root package name */
    public final C1546a f8248g;

    public C1090q(V0.a aVar, AssetManager assetManager, float f2) {
        C1546a c1546a = new C1546a(10);
        this.f8242a = new HashMap();
        this.f8243b = new HashMap();
        this.f8244c = aVar;
        this.f8246e = assetManager;
        this.f8247f = f2;
        this.f8248g = c1546a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [M2.x] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void a(List list) {
        ?? r7;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1074f0 c1074f0 = (C1074f0) it.next();
            boolean z3 = true;
            io.flutter.plugin.editing.a aVar = new io.flutter.plugin.editing.a(1);
            String f2 = N6.f(c1074f0, aVar, this.f8246e, this.f8247f, this.f8248g);
            W2.k kVar = (W2.k) aVar.f7823L;
            io.sentry.internal.debugmeta.b bVar = this.f8245d;
            bVar.getClass();
            try {
                V2.g gVar = (V2.g) bVar.f9933L;
                Parcel o6 = gVar.o();
                M2.o.c(o6, kVar);
                Parcel n6 = gVar.n(o6, 12);
                IBinder readStrongBinder = n6.readStrongBinder();
                int i6 = M2.w.f2113f;
                W2.j jVar = null;
                if (readStrongBinder == null) {
                    r7 = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                    if (queryLocalInterface instanceof M2.x) {
                        r7 = (M2.x) queryLocalInterface;
                    } else {
                        r7 = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 4);
                    }
                }
                n6.recycle();
                if (r7 != 0) {
                    jVar = new W2.j(r7);
                }
                if (jVar != null) {
                    if (c1074f0.f8121d == null) {
                        z3 = false;
                    }
                    this.f8242a.put(f2, new C1088o(jVar, z3));
                    this.f8243b.put(jVar.b(), f2);
                }
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
    }
}
