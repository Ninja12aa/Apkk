package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.q0;
import androidx.core.view.r0;
import androidx.core.view.s0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f1274c;

    /* renamed from: d, reason: collision with root package name */
    r0 f1275d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1276e;

    /* renamed from: b, reason: collision with root package name */
    private long f1273b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final s0 f1277f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList f1272a = new ArrayList();

    class a extends s0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1278a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f1279b = 0;

        a() {
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            int i10 = this.f1279b + 1;
            this.f1279b = i10;
            if (i10 == h.this.f1272a.size()) {
                r0 r0Var = h.this.f1275d;
                if (r0Var != null) {
                    r0Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.s0, androidx.core.view.r0
        public void c(View view) {
            if (this.f1278a) {
                return;
            }
            this.f1278a = true;
            r0 r0Var = h.this.f1275d;
            if (r0Var != null) {
                r0Var.c(null);
            }
        }

        void d() {
            this.f1279b = 0;
            this.f1278a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f1276e) {
            Iterator it = this.f1272a.iterator();
            while (it.hasNext()) {
                ((q0) it.next()).c();
            }
            this.f1276e = false;
        }
    }

    void b() {
        this.f1276e = false;
    }

    public h c(q0 q0Var) {
        if (!this.f1276e) {
            this.f1272a.add(q0Var);
        }
        return this;
    }

    public h d(q0 q0Var, q0 q0Var2) {
        this.f1272a.add(q0Var);
        q0Var2.j(q0Var.d());
        this.f1272a.add(q0Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f1276e) {
            this.f1273b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1276e) {
            this.f1274c = interpolator;
        }
        return this;
    }

    public h g(r0 r0Var) {
        if (!this.f1276e) {
            this.f1275d = r0Var;
        }
        return this;
    }

    public void h() {
        if (this.f1276e) {
            return;
        }
        Iterator it = this.f1272a.iterator();
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            long j10 = this.f1273b;
            if (j10 >= 0) {
                q0Var.f(j10);
            }
            Interpolator interpolator = this.f1274c;
            if (interpolator != null) {
                q0Var.g(interpolator);
            }
            if (this.f1275d != null) {
                q0Var.h(this.f1277f);
            }
            q0Var.l();
        }
        this.f1276e = true;
    }
}
