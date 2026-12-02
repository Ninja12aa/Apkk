package androidx.recyclerview.widget;

import androidx.core.util.Pools$Pool;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdapterHelper implements OpReorderer.Callback {

    /* renamed from: a, reason: collision with root package name */
    private Pools$Pool f3929a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f3930b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f3931c;

    /* renamed from: d, reason: collision with root package name */
    final Callback f3932d;

    /* renamed from: e, reason: collision with root package name */
    Runnable f3933e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f3934f;

    /* renamed from: g, reason: collision with root package name */
    final OpReorderer f3935g;

    /* renamed from: h, reason: collision with root package name */
    private int f3936h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback {
        void a(int i6, int i7);

        void b(a aVar);

        void c(int i6, int i7, Object obj);

        void d(a aVar);

        RecyclerView.u e(int i6);

        void f(int i6, int i7);

        void g(int i6, int i7);

        void h(int i6, int i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f3937a;

        /* renamed from: b, reason: collision with root package name */
        int f3938b;

        /* renamed from: c, reason: collision with root package name */
        Object f3939c;

        /* renamed from: d, reason: collision with root package name */
        int f3940d;

        a(int i6, int i7, int i8, Object obj) {
            this.f3937a = i6;
            this.f3938b = i7;
            this.f3940d = i8;
            this.f3939c = obj;
        }

        String a() {
            int i6 = this.f3937a;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 != 8) {
                            return "??";
                        }
                        return "mv";
                    }
                    return "up";
                }
                return "rm";
            }
            return "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            int i6 = this.f3937a;
            if (i6 != aVar.f3937a) {
                return false;
            }
            if (i6 == 8 && Math.abs(this.f3940d - this.f3938b) == 1 && this.f3940d == aVar.f3938b && this.f3938b == aVar.f3940d) {
                return true;
            }
            if (this.f3940d != aVar.f3940d || this.f3938b != aVar.f3938b) {
                return false;
            }
            Object obj2 = this.f3939c;
            if (obj2 != null) {
                if (!obj2.equals(aVar.f3939c)) {
                    return false;
                }
            } else if (aVar.f3939c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3937a * 31) + this.f3938b) * 31) + this.f3940d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f3938b + "c:" + this.f3940d + ",p:" + this.f3939c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdapterHelper(Callback callback) {
        this(callback, false);
    }

    private void c(a aVar) {
        v(aVar);
    }

    private void d(a aVar) {
        v(aVar);
    }

    private void f(a aVar) {
        boolean z6;
        char c7;
        int i6 = aVar.f3938b;
        int i7 = aVar.f3940d + i6;
        char c8 = 65535;
        int i8 = i6;
        int i9 = 0;
        while (i8 < i7) {
            if (this.f3932d.e(i8) == null && !h(i8)) {
                if (c8 == 1) {
                    v(b(2, i6, i9, null));
                    z6 = true;
                } else {
                    z6 = false;
                }
                c7 = 0;
            } else {
                if (c8 == 0) {
                    k(b(2, i6, i9, null));
                    z6 = true;
                } else {
                    z6 = false;
                }
                c7 = 1;
            }
            if (z6) {
                i8 -= i9;
                i7 -= i9;
                i9 = 1;
            } else {
                i9++;
            }
            i8++;
            c8 = c7;
        }
        if (i9 != aVar.f3940d) {
            a(aVar);
            aVar = b(2, i6, i9, null);
        }
        if (c8 == 0) {
            k(aVar);
        } else {
            v(aVar);
        }
    }

    private void g(a aVar) {
        int i6 = aVar.f3938b;
        int i7 = aVar.f3940d + i6;
        int i8 = 0;
        boolean z6 = -1;
        int i9 = i6;
        while (i6 < i7) {
            if (this.f3932d.e(i6) == null && !h(i6)) {
                if (z6) {
                    v(b(4, i9, i8, aVar.f3939c));
                    i9 = i6;
                    i8 = 0;
                }
                z6 = false;
            } else {
                if (!z6) {
                    k(b(4, i9, i8, aVar.f3939c));
                    i9 = i6;
                    i8 = 0;
                }
                z6 = true;
            }
            i8++;
            i6++;
        }
        if (i8 != aVar.f3940d) {
            Object obj = aVar.f3939c;
            a(aVar);
            aVar = b(4, i9, i8, obj);
        }
        if (!z6) {
            k(aVar);
        } else {
            v(aVar);
        }
    }

    private boolean h(int i6) {
        int size = this.f3931c.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) this.f3931c.get(i7);
            int i8 = aVar.f3937a;
            if (i8 == 8) {
                if (n(aVar.f3940d, i7 + 1) == i6) {
                    return true;
                }
            } else if (i8 == 1) {
                int i9 = aVar.f3938b;
                int i10 = aVar.f3940d + i9;
                while (i9 < i10) {
                    if (n(i9, i7 + 1) == i6) {
                        return true;
                    }
                    i9++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(a aVar) {
        int i6;
        int i7 = aVar.f3937a;
        if (i7 != 1 && i7 != 8) {
            int z6 = z(aVar.f3938b, i7);
            int i8 = aVar.f3938b;
            int i9 = aVar.f3937a;
            if (i9 != 2) {
                if (i9 == 4) {
                    i6 = 1;
                } else {
                    throw new IllegalArgumentException("op should be remove or update." + aVar);
                }
            } else {
                i6 = 0;
            }
            int i10 = 1;
            for (int i11 = 1; i11 < aVar.f3940d; i11++) {
                int z7 = z(aVar.f3938b + (i6 * i11), aVar.f3937a);
                int i12 = aVar.f3937a;
                if (i12 == 2 ? z7 == z6 : !(i12 != 4 || z7 != z6 + 1)) {
                    i10++;
                } else {
                    a b7 = b(i12, z6, i10, aVar.f3939c);
                    l(b7, i8);
                    a(b7);
                    if (aVar.f3937a == 4) {
                        i8 += i10;
                    }
                    i10 = 1;
                    z6 = z7;
                }
            }
            Object obj = aVar.f3939c;
            a(aVar);
            if (i10 > 0) {
                a b8 = b(aVar.f3937a, z6, i10, obj);
                l(b8, i8);
                a(b8);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    private void v(a aVar) {
        this.f3931c.add(aVar);
        int i6 = aVar.f3937a;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 4) {
                    if (i6 == 8) {
                        this.f3932d.a(aVar.f3938b, aVar.f3940d);
                        return;
                    }
                    throw new IllegalArgumentException("Unknown update op type for " + aVar);
                }
                this.f3932d.c(aVar.f3938b, aVar.f3940d, aVar.f3939c);
                return;
            }
            this.f3932d.f(aVar.f3938b, aVar.f3940d);
            return;
        }
        this.f3932d.g(aVar.f3938b, aVar.f3940d);
    }

    private int z(int i6, int i7) {
        int i8;
        int i9;
        for (int size = this.f3931c.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f3931c.get(size);
            int i10 = aVar.f3937a;
            if (i10 == 8) {
                int i11 = aVar.f3938b;
                int i12 = aVar.f3940d;
                if (i11 < i12) {
                    i9 = i11;
                    i8 = i12;
                } else {
                    i8 = i11;
                    i9 = i12;
                }
                if (i6 >= i9 && i6 <= i8) {
                    if (i9 == i11) {
                        if (i7 == 1) {
                            aVar.f3940d = i12 + 1;
                        } else if (i7 == 2) {
                            aVar.f3940d = i12 - 1;
                        }
                        i6++;
                    } else {
                        if (i7 == 1) {
                            aVar.f3938b = i11 + 1;
                        } else if (i7 == 2) {
                            aVar.f3938b = i11 - 1;
                        }
                        i6--;
                    }
                } else if (i6 < i11) {
                    if (i7 == 1) {
                        aVar.f3938b = i11 + 1;
                        aVar.f3940d = i12 + 1;
                    } else if (i7 == 2) {
                        aVar.f3938b = i11 - 1;
                        aVar.f3940d = i12 - 1;
                    }
                }
            } else {
                int i13 = aVar.f3938b;
                if (i13 <= i6) {
                    if (i10 == 1) {
                        i6 -= aVar.f3940d;
                    } else if (i10 == 2) {
                        i6 += aVar.f3940d;
                    }
                } else if (i7 == 1) {
                    aVar.f3938b = i13 + 1;
                } else if (i7 == 2) {
                    aVar.f3938b = i13 - 1;
                }
            }
        }
        for (int size2 = this.f3931c.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) this.f3931c.get(size2);
            if (aVar2.f3937a == 8) {
                int i14 = aVar2.f3940d;
                if (i14 == aVar2.f3938b || i14 < 0) {
                    this.f3931c.remove(size2);
                    a(aVar2);
                }
            } else if (aVar2.f3940d <= 0) {
                this.f3931c.remove(size2);
                a(aVar2);
            }
        }
        return i6;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public void a(a aVar) {
        if (!this.f3934f) {
            aVar.f3939c = null;
            this.f3929a.a(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public a b(int i6, int i7, int i8, Object obj) {
        a aVar = (a) this.f3929a.b();
        if (aVar == null) {
            return new a(i6, i7, i8, obj);
        }
        aVar.f3937a = i6;
        aVar.f3938b = i7;
        aVar.f3940d = i8;
        aVar.f3939c = obj;
        return aVar;
    }

    public int e(int i6) {
        int size = this.f3930b.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) this.f3930b.get(i7);
            int i8 = aVar.f3937a;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 8) {
                        int i9 = aVar.f3938b;
                        if (i9 == i6) {
                            i6 = aVar.f3940d;
                        } else {
                            if (i9 < i6) {
                                i6--;
                            }
                            if (aVar.f3940d <= i6) {
                                i6++;
                            }
                        }
                    }
                } else {
                    int i10 = aVar.f3938b;
                    if (i10 <= i6) {
                        int i11 = aVar.f3940d;
                        if (i10 + i11 > i6) {
                            return -1;
                        }
                        i6 -= i11;
                    } else {
                        continue;
                    }
                }
            } else if (aVar.f3938b <= i6) {
                i6 += aVar.f3940d;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        int size = this.f3931c.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f3932d.d((a) this.f3931c.get(i6));
        }
        x(this.f3931c);
        this.f3936h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f3930b.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) this.f3930b.get(i6);
            int i7 = aVar.f3937a;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 4) {
                        if (i7 == 8) {
                            this.f3932d.d(aVar);
                            this.f3932d.a(aVar.f3938b, aVar.f3940d);
                        }
                    } else {
                        this.f3932d.d(aVar);
                        this.f3932d.c(aVar.f3938b, aVar.f3940d, aVar.f3939c);
                    }
                } else {
                    this.f3932d.d(aVar);
                    this.f3932d.h(aVar.f3938b, aVar.f3940d);
                }
            } else {
                this.f3932d.d(aVar);
                this.f3932d.g(aVar.f3938b, aVar.f3940d);
            }
            Runnable runnable = this.f3933e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f3930b);
        this.f3936h = 0;
    }

    void l(a aVar, int i6) {
        this.f3932d.b(aVar);
        int i7 = aVar.f3937a;
        if (i7 != 2) {
            if (i7 == 4) {
                this.f3932d.c(i6, aVar.f3940d, aVar.f3939c);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        this.f3932d.h(i6, aVar.f3940d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(int i6) {
        return n(i6, 0);
    }

    int n(int i6, int i7) {
        int size = this.f3931c.size();
        while (i7 < size) {
            a aVar = (a) this.f3931c.get(i7);
            int i8 = aVar.f3937a;
            if (i8 == 8) {
                int i9 = aVar.f3938b;
                if (i9 == i6) {
                    i6 = aVar.f3940d;
                } else {
                    if (i9 < i6) {
                        i6--;
                    }
                    if (aVar.f3940d <= i6) {
                        i6++;
                    }
                }
            } else {
                int i10 = aVar.f3938b;
                if (i10 > i6) {
                    continue;
                } else if (i8 == 2) {
                    int i11 = aVar.f3940d;
                    if (i6 < i10 + i11) {
                        return -1;
                    }
                    i6 -= i11;
                } else if (i8 == 1) {
                    i6 += aVar.f3940d;
                }
            }
            i7++;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o(int i6) {
        if ((i6 & this.f3936h) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        if (this.f3930b.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        if (!this.f3931c.isEmpty() && !this.f3930b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i6, int i7, Object obj) {
        if (i7 < 1) {
            return false;
        }
        this.f3930b.add(b(4, i6, i7, obj));
        this.f3936h |= 4;
        if (this.f3930b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s(int i6, int i7) {
        if (i7 < 1) {
            return false;
        }
        this.f3930b.add(b(1, i6, i7, null));
        this.f3936h |= 1;
        if (this.f3930b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(int i6, int i7, int i8) {
        if (i6 == i7) {
            return false;
        }
        if (i8 == 1) {
            this.f3930b.add(b(8, i6, i7, null));
            this.f3936h |= 8;
            if (this.f3930b.size() != 1) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean u(int i6, int i7) {
        if (i7 < 1) {
            return false;
        }
        this.f3930b.add(b(2, i6, i7, null));
        this.f3936h |= 2;
        if (this.f3930b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f3935g.b(this.f3930b);
        int size = this.f3930b.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) this.f3930b.get(i6);
            int i7 = aVar.f3937a;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 4) {
                        if (i7 == 8) {
                            d(aVar);
                        }
                    } else {
                        g(aVar);
                    }
                } else {
                    f(aVar);
                }
            } else {
                c(aVar);
            }
            Runnable runnable = this.f3933e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3930b.clear();
    }

    void x(List list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            a((a) list.get(i6));
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        x(this.f3930b);
        x(this.f3931c);
        this.f3936h = 0;
    }

    AdapterHelper(Callback callback, boolean z6) {
        this.f3929a = new androidx.core.util.d(30);
        this.f3930b = new ArrayList();
        this.f3931c = new ArrayList();
        this.f3936h = 0;
        this.f3932d = callback;
        this.f3934f = z6;
        this.f3935g = new OpReorderer(this);
    }
}
