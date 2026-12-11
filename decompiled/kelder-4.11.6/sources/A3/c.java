package A3;

import V2.d;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import c3.g;
import c3.h;
import c3.k;
import c3.l;
import c3.o;
import e3.x;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c implements g, k, l, h {

    /* renamed from: S, reason: collision with root package name */
    public final o f39S;

    /* renamed from: T, reason: collision with root package name */
    public final HashMap f40T;

    public c(o oVar) {
        new HashMap();
        this.f40T = new HashMap();
        this.f39S = oVar;
        new Handler(Looper.getMainLooper()).post(new a(0, this));
    }

    public static void c(Object obj) {
        e3.o oVar = (e3.o) obj;
        oVar.getClass();
        try {
            d dVar = (d) oVar.f8677a;
            dVar.M(dVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // c3.h
    public final void a(e3.o oVar) {
        h hVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (hVar = bVar.f35d) == null) {
            return;
        }
        hVar.a(oVar);
    }

    public final void b(Object obj) {
        b bVar = (b) this.f40T.get(obj);
        if (bVar == null || !bVar.f32a.remove(obj)) {
            return;
        }
        bVar.f33b.f40T.remove(obj);
        c(obj);
    }

    @Override // c3.g
    public final void onInfoWindowClick(e3.o oVar) {
        g gVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (gVar = bVar.f34c) == null) {
            return;
        }
        gVar.onInfoWindowClick(oVar);
    }

    @Override // c3.k
    public final boolean onMarkerClick(e3.o oVar) {
        k kVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (kVar = bVar.f36e) == null) {
            return false;
        }
        return kVar.onMarkerClick(oVar);
    }

    @Override // c3.l
    public final void onMarkerDrag(e3.o oVar) {
        l lVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (lVar = bVar.f37f) == null) {
            return;
        }
        lVar.onMarkerDrag(oVar);
    }

    @Override // c3.l
    public final void onMarkerDragEnd(e3.o oVar) {
        l lVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (lVar = bVar.f37f) == null) {
            return;
        }
        lVar.onMarkerDragEnd(oVar);
    }

    @Override // c3.l
    public final void onMarkerDragStart(e3.o oVar) {
        l lVar;
        b bVar = (b) this.f40T.get(oVar);
        if (bVar == null || (lVar = bVar.f37f) == null) {
            return;
        }
        lVar.onMarkerDragStart(oVar);
    }
}
