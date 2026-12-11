package z3;

import com.google.android.gms.maps.model.LatLng;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import x3.InterfaceC1882a;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1882a f12753a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f12754b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f12755c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f12756d;

    public n(r rVar, InterfaceC1882a interfaceC1882a, Set set, LatLng latLng) {
        this.f12756d = rVar;
        this.f12753a = interfaceC1882a;
        this.f12754b = set;
        this.f12755c = latLng;
    }

    public static void a(n nVar, HandlerC1905g handlerC1905g) {
        o oVar;
        p pVar;
        x3.j jVar;
        o oVar2;
        o oVar3;
        p pVar2;
        x3.j jVar2;
        o oVar4;
        r rVar = nVar.f12756d;
        InterfaceC1882a interfaceC1882a = nVar.f12753a;
        boolean shouldRenderAsCluster = rVar.shouldRenderAsCluster(interfaceC1882a);
        Set set = nVar.f12754b;
        LatLng latLng = nVar.f12755c;
        if (shouldRenderAsCluster) {
            oVar = rVar.mClusterMarkerCache;
            e3.o oVar5 = (e3.o) oVar.f12757a.get(interfaceC1882a);
            if (oVar5 == null) {
                e3.p pVar3 = new e3.p();
                pVar3.l(latLng == null ? interfaceC1882a.getPosition() : latLng);
                rVar.onBeforeClusterRendered(interfaceC1882a, pVar3);
                jVar = rVar.mClusterManager;
                A3.b bVar = jVar.f12600U;
                oVar5 = bVar.f38g.f39S.a(pVar3);
                bVar.f32a.add(oVar5);
                bVar.f33b.f40T.put(oVar5, bVar);
                oVar2 = rVar.mClusterMarkerCache;
                oVar2.f12757a.put(interfaceC1882a, oVar5);
                oVar2.f12758b.put(oVar5, interfaceC1882a);
                pVar = new p(oVar5);
                if (latLng != null) {
                    LatLng position = interfaceC1882a.getPosition();
                    ReentrantLock reentrantLock = handlerC1905g.f12724b;
                    reentrantLock.lock();
                    handlerC1905g.f12730h.add(new m((r) handlerC1905g.j, pVar, latLng, position));
                    reentrantLock.unlock();
                }
            } else {
                pVar = new p(oVar5);
                rVar.onClusterUpdated(interfaceC1882a, oVar5);
            }
            rVar.onClusterRendered(interfaceC1882a, oVar5);
            set.add(pVar);
            return;
        }
        for (InterfaceC1883b interfaceC1883b : interfaceC1882a.b()) {
            oVar3 = rVar.mMarkerCache;
            e3.o oVar6 = (e3.o) oVar3.f12757a.get(interfaceC1883b);
            if (oVar6 == null) {
                e3.p pVar4 = new e3.p();
                if (latLng != null) {
                    pVar4.f8678S = latLng;
                } else {
                    pVar4.l(interfaceC1883b.getPosition());
                    if (interfaceC1883b.getZIndex() != null) {
                        pVar4.f8691f0 = interfaceC1883b.getZIndex().floatValue();
                    }
                }
                rVar.onBeforeClusterItemRendered(interfaceC1883b, pVar4);
                jVar2 = rVar.mClusterManager;
                A3.b bVar2 = jVar2.f12599T;
                oVar6 = bVar2.f38g.f39S.a(pVar4);
                bVar2.f32a.add(oVar6);
                bVar2.f33b.f40T.put(oVar6, bVar2);
                pVar2 = new p(oVar6);
                oVar4 = rVar.mMarkerCache;
                oVar4.f12757a.put(interfaceC1883b, oVar6);
                oVar4.f12758b.put(oVar6, interfaceC1883b);
                if (latLng != null) {
                    LatLng position2 = interfaceC1883b.getPosition();
                    ReentrantLock reentrantLock2 = handlerC1905g.f12724b;
                    reentrantLock2.lock();
                    handlerC1905g.f12730h.add(new m((r) handlerC1905g.j, pVar2, latLng, position2));
                    reentrantLock2.unlock();
                }
            } else {
                pVar2 = new p(oVar6);
                rVar.onClusterItemUpdated(interfaceC1883b, oVar6);
            }
            rVar.onClusterItemRendered(interfaceC1883b, oVar6);
            set.add(pVar2);
        }
    }
}
