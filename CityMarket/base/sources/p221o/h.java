package p221o;

import E0.V;
import E0.X;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseInterpolator f33821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X f33822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33823e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33820b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f33824f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<V> f33819a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    public class a extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33825a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33826b = 0;

        public a() {
        }

        @Override // E0.X, E0.W
        public final void b() {
            int i10 = this.f33826b + 1;
            this.f33826b = i10;
            h hVar = h.this;
            if (i10 == hVar.f33819a.size()) {
                X x10 = hVar.f33822d;
                if (x10 != null) {
                    x10.b();
                }
                this.f33826b = 0;
                this.f33825a = false;
                hVar.f33823e = false;
            }
        }

        @Override // E0.X, E0.W
        public final void c() {
            if (this.f33825a) {
                return;
            }
            this.f33825a = true;
            X x10 = h.this.f33822d;
            if (x10 != null) {
                x10.c();
            }
        }
    }

    public final void a() {
        if (this.f33823e) {
            Iterator<V> it = this.f33819a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f33823e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f33823e) {
            return;
        }
        for (V v10 : this.f33819a) {
            long j10 = this.f33820b;
            if (j10 >= 0) {
                v10.c(j10);
            }
            BaseInterpolator baseInterpolator = this.f33821c;
            if (baseInterpolator != null && (view = v10.f1492a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f33822d != null) {
                v10.d(this.f33824f);
            }
            View view2 = v10.f1492a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f33823e = true;
    }
}
