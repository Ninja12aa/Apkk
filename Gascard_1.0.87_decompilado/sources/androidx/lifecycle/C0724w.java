package androidx.lifecycle;

import B.AbstractC0025m0;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import o.C1490a;
import p.C1529a;
import p.C1530b;
import p.C1531c;
import p.C1532d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0724w extends AbstractC0718p {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6054a;

    /* renamed from: b, reason: collision with root package name */
    public C1529a f6055b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0717o f6056c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f6057d;

    /* renamed from: e, reason: collision with root package name */
    public int f6058e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6059f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6060g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6061h;

    /* renamed from: i, reason: collision with root package name */
    public final S5.s f6062i;

    public C0724w(InterfaceC0722u interfaceC0722u) {
        new AtomicReference();
        this.f6054a = true;
        this.f6055b = new C1529a();
        EnumC0717o enumC0717o = EnumC0717o.INITIALIZED;
        this.f6056c = enumC0717o;
        this.f6061h = new ArrayList();
        this.f6057d = new WeakReference(interfaceC0722u);
        this.f6062i = new S5.s(enumC0717o == null ? T5.j.f4281a : enumC0717o);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.v, java.lang.Object] */
    @Override // androidx.lifecycle.AbstractC0718p
    public final void a(InterfaceC0721t interfaceC0721t) {
        InterfaceC0720s c0708f;
        InterfaceC0722u interfaceC0722u;
        G5.i.f("observer", interfaceC0721t);
        d("addObserver");
        EnumC0717o enumC0717o = this.f6056c;
        EnumC0717o enumC0717o2 = EnumC0717o.DESTROYED;
        if (enumC0717o != enumC0717o2) {
            enumC0717o2 = EnumC0717o.INITIALIZED;
        }
        G5.i.f("initialState", enumC0717o2);
        ?? obj = new Object();
        HashMap hashMap = AbstractC0725x.f6063a;
        boolean z3 = interfaceC0721t instanceof InterfaceC0720s;
        boolean z4 = interfaceC0721t instanceof DefaultLifecycleObserver;
        Object obj2 = null;
        boolean z6 = false;
        if (z3 && z4) {
            c0708f = new C0708f((DefaultLifecycleObserver) interfaceC0721t, (InterfaceC0720s) interfaceC0721t);
        } else if (z4) {
            c0708f = new C0708f((DefaultLifecycleObserver) interfaceC0721t, (InterfaceC0720s) null);
        } else if (z3) {
            c0708f = (InterfaceC0720s) interfaceC0721t;
        } else {
            Class<?> cls = interfaceC0721t.getClass();
            int i6 = 2;
            if (AbstractC0725x.b(cls) == 2) {
                Object obj3 = AbstractC0725x.f6064b.get(cls);
                G5.i.c(obj3);
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    InterfaceC0710h[] interfaceC0710hArr = new InterfaceC0710h[size];
                    if (size <= 0) {
                        c0708f = new M0.b(i6, interfaceC0710hArr);
                    } else {
                        AbstractC0725x.a((Constructor) list.get(0), interfaceC0721t);
                        throw null;
                    }
                } else {
                    AbstractC0725x.a((Constructor) list.get(0), interfaceC0721t);
                    throw null;
                }
            } else {
                c0708f = new C0708f(interfaceC0721t);
            }
        }
        obj.f6053b = c0708f;
        obj.f6052a = enumC0717o2;
        C1529a c1529a = this.f6055b;
        C1531c d6 = c1529a.d(interfaceC0721t);
        if (d6 != null) {
            obj2 = d6.f12328L;
        } else {
            HashMap hashMap2 = c1529a.f12323X;
            C1531c c1531c = new C1531c(interfaceC0721t, obj);
            c1529a.f12337Q++;
            C1531c c1531c2 = c1529a.f12335L;
            if (c1531c2 == null) {
                c1529a.f12334H = c1531c;
                c1529a.f12335L = c1531c;
            } else {
                c1531c2.f12329M = c1531c;
                c1531c.f12330Q = c1531c2;
                c1529a.f12335L = c1531c;
            }
            hashMap2.put(interfaceC0721t, c1531c);
        }
        if (((C0723v) obj2) != null || (interfaceC0722u = (InterfaceC0722u) this.f6057d.get()) == null) {
            return;
        }
        if (this.f6058e != 0 || this.f6059f) {
            z6 = true;
        }
        EnumC0717o c6 = c(interfaceC0721t);
        this.f6058e++;
        while (obj.f6052a.compareTo(c6) < 0 && this.f6055b.f12323X.containsKey(interfaceC0721t)) {
            EnumC0717o enumC0717o3 = obj.f6052a;
            ArrayList arrayList = this.f6061h;
            arrayList.add(enumC0717o3);
            C0714l c0714l = EnumC0716n.Companion;
            EnumC0717o enumC0717o4 = obj.f6052a;
            c0714l.getClass();
            EnumC0716n a6 = C0714l.a(enumC0717o4);
            if (a6 != null) {
                obj.a(interfaceC0722u, a6);
                arrayList.remove(arrayList.size() - 1);
                c6 = c(interfaceC0721t);
            } else {
                throw new IllegalStateException("no event up from " + obj.f6052a);
            }
        }
        if (!z6) {
            h();
        }
        this.f6058e--;
    }

    @Override // androidx.lifecycle.AbstractC0718p
    public final void b(InterfaceC0721t interfaceC0721t) {
        G5.i.f("observer", interfaceC0721t);
        d("removeObserver");
        this.f6055b.e(interfaceC0721t);
    }

    public final EnumC0717o c(InterfaceC0721t interfaceC0721t) {
        C1531c c1531c;
        EnumC0717o enumC0717o;
        C0723v c0723v;
        HashMap hashMap = this.f6055b.f12323X;
        EnumC0717o enumC0717o2 = null;
        if (hashMap.containsKey(interfaceC0721t)) {
            c1531c = ((C1531c) hashMap.get(interfaceC0721t)).f12330Q;
        } else {
            c1531c = null;
        }
        if (c1531c != null && (c0723v = (C0723v) c1531c.f12328L) != null) {
            enumC0717o = c0723v.f6052a;
        } else {
            enumC0717o = null;
        }
        ArrayList arrayList = this.f6061h;
        if (!arrayList.isEmpty()) {
            enumC0717o2 = (EnumC0717o) arrayList.get(arrayList.size() - 1);
        }
        EnumC0717o enumC0717o3 = this.f6056c;
        G5.i.f("state1", enumC0717o3);
        if (enumC0717o == null || enumC0717o.compareTo(enumC0717o3) >= 0) {
            enumC0717o = enumC0717o3;
        }
        if (enumC0717o2 != null && enumC0717o2.compareTo(enumC0717o) < 0) {
            return enumC0717o2;
        }
        return enumC0717o;
    }

    public final void d(String str) {
        if (this.f6054a) {
            C1490a.a().f12164a.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            } else {
                throw new IllegalStateException(AbstractC0025m0.D("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(EnumC0716n enumC0716n) {
        G5.i.f("event", enumC0716n);
        d("handleLifecycleEvent");
        f(enumC0716n.a());
    }

    public final void f(EnumC0717o enumC0717o) {
        EnumC0717o enumC0717o2 = this.f6056c;
        if (enumC0717o2 != enumC0717o) {
            if (enumC0717o2 == EnumC0717o.INITIALIZED && enumC0717o == EnumC0717o.DESTROYED) {
                throw new IllegalStateException(("no event down from " + this.f6056c + " in component " + this.f6057d.get()).toString());
            }
            this.f6056c = enumC0717o;
            if (!this.f6059f && this.f6058e == 0) {
                this.f6059f = true;
                h();
                this.f6059f = false;
                if (this.f6056c == EnumC0717o.DESTROYED) {
                    this.f6055b = new C1529a();
                    return;
                }
                return;
            }
            this.f6060g = true;
        }
    }

    public final void g(EnumC0717o enumC0717o) {
        G5.i.f("state", enumC0717o);
        d("setCurrentState");
        f(enumC0717o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r8.f6060g = false;
        r8.f6062i.a(r8.f6056c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        EnumC0716n enumC0716n;
        InterfaceC0722u interfaceC0722u = (InterfaceC0722u) this.f6057d.get();
        if (interfaceC0722u == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C1529a c1529a = this.f6055b;
            if (c1529a.f12337Q != 0) {
                C1531c c1531c = c1529a.f12334H;
                G5.i.c(c1531c);
                EnumC0717o enumC0717o = ((C0723v) c1531c.f12328L).f6052a;
                C1531c c1531c2 = this.f6055b.f12335L;
                G5.i.c(c1531c2);
                EnumC0717o enumC0717o2 = ((C0723v) c1531c2.f12328L).f6052a;
                if (enumC0717o == enumC0717o2 && this.f6056c == enumC0717o2) {
                    break;
                }
                this.f6060g = false;
                EnumC0717o enumC0717o3 = this.f6056c;
                C1531c c1531c3 = this.f6055b.f12334H;
                G5.i.c(c1531c3);
                int compareTo = enumC0717o3.compareTo(((C0723v) c1531c3.f12328L).f6052a);
                ArrayList arrayList = this.f6061h;
                if (compareTo < 0) {
                    C1529a c1529a2 = this.f6055b;
                    C1530b c1530b = new C1530b(c1529a2.f12335L, c1529a2.f12334H, 1);
                    c1529a2.f12336M.put(c1530b, Boolean.FALSE);
                    while (c1530b.hasNext() && !this.f6060g) {
                        Map.Entry entry = (Map.Entry) c1530b.next();
                        G5.i.e("next()", entry);
                        InterfaceC0721t interfaceC0721t = (InterfaceC0721t) entry.getKey();
                        C0723v c0723v = (C0723v) entry.getValue();
                        while (c0723v.f6052a.compareTo(this.f6056c) > 0 && !this.f6060g && this.f6055b.f12323X.containsKey(interfaceC0721t)) {
                            C0714l c0714l = EnumC0716n.Companion;
                            EnumC0717o enumC0717o4 = c0723v.f6052a;
                            c0714l.getClass();
                            G5.i.f("state", enumC0717o4);
                            int i6 = AbstractC0713k.f6049a[enumC0717o4.ordinal()];
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        enumC0716n = null;
                                    } else {
                                        enumC0716n = EnumC0716n.ON_PAUSE;
                                    }
                                } else {
                                    enumC0716n = EnumC0716n.ON_STOP;
                                }
                            } else {
                                enumC0716n = EnumC0716n.ON_DESTROY;
                            }
                            if (enumC0716n != null) {
                                arrayList.add(enumC0716n.a());
                                c0723v.a(interfaceC0722u, enumC0716n);
                                arrayList.remove(arrayList.size() - 1);
                            } else {
                                throw new IllegalStateException("no event down from " + c0723v.f6052a);
                            }
                        }
                    }
                }
                C1531c c1531c4 = this.f6055b.f12335L;
                if (!this.f6060g && c1531c4 != null && this.f6056c.compareTo(((C0723v) c1531c4.f12328L).f6052a) > 0) {
                    C1529a c1529a3 = this.f6055b;
                    c1529a3.getClass();
                    C1532d c1532d = new C1532d(c1529a3);
                    c1529a3.f12336M.put(c1532d, Boolean.FALSE);
                    while (c1532d.hasNext() && !this.f6060g) {
                        Map.Entry entry2 = (Map.Entry) c1532d.next();
                        InterfaceC0721t interfaceC0721t2 = (InterfaceC0721t) entry2.getKey();
                        C0723v c0723v2 = (C0723v) entry2.getValue();
                        while (c0723v2.f6052a.compareTo(this.f6056c) < 0 && !this.f6060g && this.f6055b.f12323X.containsKey(interfaceC0721t2)) {
                            arrayList.add(c0723v2.f6052a);
                            C0714l c0714l2 = EnumC0716n.Companion;
                            EnumC0717o enumC0717o5 = c0723v2.f6052a;
                            c0714l2.getClass();
                            EnumC0716n a6 = C0714l.a(enumC0717o5);
                            if (a6 != null) {
                                c0723v2.a(interfaceC0722u, a6);
                                arrayList.remove(arrayList.size() - 1);
                            } else {
                                throw new IllegalStateException("no event up from " + c0723v2.f6052a);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
