package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class a implements q.a {

    /* renamed from: a, reason: collision with root package name */
    private androidx.core.util.e f4253a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f4254b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f4255c;

    /* renamed from: d, reason: collision with root package name */
    final InterfaceC0069a f4256d;

    /* renamed from: e, reason: collision with root package name */
    Runnable f4257e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f4258f;

    /* renamed from: g, reason: collision with root package name */
    final q f4259g;

    /* renamed from: h, reason: collision with root package name */
    private int f4260h;

    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0069a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(int i10, int i11, Object obj);

        void d(b bVar);

        RecyclerView.d0 e(int i10);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        int f4261a;

        /* renamed from: b, reason: collision with root package name */
        int f4262b;

        /* renamed from: c, reason: collision with root package name */
        Object f4263c;

        /* renamed from: d, reason: collision with root package name */
        int f4264d;

        b(int i10, int i11, int i12, Object obj) {
            this.f4261a = i10;
            this.f4262b = i11;
            this.f4264d = i12;
            this.f4263c = obj;
        }

        String a() {
            int i10 = this.f4261a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f4261a;
            if (i10 != bVar.f4261a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f4264d - this.f4262b) == 1 && this.f4264d == bVar.f4262b && this.f4262b == bVar.f4264d) {
                return true;
            }
            if (this.f4264d != bVar.f4264d || this.f4262b != bVar.f4262b) {
                return false;
            }
            Object obj2 = this.f4263c;
            Object obj3 = bVar.f4263c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f4261a * 31) + this.f4262b) * 31) + this.f4264d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f4262b + "c:" + this.f4264d + ",p:" + this.f4263c + "]";
        }
    }

    a(InterfaceC0069a interfaceC0069a) {
        this(interfaceC0069a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        char c10;
        int i10 = bVar.f4262b;
        int i11 = bVar.f4264d + i10;
        char c11 = 65535;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f4256d.e(i12) != null || h(i12)) {
                if (c11 == 0) {
                    k(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 1;
            } else {
                if (c11 == 1) {
                    v(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            c11 = c10;
        }
        if (i13 != bVar.f4264d) {
            a(bVar);
            bVar = b(2, i10, i13, null);
        }
        if (c11 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f4262b;
        int i11 = bVar.f4264d + i10;
        int i12 = i10;
        char c10 = 65535;
        int i13 = 0;
        while (i10 < i11) {
            if (this.f4256d.e(i10) != null || h(i10)) {
                if (c10 == 0) {
                    k(b(4, i12, i13, bVar.f4263c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 1;
            } else {
                if (c10 == 1) {
                    v(b(4, i12, i13, bVar.f4263c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 0;
            }
            i13++;
            i10++;
        }
        if (i13 != bVar.f4264d) {
            Object obj = bVar.f4263c;
            a(bVar);
            bVar = b(4, i12, i13, obj);
        }
        if (c10 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f4255c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f4255c.get(i11);
            int i12 = bVar.f4261a;
            if (i12 == 8) {
                if (n(bVar.f4264d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f4262b;
                int i14 = bVar.f4264d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f4261a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int z10 = z(bVar.f4262b, i11);
        int i12 = bVar.f4262b;
        int i13 = bVar.f4261a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f4264d; i15++) {
            int z11 = z(bVar.f4262b + (i10 * i15), bVar.f4261a);
            int i16 = bVar.f4261a;
            if (i16 == 2 ? z11 != z10 : !(i16 == 4 && z11 == z10 + 1)) {
                b b10 = b(i16, z10, i14, bVar.f4263c);
                l(b10, i12);
                a(b10);
                if (bVar.f4261a == 4) {
                    i12 += i14;
                }
                z10 = z11;
                i14 = 1;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f4263c;
        a(bVar);
        if (i14 > 0) {
            b b11 = b(bVar.f4261a, z10, i14, obj);
            l(b11, i12);
            a(b11);
        }
    }

    private void v(b bVar) {
        this.f4255c.add(bVar);
        int i10 = bVar.f4261a;
        if (i10 == 1) {
            this.f4256d.g(bVar.f4262b, bVar.f4264d);
            return;
        }
        if (i10 == 2) {
            this.f4256d.f(bVar.f4262b, bVar.f4264d);
            return;
        }
        if (i10 == 4) {
            this.f4256d.c(bVar.f4262b, bVar.f4264d, bVar.f4263c);
        } else {
            if (i10 == 8) {
                this.f4256d.a(bVar.f4262b, bVar.f4264d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        for (int size = this.f4255c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f4255c.get(size);
            int i18 = bVar.f4261a;
            if (i18 == 8) {
                int i19 = bVar.f4262b;
                int i20 = bVar.f4264d;
                if (i19 < i20) {
                    i14 = i19;
                    i13 = i20;
                } else {
                    i13 = i19;
                    i14 = i20;
                }
                if (i10 < i14 || i10 > i13) {
                    if (i10 < i19) {
                        if (i11 == 1) {
                            bVar.f4262b = i19 + 1;
                            i15 = i20 + 1;
                        } else if (i11 == 2) {
                            bVar.f4262b = i19 - 1;
                            i15 = i20 - 1;
                        }
                        bVar.f4264d = i15;
                    }
                } else if (i14 == i19) {
                    if (i11 == 1) {
                        i17 = i20 + 1;
                    } else {
                        if (i11 == 2) {
                            i17 = i20 - 1;
                        }
                        i10++;
                    }
                    bVar.f4264d = i17;
                    i10++;
                } else {
                    if (i11 == 1) {
                        i16 = i19 + 1;
                    } else {
                        if (i11 == 2) {
                            i16 = i19 - 1;
                        }
                        i10--;
                    }
                    bVar.f4262b = i16;
                    i10--;
                }
            } else {
                int i21 = bVar.f4262b;
                if (i21 > i10) {
                    if (i11 == 1) {
                        i12 = i21 + 1;
                    } else if (i11 == 2) {
                        i12 = i21 - 1;
                    }
                    bVar.f4262b = i12;
                } else if (i18 == 1) {
                    i10 -= bVar.f4264d;
                } else if (i18 == 2) {
                    i10 += bVar.f4264d;
                }
            }
        }
        for (int size2 = this.f4255c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f4255c.get(size2);
            if (bVar2.f4261a == 8) {
                int i22 = bVar2.f4264d;
                if (i22 != bVar2.f4262b && i22 >= 0) {
                }
                this.f4255c.remove(size2);
                a(bVar2);
            } else {
                if (bVar2.f4264d > 0) {
                }
                this.f4255c.remove(size2);
                a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.q.a
    public void a(b bVar) {
        if (this.f4258f) {
            return;
        }
        bVar.f4263c = null;
        this.f4253a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.q.a
    public b b(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f4253a.b();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f4261a = i10;
        bVar.f4262b = i11;
        bVar.f4264d = i12;
        bVar.f4263c = obj;
        return bVar;
    }

    public int e(int i10) {
        int size = this.f4254b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f4254b.get(i11);
            int i12 = bVar.f4261a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f4262b;
                    if (i13 <= i10) {
                        int i14 = bVar.f4264d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f4262b;
                    if (i15 == i10) {
                        i10 = bVar.f4264d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f4264d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f4262b <= i10) {
                i10 += bVar.f4264d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f4255c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4256d.d((b) this.f4255c.get(i10));
        }
        x(this.f4255c);
        this.f4260h = 0;
    }

    void j() {
        i();
        int size = this.f4254b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f4254b.get(i10);
            int i11 = bVar.f4261a;
            if (i11 == 1) {
                this.f4256d.d(bVar);
                this.f4256d.g(bVar.f4262b, bVar.f4264d);
            } else if (i11 == 2) {
                this.f4256d.d(bVar);
                this.f4256d.h(bVar.f4262b, bVar.f4264d);
            } else if (i11 == 4) {
                this.f4256d.d(bVar);
                this.f4256d.c(bVar.f4262b, bVar.f4264d, bVar.f4263c);
            } else if (i11 == 8) {
                this.f4256d.d(bVar);
                this.f4256d.a(bVar.f4262b, bVar.f4264d);
            }
            Runnable runnable = this.f4257e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f4254b);
        this.f4260h = 0;
    }

    void l(b bVar, int i10) {
        this.f4256d.b(bVar);
        int i11 = bVar.f4261a;
        if (i11 == 2) {
            this.f4256d.h(i10, bVar.f4264d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f4256d.c(i10, bVar.f4264d, bVar.f4263c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f4255c.size();
        while (i11 < size) {
            b bVar = (b) this.f4255c.get(i11);
            int i12 = bVar.f4261a;
            if (i12 == 8) {
                int i13 = bVar.f4262b;
                if (i13 == i10) {
                    i10 = bVar.f4264d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f4264d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f4262b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f4264d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f4264d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (i10 & this.f4260h) != 0;
    }

    boolean p() {
        return this.f4254b.size() > 0;
    }

    boolean q() {
        return (this.f4255c.isEmpty() || this.f4254b.isEmpty()) ? false : true;
    }

    boolean r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f4254b.add(b(4, i10, i11, obj));
        this.f4260h |= 4;
        return this.f4254b.size() == 1;
    }

    boolean s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f4254b.add(b(1, i10, i11, null));
        this.f4260h |= 1;
        return this.f4254b.size() == 1;
    }

    boolean t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f4254b.add(b(8, i10, i11, null));
        this.f4260h |= 8;
        return this.f4254b.size() == 1;
    }

    boolean u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f4254b.add(b(2, i10, i11, null));
        this.f4260h |= 2;
        return this.f4254b.size() == 1;
    }

    void w() {
        this.f4259g.b(this.f4254b);
        int size = this.f4254b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f4254b.get(i10);
            int i11 = bVar.f4261a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f4257e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f4254b.clear();
    }

    void x(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((b) list.get(i10));
        }
        list.clear();
    }

    void y() {
        x(this.f4254b);
        x(this.f4255c);
        this.f4260h = 0;
    }

    a(InterfaceC0069a interfaceC0069a, boolean z10) {
        this.f4253a = new androidx.core.util.f(30);
        this.f4254b = new ArrayList();
        this.f4255c = new ArrayList();
        this.f4260h = 0;
        this.f4256d = interfaceC0069a;
        this.f4258f = z10;
        this.f4259g = new q(this);
    }
}
