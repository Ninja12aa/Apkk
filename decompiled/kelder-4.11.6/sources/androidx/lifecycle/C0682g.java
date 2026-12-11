package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0682g implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6180S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final Object f6181T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f6182U;

    public C0682g(DefaultLifecycleObserver defaultLifecycleObserver, InterfaceC0693s interfaceC0693s) {
        kotlin.jvm.internal.l.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f6181T = defaultLifecycleObserver;
        this.f6182U = interfaceC0693s;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        switch (this.f6180S) {
            case 0:
                int i5 = AbstractC0681f.f6179a[enumC0689n.ordinal()];
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f6181T;
                switch (i5) {
                    case 1:
                        defaultLifecycleObserver.onCreate(interfaceC0695u);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(interfaceC0695u);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(interfaceC0695u);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(interfaceC0695u);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(interfaceC0695u);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(interfaceC0695u);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC0693s interfaceC0693s = (InterfaceC0693s) this.f6182U;
                if (interfaceC0693s != null) {
                    interfaceC0693s.c(interfaceC0695u, enumC0689n);
                    return;
                }
                return;
            case 1:
                if (enumC0689n == EnumC0689n.ON_START) {
                    ((AbstractC0691p) this.f6181T).b(this);
                    ((b1.e) this.f6182U).d();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0677b) this.f6182U).f6168a;
                List list = (List) hashMap.get(enumC0689n);
                InterfaceC0694t interfaceC0694t = (InterfaceC0694t) this.f6181T;
                C0677b.a(list, interfaceC0695u, enumC0689n, interfaceC0694t);
                C0677b.a((List) hashMap.get(EnumC0689n.ON_ANY), interfaceC0695u, enumC0689n, interfaceC0694t);
                return;
        }
    }

    public C0682g(InterfaceC0694t interfaceC0694t) {
        this.f6181T = interfaceC0694t;
        C0679d c0679d = C0679d.f6173c;
        Class<?> cls = interfaceC0694t.getClass();
        C0677b c0677b = (C0677b) c0679d.f6174a.get(cls);
        this.f6182U = c0677b == null ? c0679d.a(cls, null) : c0677b;
    }

    public C0682g(AbstractC0691p abstractC0691p, b1.e eVar) {
        this.f6181T = abstractC0691p;
        this.f6182U = eVar;
    }
}
