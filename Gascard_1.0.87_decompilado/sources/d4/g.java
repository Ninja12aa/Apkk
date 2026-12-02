package d4;

import W2.n;
import androidx.lifecycle.G;
import b4.InterfaceC0735a;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import h4.C1037a;
import h4.C1038b;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final Set f7159H;

    /* renamed from: L, reason: collision with root package name */
    public G f7160L;

    /* renamed from: M, reason: collision with root package name */
    public A2.f f7161M;

    /* renamed from: Q, reason: collision with root package name */
    public C1038b f7162Q;

    /* renamed from: X, reason: collision with root package name */
    public float f7163X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ i f7164Y;

    public g(i iVar, Set set) {
        this.f7164Y = iVar;
        this.f7159H = set;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [W2.l, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        Set set2;
        boolean z3;
        LatLngBounds a6;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z4;
        boolean z6;
        i iVar = this.f7164Y;
        int i6 = iVar.f7179k;
        boolean z7 = iVar.f7173d;
        Set set3 = iVar.f7180l;
        if (set3 != null) {
            set = Collections.unmodifiableSet(set3);
        } else {
            set = Collections.EMPTY_SET;
        }
        Set<InterfaceC0735a> set4 = this.f7159H;
        if (set4 != null) {
            set2 = Collections.unmodifiableSet(set4);
        } else {
            set2 = Collections.EMPTY_SET;
        }
        if (set2.equals(set)) {
            this.f7160L.run();
            return;
        }
        e eVar = new e(iVar);
        float f2 = this.f7163X;
        float f6 = iVar.f7182n;
        if (f2 > f6) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f7 = f2 - f6;
        Set<f> set5 = iVar.f7177h;
        try {
            a6 = this.f7161M.h().f4824X;
        } catch (Exception e5) {
            e5.printStackTrace();
            ?? obj = new Object();
            obj.f4861a = Double.POSITIVE_INFINITY;
            obj.f4862b = Double.NEGATIVE_INFINITY;
            obj.f4863c = Double.NaN;
            obj.f4864d = Double.NaN;
            obj.b(new LatLng(0.0d, 0.0d));
            a6 = obj.a();
        }
        if (iVar.f7180l != null && z7) {
            arrayList = new ArrayList();
            for (InterfaceC0735a interfaceC0735a : iVar.f7180l) {
                if (interfaceC0735a.c() >= i6 && a6.b(interfaceC0735a.getPosition())) {
                    arrayList.add(this.f7162Q.b(interfaceC0735a.getPosition()));
                }
            }
        } else {
            arrayList = null;
        }
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        for (InterfaceC0735a interfaceC0735a2 : set4) {
            boolean b6 = a6.b(interfaceC0735a2.getPosition());
            if (z3 && b6 && z7) {
                z4 = z7;
                C1037a a7 = i.a(iVar, arrayList, this.f7162Q.b(interfaceC0735a2.getPosition()));
                if (a7 != null) {
                    eVar.a(true, new c(iVar, interfaceC0735a2, newSetFromMap, this.f7162Q.a(a7)));
                    z6 = z3;
                } else {
                    z6 = z3;
                    eVar.a(true, new c(iVar, interfaceC0735a2, newSetFromMap, null));
                }
            } else {
                z4 = z7;
                z6 = z3;
                eVar.a(b6, new c(iVar, interfaceC0735a2, newSetFromMap, null));
            }
            z7 = z4;
            z3 = z6;
        }
        boolean z8 = z7;
        boolean z9 = z3;
        eVar.e();
        set5.removeAll(newSetFromMap);
        if (z8) {
            arrayList2 = new ArrayList();
            for (InterfaceC0735a interfaceC0735a3 : set4) {
                if (interfaceC0735a3.c() >= i6 && a6.b(interfaceC0735a3.getPosition())) {
                    arrayList2.add(this.f7162Q.b(interfaceC0735a3.getPosition()));
                }
            }
        } else {
            arrayList2 = null;
        }
        for (f fVar : set5) {
            LatLng latLng = fVar.f7158b;
            n nVar = fVar.f7157a;
            boolean b7 = a6.b(latLng);
            if (!z9 && f7 > -3.0f && b7 && z8) {
                C1037a a8 = i.a(iVar, arrayList2, this.f7162Q.b(fVar.f7158b));
                if (a8 != null) {
                    LatLng a9 = this.f7162Q.a(a8);
                    LatLng latLng2 = fVar.f7158b;
                    ReentrantLock reentrantLock = eVar.f7148a;
                    reentrantLock.lock();
                    i iVar2 = eVar.f7156i;
                    b bVar = new b(iVar2, fVar, latLng2, a9);
                    bVar.f7140f = iVar2.f7172c.f6251H;
                    bVar.f7139e = true;
                    eVar.f7154g.add(bVar);
                    reentrantLock.unlock();
                } else {
                    eVar.d(nVar, true);
                }
            } else {
                eVar.d(nVar, b7);
            }
        }
        eVar.e();
        iVar.f7177h = newSetFromMap;
        iVar.f7180l = set4;
        iVar.f7182n = f2;
        this.f7160L.run();
    }
}
