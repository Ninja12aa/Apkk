package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import r.C1181a;
import s.C1220a;
import s.C1221b;
import s.C1222c;
import s.C1223d;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410v extends AbstractC0404o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9113a;

    /* renamed from: b, reason: collision with root package name */
    public C1220a f9114b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0403n f9115c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f9116d;

    /* renamed from: e, reason: collision with root package name */
    public int f9117e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9118f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9119g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f9120h;

    /* renamed from: i, reason: collision with root package name */
    public final T7.s f9121i;

    public C0410v(InterfaceC0408t interfaceC0408t) {
        new AtomicReference(null);
        this.f9113a = true;
        this.f9114b = new C1220a();
        EnumC0403n enumC0403n = EnumC0403n.f9105b;
        this.f9115c = enumC0403n;
        this.f9120h = new ArrayList();
        this.f9116d = new WeakReference(interfaceC0408t);
        this.f9121i = new T7.s(enumC0403n);
    }

    @Override // androidx.lifecycle.AbstractC0404o
    public final void a(InterfaceC0407s observer) {
        r c0395f;
        Object obj;
        InterfaceC0408t interfaceC0408t;
        ArrayList arrayList = this.f9120h;
        int i9 = 1;
        kotlin.jvm.internal.k.f(observer, "observer");
        d("addObserver");
        EnumC0403n enumC0403n = this.f9115c;
        EnumC0403n enumC0403n2 = EnumC0403n.f9104a;
        if (enumC0403n != enumC0403n2) {
            enumC0403n2 = EnumC0403n.f9105b;
        }
        C0409u c0409u = new C0409u();
        HashMap hashMap = AbstractC0411w.f9122a;
        boolean z8 = observer instanceof r;
        boolean z9 = observer instanceof DefaultLifecycleObserver;
        if (z8 && z9) {
            c0395f = new C0395f((DefaultLifecycleObserver) observer, (r) observer);
        } else if (z9) {
            c0395f = new C0395f((DefaultLifecycleObserver) observer, (r) null);
        } else if (z8) {
            c0395f = (r) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (AbstractC0411w.b(cls) == 2) {
                Object obj2 = AbstractC0411w.f9123b.get(cls);
                kotlin.jvm.internal.k.c(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0411w.a((Constructor) list.get(0), observer);
                    throw null;
                }
                int size = list.size();
                InterfaceC0397h[] interfaceC0397hArr = new InterfaceC0397h[size];
                if (size > 0) {
                    AbstractC0411w.a((Constructor) list.get(0), observer);
                    throw null;
                }
                c0395f = new O1.b(interfaceC0397hArr, i9);
            } else {
                c0395f = new C0395f(observer);
            }
        }
        c0409u.f9112b = c0395f;
        c0409u.f9111a = enumC0403n2;
        C1220a c1220a = this.f9114b;
        C1222c i10 = c1220a.i(observer);
        if (i10 != null) {
            obj = i10.f15833b;
        } else {
            HashMap hashMap2 = c1220a.f15828e;
            C1222c c1222c = new C1222c(observer, c0409u);
            c1220a.f15842d++;
            C1222c c1222c2 = c1220a.f15840b;
            if (c1222c2 == null) {
                c1220a.f15839a = c1222c;
                c1220a.f15840b = c1222c;
            } else {
                c1222c2.f15834c = c1222c;
                c1222c.f15835d = c1222c2;
                c1220a.f15840b = c1222c;
            }
            hashMap2.put(observer, c1222c);
            obj = null;
        }
        if (((C0409u) obj) == null && (interfaceC0408t = (InterfaceC0408t) this.f9116d.get()) != null) {
            boolean z10 = this.f9117e != 0 || this.f9118f;
            EnumC0403n c3 = c(observer);
            this.f9117e++;
            while (c0409u.f9111a.compareTo(c3) < 0 && this.f9114b.f15828e.containsKey(observer)) {
                arrayList.add(c0409u.f9111a);
                C0400k c0400k = EnumC0402m.Companion;
                EnumC0403n state = c0409u.f9111a;
                c0400k.getClass();
                kotlin.jvm.internal.k.f(state, "state");
                int ordinal = state.ordinal();
                EnumC0402m enumC0402m = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EnumC0402m.ON_RESUME : EnumC0402m.ON_START : EnumC0402m.ON_CREATE;
                if (enumC0402m == null) {
                    throw new IllegalStateException("no event up from " + c0409u.f9111a);
                }
                c0409u.a(interfaceC0408t, enumC0402m);
                arrayList.remove(arrayList.size() - 1);
                c3 = c(observer);
            }
            if (!z10) {
                h();
            }
            this.f9117e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0404o
    public final void b(InterfaceC0407s observer) {
        kotlin.jvm.internal.k.f(observer, "observer");
        d("removeObserver");
        this.f9114b.k(observer);
    }

    public final EnumC0403n c(InterfaceC0407s interfaceC0407s) {
        C0409u c0409u;
        HashMap hashMap = this.f9114b.f15828e;
        C1222c c1222c = hashMap.containsKey(interfaceC0407s) ? ((C1222c) hashMap.get(interfaceC0407s)).f15835d : null;
        EnumC0403n enumC0403n = (c1222c == null || (c0409u = (C0409u) c1222c.f15833b) == null) ? null : c0409u.f9111a;
        ArrayList arrayList = this.f9120h;
        EnumC0403n enumC0403n2 = arrayList.isEmpty() ? null : (EnumC0403n) arrayList.get(arrayList.size() - 1);
        EnumC0403n state1 = this.f9115c;
        kotlin.jvm.internal.k.f(state1, "state1");
        if (enumC0403n == null || enumC0403n.compareTo(state1) >= 0) {
            enumC0403n = state1;
        }
        return (enumC0403n2 == null || enumC0403n2.compareTo(enumC0403n) >= 0) ? enumC0403n : enumC0403n2;
    }

    public final void d(String str) {
        if (this.f9113a) {
            C1181a.y().f15652a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(B2.v.k("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(EnumC0402m event) {
        kotlin.jvm.internal.k.f(event, "event");
        d("handleLifecycleEvent");
        f(event.a());
    }

    public final void f(EnumC0403n enumC0403n) {
        EnumC0403n enumC0403n2 = this.f9115c;
        if (enumC0403n2 == enumC0403n) {
            return;
        }
        EnumC0403n enumC0403n3 = EnumC0403n.f9105b;
        EnumC0403n enumC0403n4 = EnumC0403n.f9104a;
        if (enumC0403n2 == enumC0403n3 && enumC0403n == enumC0403n4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0403n + ", but was " + this.f9115c + " in component " + this.f9116d.get()).toString());
        }
        this.f9115c = enumC0403n;
        if (this.f9118f || this.f9117e != 0) {
            this.f9119g = true;
            return;
        }
        this.f9118f = true;
        h();
        this.f9118f = false;
        if (this.f9115c == enumC0403n4) {
            this.f9114b = new C1220a();
        }
    }

    public final void g() {
        EnumC0403n enumC0403n = EnumC0403n.f9106c;
        d("setCurrentState");
        f(enumC0403n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        r12.f9119g = false;
        r0 = r12.f9115c;
        r1 = r12.f9121i;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        r0 = U7.k.f6868a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        r1.b(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        InterfaceC0408t interfaceC0408t = (InterfaceC0408t) this.f9116d.get();
        if (interfaceC0408t == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C1220a c1220a = this.f9114b;
            if (c1220a.f15842d != 0) {
                C1222c c1222c = c1220a.f15839a;
                kotlin.jvm.internal.k.c(c1222c);
                EnumC0403n enumC0403n = ((C0409u) c1222c.f15833b).f9111a;
                C1222c c1222c2 = this.f9114b.f15840b;
                kotlin.jvm.internal.k.c(c1222c2);
                EnumC0403n enumC0403n2 = ((C0409u) c1222c2.f15833b).f9111a;
                if (enumC0403n == enumC0403n2 && this.f9115c == enumC0403n2) {
                    break;
                }
                this.f9119g = false;
                EnumC0403n enumC0403n3 = this.f9115c;
                C1222c c1222c3 = this.f9114b.f15839a;
                kotlin.jvm.internal.k.c(c1222c3);
                if (enumC0403n3.compareTo(((C0409u) c1222c3.f15833b).f9111a) < 0) {
                    C1220a c1220a2 = this.f9114b;
                    C1221b c1221b = new C1221b(c1220a2.f15840b, c1220a2.f15839a, 1);
                    c1220a2.f15841c.put(c1221b, Boolean.FALSE);
                    while (c1221b.hasNext() && !this.f9119g) {
                        Map.Entry entry = (Map.Entry) c1221b.next();
                        kotlin.jvm.internal.k.e(entry, "next()");
                        InterfaceC0407s interfaceC0407s = (InterfaceC0407s) entry.getKey();
                        C0409u c0409u = (C0409u) entry.getValue();
                        while (c0409u.f9111a.compareTo(this.f9115c) > 0 && !this.f9119g && this.f9114b.f15828e.containsKey(interfaceC0407s)) {
                            C0400k c0400k = EnumC0402m.Companion;
                            EnumC0403n state = c0409u.f9111a;
                            c0400k.getClass();
                            kotlin.jvm.internal.k.f(state, "state");
                            int ordinal = state.ordinal();
                            EnumC0402m enumC0402m = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC0402m.ON_PAUSE : EnumC0402m.ON_STOP : EnumC0402m.ON_DESTROY;
                            if (enumC0402m == null) {
                                throw new IllegalStateException("no event down from " + c0409u.f9111a);
                            }
                            this.f9120h.add(enumC0402m.a());
                            c0409u.a(interfaceC0408t, enumC0402m);
                            ArrayList arrayList = this.f9120h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C1222c c1222c4 = this.f9114b.f15840b;
                if (!this.f9119g && c1222c4 != null && this.f9115c.compareTo(((C0409u) c1222c4.f15833b).f9111a) > 0) {
                    C1220a c1220a3 = this.f9114b;
                    c1220a3.getClass();
                    C1223d c1223d = new C1223d(c1220a3);
                    c1220a3.f15841c.put(c1223d, Boolean.FALSE);
                    while (c1223d.hasNext() && !this.f9119g) {
                        Map.Entry entry2 = (Map.Entry) c1223d.next();
                        InterfaceC0407s interfaceC0407s2 = (InterfaceC0407s) entry2.getKey();
                        C0409u c0409u2 = (C0409u) entry2.getValue();
                        while (c0409u2.f9111a.compareTo(this.f9115c) < 0 && !this.f9119g && this.f9114b.f15828e.containsKey(interfaceC0407s2)) {
                            this.f9120h.add(c0409u2.f9111a);
                            C0400k c0400k2 = EnumC0402m.Companion;
                            EnumC0403n state2 = c0409u2.f9111a;
                            c0400k2.getClass();
                            kotlin.jvm.internal.k.f(state2, "state");
                            int ordinal2 = state2.ordinal();
                            EnumC0402m enumC0402m2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : EnumC0402m.ON_RESUME : EnumC0402m.ON_START : EnumC0402m.ON_CREATE;
                            if (enumC0402m2 == null) {
                                throw new IllegalStateException("no event up from " + c0409u2.f9111a);
                            }
                            c0409u2.a(interfaceC0408t, enumC0402m2);
                            ArrayList arrayList2 = this.f9120h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
