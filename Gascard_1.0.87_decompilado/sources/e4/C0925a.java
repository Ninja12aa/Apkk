package e4;

import U2.c;
import U2.d;
import V2.g;
import W2.n;
import W2.o;
import android.os.Parcel;
import android.os.RemoteException;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0925a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f7354a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0926b f7355b;

    /* renamed from: c, reason: collision with root package name */
    public U2.b f7356c;

    /* renamed from: d, reason: collision with root package name */
    public c f7357d;

    /* renamed from: e, reason: collision with root package name */
    public d f7358e;

    /* renamed from: f, reason: collision with root package name */
    public C1081j f7359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0926b f7360g;

    public C0925a(C0926b c0926b) {
        this.f7360g = c0926b;
        this.f7355b = c0926b;
    }

    public final n a(o oVar) {
        n nVar;
        io.sentry.internal.debugmeta.b bVar = this.f7360g.f7362L;
        bVar.getClass();
        try {
            g gVar = (g) bVar.f9933L;
            Parcel o6 = gVar.o();
            M2.o.c(o6, oVar);
            Parcel n6 = gVar.n(o6, 11);
            M2.c r6 = M2.b.r(n6.readStrongBinder());
            n6.recycle();
            if (r6 != null) {
                if (oVar.f4882j0 == 1) {
                    nVar = new n(r6);
                } else {
                    nVar = new n(r6);
                }
            } else {
                nVar = null;
            }
            this.f7354a.add(nVar);
            this.f7355b.f7361H.put(nVar, this);
            return nVar;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void b() {
        LinkedHashSet linkedHashSet = this.f7354a;
        for (Object obj : linkedHashSet) {
            C0926b c0926b = this.f7355b;
            c0926b.getClass();
            C0926b.c(obj);
            c0926b.f7361H.remove(obj);
        }
        linkedHashSet.clear();
    }
}
