package d4;

import W2.n;
import W2.o;
import android.os.Parcel;
import android.os.RemoteException;
import b4.C0737c;
import b4.InterfaceC0735a;
import com.google.android.gms.maps.model.LatLng;
import io.flutter.plugins.googlemaps.C1093u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0735a f7142a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f7143b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f7144c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f7145d;

    public c(i iVar, InterfaceC0735a interfaceC0735a, Set set, LatLng latLng) {
        this.f7145d = iVar;
        this.f7142a = interfaceC0735a;
        this.f7143b = set;
        this.f7144c = latLng;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(c cVar, e eVar) {
        boolean z3;
        f fVar;
        LatLng latLng;
        f fVar2;
        Iterator it;
        ReentrantLock reentrantLock;
        boolean z4;
        i iVar = eVar.f7156i;
        LinkedList linkedList = eVar.f7154g;
        ReentrantLock reentrantLock2 = eVar.f7148a;
        Set set = cVar.f7143b;
        LatLng latLng2 = cVar.f7144c;
        i iVar2 = cVar.f7145d;
        InterfaceC0735a interfaceC0735a = cVar.f7142a;
        if (interfaceC0735a.c() >= iVar2.f7179k) {
            z3 = true;
        } else {
            z3 = false;
        }
        d dVar = iVar2.f7181m;
        C0737c c0737c = iVar2.f7172c;
        d dVar2 = iVar2.j;
        if (!z3) {
            Iterator it2 = interfaceC0735a.b().iterator();
            while (it2.hasNext()) {
                C1093u c1093u = (C1093u) it2.next();
                n nVar = (n) dVar2.f7146a.get(c1093u);
                if (nVar == null) {
                    o oVar = new o();
                    if (latLng2 != null) {
                        oVar.f4867H = latLng2;
                    } else {
                        oVar.b(c1093u.f8269a.f4867H);
                        c1093u.l();
                        oVar.f4880g0 = c1093u.l().floatValue();
                    }
                    iVar2.d(c1093u, oVar);
                    nVar = c0737c.f6252L.a(oVar);
                    fVar2 = new f(nVar);
                    dVar2.f7146a.put(c1093u, nVar);
                    dVar2.f7147b.put(nVar, c1093u);
                    if (latLng2 != null) {
                        LatLng latLng3 = c1093u.f8269a.f4867H;
                        reentrantLock2.lock();
                        linkedList.add(new b(iVar, fVar2, latLng2, latLng3));
                        reentrantLock2.unlock();
                    }
                    it = it2;
                    reentrantLock = reentrantLock2;
                } else {
                    fVar2 = new f(nVar);
                    o oVar2 = c1093u.f8269a;
                    String str = oVar2.f4868L;
                    if (str != null && oVar2.f4869M != null) {
                        if (!str.equals(nVar.c())) {
                            nVar.h(oVar2.f4868L);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        String str2 = oVar2.f4869M;
                        try {
                            M2.a aVar = (M2.a) nVar.f4866a;
                            it = it2;
                            reentrantLock = reentrantLock2;
                            Parcel n6 = aVar.n(aVar.o(), 8);
                            String readString = n6.readString();
                            n6.recycle();
                            if (!str2.equals(readString)) {
                                nVar.g(oVar2.f4869M);
                                z4 = true;
                            }
                            if (!nVar.b().equals(oVar2.f4867H)) {
                            }
                            if (!z4) {
                            }
                        } catch (RemoteException e5) {
                            throw new RuntimeException(e5);
                        }
                    } else {
                        it = it2;
                        reentrantLock = reentrantLock2;
                        String str3 = oVar2.f4869M;
                        if (str3 != null && !str3.equals(nVar.c())) {
                            nVar.h(oVar2.f4869M);
                        } else {
                            String str4 = oVar2.f4868L;
                            if (str4 != null && !str4.equals(nVar.c())) {
                                nVar.h(oVar2.f4868L);
                            } else {
                                z4 = false;
                                if (!nVar.b().equals(oVar2.f4867H)) {
                                    nVar.f(oVar2.f4867H);
                                    c1093u.l();
                                    nVar.i(c1093u.l().floatValue());
                                    z4 = true;
                                }
                                if (!z4 && nVar.d()) {
                                    nVar.j();
                                }
                            }
                        }
                        z4 = true;
                        if (!nVar.b().equals(oVar2.f4867H)) {
                        }
                        if (!z4) {
                            nVar.j();
                        }
                    }
                }
                iVar2.e(c1093u, nVar);
                set.add(fVar2);
                it2 = it;
                reentrantLock2 = reentrantLock;
            }
            return;
        }
        n nVar2 = (n) dVar.f7146a.get(interfaceC0735a);
        if (nVar2 == null) {
            o oVar3 = new o();
            if (latLng2 == null) {
                latLng = interfaceC0735a.getPosition();
            } else {
                latLng = latLng2;
            }
            oVar3.b(latLng);
            oVar3.f4870Q = iVar2.b(interfaceC0735a);
            ArrayList arrayList = new ArrayList(interfaceC0735a.b());
            if (!arrayList.isEmpty()) {
                oVar3.f4880g0 = ((C1093u) arrayList.get(0)).l().floatValue();
            }
            n a6 = c0737c.f6253M.a(oVar3);
            dVar.f7146a.put(interfaceC0735a, a6);
            dVar.f7147b.put(a6, interfaceC0735a);
            fVar = new f(a6);
            if (latLng2 != null) {
                LatLng position = interfaceC0735a.getPosition();
                reentrantLock2.lock();
                linkedList.add(new b(iVar, fVar, latLng2, position));
                reentrantLock2.unlock();
            }
        } else {
            f fVar3 = new f(nVar2);
            nVar2.e(iVar2.b(interfaceC0735a));
            fVar = fVar3;
        }
        set.add(fVar);
    }
}
