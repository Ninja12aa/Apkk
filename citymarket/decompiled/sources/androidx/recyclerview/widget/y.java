package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes.dex */
class y {

    /* renamed from: a, reason: collision with root package name */
    final b f4437a;

    /* renamed from: b, reason: collision with root package name */
    a f4438b = new a();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f4439a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f4440b;

        /* renamed from: c, reason: collision with root package name */
        int f4441c;

        /* renamed from: d, reason: collision with root package name */
        int f4442d;

        /* renamed from: e, reason: collision with root package name */
        int f4443e;

        a() {
        }

        void a(int i10) {
            this.f4439a = i10 | this.f4439a;
        }

        boolean b() {
            int i10 = this.f4439a;
            if ((i10 & 7) != 0 && (i10 & c(this.f4442d, this.f4440b)) == 0) {
                return false;
            }
            int i11 = this.f4439a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f4442d, this.f4441c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f4439a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f4443e, this.f4440b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f4439a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f4443e, this.f4441c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f4439a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f4440b = i10;
            this.f4441c = i11;
            this.f4442d = i12;
            this.f4443e = i13;
        }
    }

    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    y(b bVar) {
        this.f4437a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int c10 = this.f4437a.c();
        int d10 = this.f4437a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View a10 = this.f4437a.a(i10);
            this.f4438b.e(c10, d10, this.f4437a.b(a10), this.f4437a.e(a10));
            if (i12 != 0) {
                this.f4438b.d();
                this.f4438b.a(i12);
                if (this.f4438b.b()) {
                    return a10;
                }
            }
            if (i13 != 0) {
                this.f4438b.d();
                this.f4438b.a(i13);
                if (this.f4438b.b()) {
                    view = a10;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f4438b.e(this.f4437a.c(), this.f4437a.d(), this.f4437a.b(view), this.f4437a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f4438b.d();
        this.f4438b.a(i10);
        return this.f4438b.b();
    }
}
