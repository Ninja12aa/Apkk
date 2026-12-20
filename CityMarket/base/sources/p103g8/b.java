package p103g8;

import O5.C0977c;
import O5.j;
import O5.r;
import O5.s;
import O5.t;
import O5.u;
import P5.InterfaceC1007b;
import Q5.C1029q;
import Q5.C1037z;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MarkerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends p103g8.a<C1029q, a> implements C0977c.h, C0977c.l, C0977c.m, C0977c.b, C0977c.i {

    /* JADX INFO: compiled from: MarkerManager.java */
    public class a extends g8.a.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0977c.h f27537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C0977c.i f27538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C0977c.l f27539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public C0977c.m f27540f;

        public a() {
            super();
        }
    }

    public b(C0977c c0977c) {
        super(c0977c);
    }

    @Override // O5.C0977c.i
    public final void a(@NonNull C1029q c1029q) {
        C0977c.i iVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (iVar = aVar.f27538d) == null) {
            return;
        }
        iVar.a(c1029q);
    }

    @Override // p103g8.a
    public final void c(C1029q c1029q) {
        C1029q c1029q2 = c1029q;
        c1029q2.getClass();
        try {
            c1029q2.f6261a.g();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // p103g8.a
    public final void d() {
        C0977c c0977c = this.f27532a;
        if (c0977c != null) {
            InterfaceC1007b interfaceC1007b = c0977c.f5484a;
            try {
                interfaceC1007b.A0(new s(c0977c, this));
                try {
                    interfaceC1007b.l3(new t(c0977c, this));
                    try {
                        interfaceC1007b.G1(new j(c0977c, this));
                        try {
                            interfaceC1007b.e1(new r(c0977c, this));
                            try {
                                interfaceC1007b.g0(new u(c0977c, this));
                            } catch (RemoteException e10) {
                                throw new C1037z(e10);
                            }
                        } catch (RemoteException e11) {
                            throw new C1037z(e11);
                        }
                    } catch (RemoteException e12) {
                        throw new C1037z(e12);
                    }
                } catch (RemoteException e13) {
                    throw new C1037z(e13);
                }
            } catch (RemoteException e14) {
                throw new C1037z(e14);
            }
        }
    }

    @Override // O5.C0977c.h
    public final void onInfoWindowClick(@NonNull C1029q c1029q) {
        C0977c.h hVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (hVar = aVar.f27537c) == null) {
            return;
        }
        hVar.onInfoWindowClick(c1029q);
    }

    @Override // O5.C0977c.l
    public final boolean onMarkerClick(@NonNull C1029q c1029q) {
        C0977c.l lVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (lVar = aVar.f27539e) == null) {
            return false;
        }
        return lVar.onMarkerClick(c1029q);
    }

    @Override // O5.C0977c.m
    public final void onMarkerDrag(@NonNull C1029q c1029q) {
        C0977c.m mVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (mVar = aVar.f27540f) == null) {
            return;
        }
        mVar.onMarkerDrag(c1029q);
    }

    @Override // O5.C0977c.m
    public final void onMarkerDragEnd(@NonNull C1029q c1029q) {
        C0977c.m mVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (mVar = aVar.f27540f) == null) {
            return;
        }
        mVar.onMarkerDragEnd(c1029q);
    }

    @Override // O5.C0977c.m
    public final void onMarkerDragStart(@NonNull C1029q c1029q) {
        C0977c.m mVar;
        a aVar = (a) this.f27533b.get(c1029q);
        if (aVar == null || (mVar = aVar.f27540f) == null) {
            return;
        }
        mVar.onMarkerDragStart(c1029q);
    }
}
