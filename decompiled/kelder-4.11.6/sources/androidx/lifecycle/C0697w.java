package androidx.lifecycle;

import B.AbstractC0020i;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import o.C1657a;
import p.C1669a;
import p.C1671c;

/* renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0697w extends AbstractC0691p {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6193a;

    /* renamed from: b, reason: collision with root package name */
    public C1669a f6194b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0690o f6195c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f6196d;

    /* renamed from: e, reason: collision with root package name */
    public int f6197e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6198f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6199g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6200h;

    /* renamed from: i, reason: collision with root package name */
    public final f5.B f6201i;

    public C0697w(InterfaceC0695u interfaceC0695u) {
        new AtomicReference();
        this.f6193a = true;
        this.f6194b = new C1669a();
        EnumC0690o enumC0690o = EnumC0690o.f6185T;
        this.f6195c = enumC0690o;
        this.f6200h = new ArrayList();
        this.f6196d = new WeakReference(interfaceC0695u);
        this.f6201i = new f5.B(enumC0690o);
    }

    @Override // androidx.lifecycle.AbstractC0691p
    public final void a(InterfaceC0694t observer) {
        InterfaceC0693s c0682g;
        InterfaceC0695u interfaceC0695u;
        ArrayList arrayList = this.f6200h;
        kotlin.jvm.internal.l.f(observer, "observer");
        d("addObserver");
        EnumC0690o enumC0690o = this.f6195c;
        EnumC0690o enumC0690o2 = EnumC0690o.f6184S;
        if (enumC0690o != enumC0690o2) {
            enumC0690o2 = EnumC0690o.f6185T;
        }
        C0696v c0696v = new C0696v();
        HashMap hashMap = AbstractC0698x.f6202a;
        boolean z2 = observer instanceof InterfaceC0693s;
        boolean z6 = observer instanceof DefaultLifecycleObserver;
        if (z2 && z6) {
            c0682g = new C0682g((DefaultLifecycleObserver) observer, (InterfaceC0693s) observer);
        } else if (z6) {
            c0682g = new C0682g((DefaultLifecycleObserver) observer, (InterfaceC0693s) null);
        } else if (z2) {
            c0682g = (InterfaceC0693s) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (AbstractC0698x.b(cls) == 2) {
                Object obj = AbstractC0698x.f6203b.get(cls);
                kotlin.jvm.internal.l.c(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    AbstractC0698x.a((Constructor) list.get(0), observer);
                    throw null;
                }
                int size = list.size();
                InterfaceC0684i[] interfaceC0684iArr = new InterfaceC0684i[size];
                if (size > 0) {
                    AbstractC0698x.a((Constructor) list.get(0), observer);
                    throw null;
                }
                c0682g = new C0680e(r1, interfaceC0684iArr);
            } else {
                c0682g = new C0682g(observer);
            }
        }
        c0696v.f6192b = c0682g;
        c0696v.f6191a = enumC0690o2;
        if (((C0696v) this.f6194b.b(observer, c0696v)) == null && (interfaceC0695u = (InterfaceC0695u) this.f6196d.get()) != null) {
            r1 = (this.f6197e != 0 || this.f6198f) ? 1 : 0;
            EnumC0690o c6 = c(observer);
            this.f6197e++;
            while (c0696v.f6191a.compareTo(c6) < 0 && this.f6194b.f11456W.containsKey(observer)) {
                arrayList.add(c0696v.f6191a);
                C0687l c0687l = EnumC0689n.Companion;
                EnumC0690o state = c0696v.f6191a;
                c0687l.getClass();
                kotlin.jvm.internal.l.f(state, "state");
                int ordinal = state.ordinal();
                EnumC0689n enumC0689n = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EnumC0689n.ON_RESUME : EnumC0689n.ON_START : EnumC0689n.ON_CREATE;
                if (enumC0689n == null) {
                    throw new IllegalStateException("no event up from " + c0696v.f6191a);
                }
                c0696v.a(interfaceC0695u, enumC0689n);
                arrayList.remove(arrayList.size() - 1);
                c6 = c(observer);
            }
            if (r1 == 0) {
                h();
            }
            this.f6197e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0691p
    public final void b(InterfaceC0694t observer) {
        kotlin.jvm.internal.l.f(observer, "observer");
        d("removeObserver");
        this.f6194b.c(observer);
    }

    public final EnumC0690o c(InterfaceC0694t interfaceC0694t) {
        C0696v c0696v;
        HashMap hashMap = this.f6194b.f11456W;
        C1671c c1671c = hashMap.containsKey(interfaceC0694t) ? ((C1671c) hashMap.get(interfaceC0694t)).f11463V : null;
        EnumC0690o enumC0690o = (c1671c == null || (c0696v = (C0696v) c1671c.f11461T) == null) ? null : c0696v.f6191a;
        ArrayList arrayList = this.f6200h;
        EnumC0690o enumC0690o2 = arrayList.isEmpty() ? null : (EnumC0690o) arrayList.get(arrayList.size() - 1);
        EnumC0690o state1 = this.f6195c;
        kotlin.jvm.internal.l.f(state1, "state1");
        if (enumC0690o == null || enumC0690o.compareTo(state1) >= 0) {
            enumC0690o = state1;
        }
        return (enumC0690o2 == null || enumC0690o2.compareTo(enumC0690o) >= 0) ? enumC0690o : enumC0690o2;
    }

    public final void d(String str) {
        if (this.f6193a) {
            C1657a.a().f11390a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC0020i.j("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(EnumC0689n event) {
        kotlin.jvm.internal.l.f(event, "event");
        d("handleLifecycleEvent");
        f(event.a());
    }

    public final void f(EnumC0690o enumC0690o) {
        EnumC0690o enumC0690o2 = this.f6195c;
        if (enumC0690o2 == enumC0690o) {
            return;
        }
        EnumC0690o enumC0690o3 = EnumC0690o.f6185T;
        EnumC0690o enumC0690o4 = EnumC0690o.f6184S;
        if (enumC0690o2 == enumC0690o3 && enumC0690o == enumC0690o4) {
            throw new IllegalStateException(("no event down from " + this.f6195c + " in component " + this.f6196d.get()).toString());
        }
        this.f6195c = enumC0690o;
        if (this.f6198f || this.f6197e != 0) {
            this.f6199g = true;
            return;
        }
        this.f6198f = true;
        h();
        this.f6198f = false;
        if (this.f6195c == enumC0690o4) {
            this.f6194b = new C1669a();
        }
    }

    public final void g() {
        EnumC0690o enumC0690o = EnumC0690o.f6186U;
        d("setCurrentState");
        f(enumC0690o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.f6199g = false;
        r12.f6201i.K(r12.f6195c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0697w.h():void");
    }
}
