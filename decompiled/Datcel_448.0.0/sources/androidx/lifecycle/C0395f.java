package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0395f implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9100a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9101b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9102c;

    public C0395f(DefaultLifecycleObserver defaultLifecycleObserver, r rVar) {
        kotlin.jvm.internal.k.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f9101b = defaultLifecycleObserver;
        this.f9102c = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        switch (this.f9100a) {
            case 0:
                int i9 = AbstractC0394e.f9099a[enumC0402m.ordinal()];
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f9101b;
                switch (i9) {
                    case 1:
                        defaultLifecycleObserver.c(interfaceC0408t);
                        break;
                    case 2:
                        defaultLifecycleObserver.f(interfaceC0408t);
                        break;
                    case 3:
                        defaultLifecycleObserver.a(interfaceC0408t);
                        break;
                    case 4:
                        defaultLifecycleObserver.e(interfaceC0408t);
                        break;
                    case 5:
                        defaultLifecycleObserver.g(interfaceC0408t);
                        break;
                    case 6:
                        defaultLifecycleObserver.b(interfaceC0408t);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f9102c;
                if (rVar != null) {
                    rVar.d(interfaceC0408t, enumC0402m);
                    return;
                }
                return;
            case 1:
                if (enumC0402m == EnumC0402m.ON_START) {
                    ((AbstractC0404o) this.f9101b).b(this);
                    ((O1.e) this.f9102c).h();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0391b) this.f9102c).f9092a;
                List list = (List) hashMap.get(enumC0402m);
                InterfaceC0407s interfaceC0407s = (InterfaceC0407s) this.f9101b;
                C0391b.a(list, interfaceC0408t, enumC0402m, interfaceC0407s);
                C0391b.a((List) hashMap.get(EnumC0402m.ON_ANY), interfaceC0408t, enumC0402m, interfaceC0407s);
                return;
        }
    }

    public C0395f(InterfaceC0407s interfaceC0407s) {
        this.f9101b = interfaceC0407s;
        C0393d c0393d = C0393d.f9096c;
        Class<?> cls = interfaceC0407s.getClass();
        C0391b c0391b = (C0391b) c0393d.f9097a.get(cls);
        this.f9102c = c0391b == null ? c0393d.a(cls, null) : c0391b;
    }

    public C0395f(O1.e eVar, AbstractC0404o abstractC0404o) {
        this.f9101b = abstractC0404o;
        this.f9102c = eVar;
    }
}
