package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class ViewBoundsCheck {

    /* renamed from: a, reason: collision with root package name */
    final Callback f4174a;

    /* renamed from: b, reason: collision with root package name */
    a f4175b = new a();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    interface Callback {
        View a(int i6);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewBounds {
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f4176a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f4177b;

        /* renamed from: c, reason: collision with root package name */
        int f4178c;

        /* renamed from: d, reason: collision with root package name */
        int f4179d;

        /* renamed from: e, reason: collision with root package name */
        int f4180e;

        a() {
        }

        void a(int i6) {
            this.f4176a = i6 | this.f4176a;
        }

        boolean b() {
            int i6 = this.f4176a;
            if ((i6 & 7) != 0 && (i6 & c(this.f4179d, this.f4177b)) == 0) {
                return false;
            }
            int i7 = this.f4176a;
            if ((i7 & 112) != 0 && (i7 & (c(this.f4179d, this.f4178c) << 4)) == 0) {
                return false;
            }
            int i8 = this.f4176a;
            if ((i8 & 1792) != 0 && (i8 & (c(this.f4180e, this.f4177b) << 8)) == 0) {
                return false;
            }
            int i9 = this.f4176a;
            if ((i9 & 28672) != 0 && (i9 & (c(this.f4180e, this.f4178c) << 12)) == 0) {
                return false;
            }
            return true;
        }

        int c(int i6, int i7) {
            if (i6 > i7) {
                return 1;
            }
            if (i6 == i7) {
                return 2;
            }
            return 4;
        }

        void d() {
            this.f4176a = 0;
        }

        void e(int i6, int i7, int i8, int i9) {
            this.f4177b = i6;
            this.f4178c = i7;
            this.f4179d = i8;
            this.f4180e = i9;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBoundsCheck(Callback callback) {
        this.f4174a = callback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(int i6, int i7, int i8, int i9) {
        int i10;
        int c7 = this.f4174a.c();
        int d6 = this.f4174a.d();
        if (i7 > i6) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        View view = null;
        while (i6 != i7) {
            View a7 = this.f4174a.a(i6);
            this.f4175b.e(c7, d6, this.f4174a.b(a7), this.f4174a.e(a7));
            if (i8 != 0) {
                this.f4175b.d();
                this.f4175b.a(i8);
                if (this.f4175b.b()) {
                    return a7;
                }
            }
            if (i9 != 0) {
                this.f4175b.d();
                this.f4175b.a(i9);
                if (this.f4175b.b()) {
                    view = a7;
                }
            }
            i6 += i10;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view, int i6) {
        this.f4175b.e(this.f4174a.c(), this.f4174a.d(), this.f4174a.b(view), this.f4174a.e(view));
        if (i6 != 0) {
            this.f4175b.d();
            this.f4175b.a(i6);
            return this.f4175b.b();
        }
        return false;
    }
}
