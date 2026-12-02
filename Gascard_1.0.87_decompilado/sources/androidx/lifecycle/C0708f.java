package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0708f implements InterfaceC0720s {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6046H = 1;

    /* renamed from: L, reason: collision with root package name */
    public final Object f6047L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f6048M;

    public C0708f(DefaultLifecycleObserver defaultLifecycleObserver, InterfaceC0720s interfaceC0720s) {
        G5.i.f("defaultLifecycleObserver", defaultLifecycleObserver);
        this.f6047L = defaultLifecycleObserver;
        this.f6048M = interfaceC0720s;
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        switch (this.f6046H) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f6047L;
                switch (AbstractC0707e.f6045a[enumC0716n.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(interfaceC0722u);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(interfaceC0722u);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(interfaceC0722u);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(interfaceC0722u);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(interfaceC0722u);
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        defaultLifecycleObserver.onDestroy(interfaceC0722u);
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC0720s interfaceC0720s = (InterfaceC0720s) this.f6048M;
                if (interfaceC0720s != null) {
                    interfaceC0720s.o(interfaceC0722u, enumC0716n);
                    return;
                }
                return;
            case 1:
                if (enumC0716n == EnumC0716n.ON_START) {
                    ((AbstractC0718p) this.f6047L).b(this);
                    ((M0.e) this.f6048M).d();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0704b) this.f6048M).f6038a;
                List list = (List) hashMap.get(enumC0716n);
                Object obj = this.f6047L;
                C0704b.a(list, interfaceC0722u, enumC0716n, obj);
                C0704b.a((List) hashMap.get(EnumC0716n.ON_ANY), interfaceC0722u, enumC0716n, obj);
                return;
        }
    }

    public C0708f(InterfaceC0721t interfaceC0721t) {
        this.f6047L = interfaceC0721t;
        C0706d c0706d = C0706d.f6042c;
        Class<?> cls = interfaceC0721t.getClass();
        C0704b c0704b = (C0704b) c0706d.f6043a.get(cls);
        this.f6048M = c0704b == null ? c0706d.a(cls, null) : c0704b;
    }

    public C0708f(M0.e eVar, AbstractC0718p abstractC0718p) {
        this.f6047L = abstractC0718p;
        this.f6048M = eVar;
    }
}
