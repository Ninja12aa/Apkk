package B0;

import B.C0036y;
import O2.AbstractC0202e7;
import android.os.Bundle;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.InterfaceC0720s;
import androidx.lifecycle.InterfaceC0722u;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0061y extends B {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A2.f f633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f634b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f635c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0036y f636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U1.x f637e;

    public C0061y(U1.x xVar, A2.f fVar, AtomicReference atomicReference, T t6, C0036y c0036y) {
        this.f637e = xVar;
        this.f633a = fVar;
        this.f634b = atomicReference;
        this.f635c = t6;
        this.f636d = c0036y;
    }

    @Override // B0.B
    public final void a() {
        StringBuilder sb = new StringBuilder("fragment_");
        U1.x xVar = this.f637e;
        sb.append(xVar.f366X);
        sb.append("_rq#");
        sb.append(xVar.f361L0.getAndIncrement());
        final String sb2 = sb.toString();
        final e.j jVar = (e.j) this.f633a.apply(null);
        LinkedHashMap linkedHashMap = jVar.f7206c;
        G5.i.f("key", sb2);
        C0724w c0724w = xVar.f356H0;
        if (!c0724w.f6056c.a(EnumC0717o.STARTED)) {
            jVar.d(sb2);
            g.f fVar = (g.f) linkedHashMap.get(sb2);
            if (fVar == null) {
                fVar = new g.f(c0724w);
            }
            final C0036y c0036y = this.f636d;
            final T t6 = this.f635c;
            InterfaceC0720s interfaceC0720s = new InterfaceC0720s() { // from class: g.d
                @Override // androidx.lifecycle.InterfaceC0720s
                public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
                    e.j jVar2 = e.j.this;
                    Bundle bundle = jVar2.f7210g;
                    LinkedHashMap linkedHashMap2 = jVar2.f7208e;
                    LinkedHashMap linkedHashMap3 = jVar2.f7209f;
                    EnumC0716n enumC0716n2 = EnumC0716n.ON_START;
                    String str = sb2;
                    if (enumC0716n2 == enumC0716n) {
                        C0036y c0036y2 = c0036y;
                        linkedHashMap2.put(str, new C1001e(c0036y2, t6));
                        if (linkedHashMap3.containsKey(str)) {
                            Object obj = linkedHashMap3.get(str);
                            linkedHashMap3.remove(str);
                            c0036y2.p(obj);
                        }
                        C0997a c0997a = (C0997a) AbstractC0202e7.a(bundle, str, C0997a.class);
                        if (c0997a != null) {
                            bundle.remove(str);
                            c0036y2.p(new C0997a(c0997a.f7580L, c0997a.f7579H));
                            return;
                        }
                        return;
                    }
                    if (EnumC0716n.ON_STOP == enumC0716n) {
                        linkedHashMap2.remove(str);
                    } else if (EnumC0716n.ON_DESTROY == enumC0716n) {
                        jVar2.e(str);
                    }
                }
            };
            fVar.f7587a.a(interfaceC0720s);
            fVar.f7588b.add(interfaceC0720s);
            linkedHashMap.put(sb2, fVar);
            this.f634b.set(new g.g(jVar, sb2, t6, 0));
            return;
        }
        throw new IllegalStateException(("LifecycleOwner " + xVar + " is attempting to register while current state is " + c0724w.f6056c + ". LifecycleOwners must call register before they are STARTED.").toString());
    }
}
