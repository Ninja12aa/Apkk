package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.u;
import androidx.core.view.v;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f904c;

    /* renamed from: d, reason: collision with root package name */
    ViewPropertyAnimatorListener f905d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f906e;

    /* renamed from: b, reason: collision with root package name */
    private long f903b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final v f907f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList f902a = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends v {

        /* renamed from: a, reason: collision with root package name */
        private boolean f908a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f909b = 0;

        a() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            int i6 = this.f909b + 1;
            this.f909b = i6;
            if (i6 == f.this.f902a.size()) {
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = f.this.f905d;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.v, androidx.core.view.ViewPropertyAnimatorListener
        public void c(View view) {
            if (!this.f908a) {
                this.f908a = true;
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = f.this.f905d;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.c(null);
                }
            }
        }

        void d() {
            this.f909b = 0;
            this.f908a = false;
            f.this.b();
        }
    }

    public void a() {
        if (!this.f906e) {
            return;
        }
        ArrayList arrayList = this.f902a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((u) obj).c();
        }
        this.f906e = false;
    }

    void b() {
        this.f906e = false;
    }

    public f c(u uVar) {
        if (!this.f906e) {
            this.f902a.add(uVar);
        }
        return this;
    }

    public f d(u uVar, u uVar2) {
        this.f902a.add(uVar);
        uVar2.i(uVar.d());
        this.f902a.add(uVar2);
        return this;
    }

    public f e(long j6) {
        if (!this.f906e) {
            this.f903b = j6;
        }
        return this;
    }

    public f f(Interpolator interpolator) {
        if (!this.f906e) {
            this.f904c = interpolator;
        }
        return this;
    }

    public f g(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.f906e) {
            this.f905d = viewPropertyAnimatorListener;
        }
        return this;
    }

    public void h() {
        if (this.f906e) {
            return;
        }
        ArrayList arrayList = this.f902a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            u uVar = (u) obj;
            long j6 = this.f903b;
            if (j6 >= 0) {
                uVar.e(j6);
            }
            Interpolator interpolator = this.f904c;
            if (interpolator != null) {
                uVar.f(interpolator);
            }
            if (this.f905d != null) {
                uVar.g(this.f907f);
            }
            uVar.k();
        }
        this.f906e = true;
    }
}
