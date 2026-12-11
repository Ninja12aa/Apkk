package z3;

import com.google.android.gms.maps.model.LatLng;
import e3.C1306a;
import e3.C1307b;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import x3.InterfaceC1882a;
import x3.InterfaceC1883b;

/* renamed from: z3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1903e {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1882a f12717a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f12718b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f12719c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f12720d;

    public C1903e(k kVar, InterfaceC1882a interfaceC1882a, Set set, LatLng latLng) {
        this.f12720d = kVar;
        this.f12717a = interfaceC1882a;
        this.f12718b = set;
        this.f12719c = latLng;
    }

    public static void a(C1903e c1903e, HandlerC1905g handlerC1905g) {
        C1904f c1904f;
        C1906h c1906h;
        x3.j jVar;
        C1904f c1904f2;
        C1904f c1904f3;
        C1906h c1906h2;
        x3.j jVar2;
        C1904f c1904f4;
        k kVar = c1903e.f12720d;
        InterfaceC1882a interfaceC1882a = c1903e.f12717a;
        boolean shouldRenderAsCluster = kVar.shouldRenderAsCluster(interfaceC1882a);
        Set set = c1903e.f12718b;
        LatLng latLng = c1903e.f12719c;
        if (shouldRenderAsCluster) {
            c1904f = kVar.mClusterMarkerCache;
            C1306a c1306a = (C1306a) ((e3.o) c1904f.f12721a.get(interfaceC1882a));
            if (c1306a == null) {
                C1307b c1307b = new C1307b();
                c1307b.t(latLng == null ? interfaceC1882a.getPosition() : latLng);
                kVar.onBeforeClusterRendered(interfaceC1882a, c1307b);
                jVar = kVar.mClusterManager;
                A3.b bVar = jVar.f12600U;
                e3.o a3 = bVar.f38g.f39S.a(c1307b);
                bVar.f32a.add(a3);
                bVar.f33b.f40T.put(a3, bVar);
                c1306a = (C1306a) a3;
                c1904f2 = kVar.mClusterMarkerCache;
                c1904f2.f12721a.put(interfaceC1882a, c1306a);
                c1904f2.f12722b.put(c1306a, interfaceC1882a);
                c1906h = new C1906h(c1306a);
                if (latLng != null) {
                    LatLng position = interfaceC1882a.getPosition();
                    ReentrantLock reentrantLock = handlerC1905g.f12724b;
                    reentrantLock.lock();
                    handlerC1905g.f12730h.add(new C1902d((k) handlerC1905g.j, c1906h, latLng, position));
                    reentrantLock.unlock();
                }
            } else {
                c1906h = new C1906h(c1306a);
                kVar.onClusterUpdated(interfaceC1882a, c1306a);
            }
            kVar.onClusterRendered(interfaceC1882a, c1306a);
            set.add(c1906h);
            return;
        }
        for (InterfaceC1883b interfaceC1883b : interfaceC1882a.b()) {
            c1904f3 = kVar.mMarkerCache;
            C1306a c1306a2 = (C1306a) ((e3.o) c1904f3.f12721a.get(interfaceC1883b));
            if (c1306a2 == null) {
                C1307b c1307b2 = new C1307b();
                if (latLng != null) {
                    c1307b2.t(latLng);
                } else {
                    c1307b2.t(interfaceC1883b.getPosition());
                    if (interfaceC1883b.getZIndex() != null) {
                        c1307b2.f8691f0 = interfaceC1883b.getZIndex().floatValue();
                    }
                }
                kVar.onBeforeClusterItemRendered(interfaceC1883b, c1307b2);
                jVar2 = kVar.mClusterManager;
                A3.b bVar2 = jVar2.f12599T;
                e3.o a6 = bVar2.f38g.f39S.a(c1307b2);
                bVar2.f32a.add(a6);
                bVar2.f33b.f40T.put(a6, bVar2);
                c1306a2 = (C1306a) a6;
                c1906h2 = new C1906h(c1306a2);
                c1904f4 = kVar.mMarkerCache;
                c1904f4.f12721a.put(interfaceC1883b, c1306a2);
                c1904f4.f12722b.put(c1306a2, interfaceC1883b);
                if (latLng != null) {
                    LatLng position2 = interfaceC1883b.getPosition();
                    ReentrantLock reentrantLock2 = handlerC1905g.f12724b;
                    reentrantLock2.lock();
                    handlerC1905g.f12730h.add(new C1902d((k) handlerC1905g.j, c1906h2, latLng, position2));
                    reentrantLock2.unlock();
                }
            } else {
                c1906h2 = new C1906h(c1306a2);
                kVar.onClusterItemUpdated(interfaceC1883b, c1306a2);
            }
            kVar.onClusterItemRendered(interfaceC1883b, c1306a2);
            set.add(c1906h2);
        }
    }
}
