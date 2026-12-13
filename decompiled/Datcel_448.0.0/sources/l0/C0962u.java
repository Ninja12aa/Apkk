package l0;

import C0.C0030x;
import a.AbstractC0345a;
import android.os.Bundle;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.EnumC0403n;
import androidx.lifecycle.InterfaceC0408t;
import f.k;
import i.C0794g;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: l0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0962u extends AbstractC0964w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.G f13948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f13949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0794g f13950c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0030x f13951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R2.r f13952e;

    public C0962u(R2.r rVar, androidx.lifecycle.G g2, AtomicReference atomicReference, C0794g c0794g, C0030x c0030x) {
        this.f13952e = rVar;
        this.f13948a = g2;
        this.f13949b = atomicReference;
        this.f13950c = c0794g;
        this.f13951d = c0030x;
    }

    @Override // l0.AbstractC0964w
    public final void a() {
        StringBuilder sb = new StringBuilder("fragment_");
        R2.r rVar = this.f13952e;
        sb.append(rVar.f13997e);
        sb.append("_rq#");
        sb.append(rVar.f14001g0.getAndIncrement());
        final String key = sb.toString();
        R2.r rVar2 = (R2.r) this.f13948a.f9048b;
        C0967z c0967z = rVar2.f13972H;
        final f.k kVar = (c0967z != null ? c0967z.f14017f : rVar2.T()).f11878u;
        kVar.getClass();
        kotlin.jvm.internal.k.f(key, "key");
        final C0794g c0794g = this.f13950c;
        final C0030x c0030x = this.f13951d;
        C0410v c0410v = rVar.f13995c0;
        if (c0410v.f9115c.compareTo(EnumC0403n.f9107d) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + rVar + " is attempting to register while current state is " + c0410v.f9115c + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        kVar.d(key);
        LinkedHashMap linkedHashMap = kVar.f11861c;
        h.g gVar = (h.g) linkedHashMap.get(key);
        if (gVar == null) {
            gVar = new h.g(c0410v);
        }
        androidx.lifecycle.r rVar3 = new androidx.lifecycle.r() { // from class: h.d
            @Override // androidx.lifecycle.r
            public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
                EnumC0402m enumC0402m2 = EnumC0402m.ON_START;
                k kVar2 = k.this;
                String str = key;
                LinkedHashMap linkedHashMap2 = kVar2.f11863e;
                if (enumC0402m2 != enumC0402m) {
                    if (EnumC0402m.ON_STOP == enumC0402m) {
                        linkedHashMap2.remove(str);
                        return;
                    } else {
                        if (EnumC0402m.ON_DESTROY == enumC0402m) {
                            kVar2.e(str);
                            return;
                        }
                        return;
                    }
                }
                C0030x c0030x2 = c0030x;
                linkedHashMap2.put(str, new f(c0030x2, c0794g));
                LinkedHashMap linkedHashMap3 = kVar2.f11864f;
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    c0030x2.b(obj);
                }
                Bundle bundle = kVar2.f11865g;
                C0776a c0776a = (C0776a) AbstractC0345a.k(bundle, str, C0776a.class);
                if (c0776a != null) {
                    bundle.remove(str);
                    c0030x2.b(new C0776a(c0776a.f12308b, c0776a.f12307a));
                }
            }
        };
        gVar.f12315a.a(rVar3);
        gVar.f12316b.add(rVar3);
        linkedHashMap.put(key, gVar);
        this.f13949b.set(new h.h(kVar, key, c0794g, 0));
    }
}
