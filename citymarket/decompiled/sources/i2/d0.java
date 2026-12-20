package i2;

import android.R;
import android.app.Activity;
import android.view.View;
import com.genexus.android.core.activities.ActivityHelper;
import com.google.android.material.snackbar.Snackbar;
import i2.d0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f28978a;

    /* renamed from: b, reason: collision with root package name */
    private final c f28979b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f28980c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f28981d;

    class a extends Snackbar.Callback {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar snackbar, int i10) {
            super.onDismissed(snackbar, i10);
            synchronized (d0.this.f28980c) {
                d0.this.f28980c.notify();
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Activity f28983a;

        /* renamed from: b, reason: collision with root package name */
        private final c f28984b = new c(null);

        /* renamed from: c, reason: collision with root package name */
        private boolean f28985c;

        public b(Activity activity) {
            this.f28983a = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean e(d0 d0Var, int i10, String[] strArr, int[] iArr) {
            if (this.f28984b.f28992g != i10) {
                return false;
            }
            d0Var.i(i10, strArr, iArr);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object f(final d0 d0Var) {
            if (!(d0Var.f28978a instanceof com.genexus.android.core.activities.z)) {
                throw new IllegalStateException("attachToActivityController() failed because Activity is not an instance of IGxBaseActivity.");
            }
            com.genexus.android.core.activities.b n10 = ((com.genexus.android.core.activities.z) d0Var.f28978a).n();
            n10.W(new d3.k() { // from class: i2.f0
                @Override // d3.k
                public final boolean j(int i10, String[] strArr, int[] iArr) {
                    boolean e10;
                    e10 = d0.b.this.e(d0Var, i10, strArr, iArr);
                    return e10;
                }
            });
            if (!this.f28984b.f28990e.booleanValue()) {
                return null;
            }
            n10.U(new b5.a() { // from class: i2.g0
            });
            return null;
        }

        public b c() {
            if (this.f28985c) {
                throw new IllegalStateException("attachToActivityController() cannot be called on this Builder -- modifications are not allowed.");
            }
            this.f28984b.f28995j = new x3.b() { // from class: i2.e0
                @Override // x3.b
                public final Object a(Object obj) {
                    Object f10;
                    f10 = d0.b.this.f((d0) obj);
                    return f10;
                }
            };
            return this;
        }

        public d0 d() {
            if (this.f28984b.f28993h == null) {
                throw new IllegalStateException("'onSuccess' runnable is mandatory to complete this action.");
            }
            a aVar = null;
            if (this.f28984b.f28990e == null) {
                c cVar = this.f28984b;
                if (u3.g0.f34456a.p()) {
                    throw null;
                }
                cVar.f28990e = false;
            }
            if (this.f28984b.f28990e.booleanValue()) {
                c cVar2 = this.f28984b;
                u3.g0.f34456a.u();
                c.p(cVar2, null);
            }
            return new d0(this.f28983a, this.f28984b, aVar);
        }

        public b g() {
            this.f28985c = true;
            return this;
        }

        public b h(Runnable runnable) {
            return i(x3.t.a(runnable));
        }

        public b i(x3.s sVar) {
            if (this.f28985c) {
                throw new IllegalStateException("onFailure() cannot be called on this Builder -- modifications are not allowed.");
            }
            this.f28984b.f28994i = sVar;
            return this;
        }

        public b j(x3.b bVar) {
            if (this.f28985c) {
                throw new IllegalStateException("onPermissionRequested() cannot be called on this Builder -- modifications are not allowed.");
            }
            this.f28984b.f28995j = bVar;
            return this;
        }

        public b k(Runnable runnable) {
            return l(x3.t.a(runnable));
        }

        public b l(x3.s sVar) {
            this.f28984b.f28993h = sVar;
            return this;
        }

        public b m(String[] strArr) {
            if (strArr != null) {
                this.f28984b.f28987b.addAll(Arrays.asList(strArr));
            }
            return this;
        }

        public b n(String str) {
            this.f28984b.f28986a.add(str);
            return this;
        }

        public b o(String[] strArr) {
            if (strArr != null) {
                this.f28984b.f28986a.addAll(Arrays.asList(strArr));
            }
            return this;
        }

        public b p(boolean z10) {
            if (this.f28985c) {
                throw new IllegalStateException("setBlockThread() cannot be called on this Builder -- modifications are not allowed.");
            }
            this.f28984b.f28989d = z10;
            return this;
        }

        public b q(String str) {
            this.f28984b.f28988c = str;
            return this;
        }

        public b r(int i10) {
            this.f28984b.f28992g = i10;
            return this;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final Set f28986a;

        /* renamed from: b, reason: collision with root package name */
        private Set f28987b;

        /* renamed from: c, reason: collision with root package name */
        private String f28988c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f28989d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f28990e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f28991f;

        /* renamed from: g, reason: collision with root package name */
        private int f28992g;

        /* renamed from: h, reason: collision with root package name */
        private x3.s f28993h;

        /* renamed from: i, reason: collision with root package name */
        private x3.s f28994i;

        /* renamed from: j, reason: collision with root package name */
        private x3.b f28995j;

        private c() {
            Comparator comparator = String.CASE_INSENSITIVE_ORDER;
            this.f28986a = new TreeSet(comparator);
            this.f28987b = new TreeSet(comparator);
            this.f28989d = false;
            this.f28990e = null;
            this.f28991f = false;
            this.f28992g = 20;
        }

        static /* synthetic */ a5.a o(c cVar) {
            cVar.getClass();
            return null;
        }

        static /* synthetic */ a5.a p(c cVar, a5.a aVar) {
            cVar.getClass();
            return aVar;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private d0(Activity activity, c cVar) {
        this.f28978a = activity;
        this.f28979b = cVar;
        this.f28980c = new Object();
    }

    private boolean d(String[] strArr) {
        u3.g0.f34456a.u();
        return true;
    }

    private Object e(boolean z10) {
        x3.s sVar;
        if (!z10 && !this.f28979b.f28986a.containsAll(this.f28979b.f28987b)) {
            z10 = u3.g0.f34478w.e(x3.v.f(this.f28979b.f28986a));
        }
        if (z10) {
            if (this.f28979b.f28993h == null) {
                return null;
            }
            sVar = this.f28979b.f28993h;
        } else {
            if (this.f28979b.f28994i == null) {
                return null;
            }
            sVar = this.f28979b.f28994i;
        }
        return sVar.run();
    }

    private Object f(Object obj) {
        if (!this.f28979b.f28989d) {
            return obj;
        }
        if (u3.g0.f34458c.l()) {
            throw new IllegalStateException("Cannot run() in main thread if Builder.setBlockThread(true) is set");
        }
        synchronized (this.f28980c) {
            try {
                this.f28980c.wait();
            } catch (InterruptedException unused) {
                this.f28981d = Boolean.FALSE;
            }
        }
        Boolean bool = this.f28981d;
        if (bool != null) {
            return e(bool.booleanValue());
        }
        throw new IllegalStateException("mRequestResult should be assigned at this point!");
    }

    private boolean g(String[] strArr, int[] iArr) {
        return u3.g0.f34478w.g(iArr) || u3.g0.f34478w.d(strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(View view) {
    }

    private Object j(String[] strArr, boolean z10) {
        this.f28979b.f28991f = z10;
        o();
        c.o(this.f28979b);
        throw null;
    }

    private Object k(String[] strArr) {
        Object o10 = o();
        ActivityHelper.R(true);
        androidx.core.app.b.g(this.f28978a, strArr, this.f28979b.f28992g);
        return f(o10);
    }

    private boolean m(c cVar) {
        return cVar.f28990e.booleanValue() && u3.g0.f34456a.n();
    }

    private Object n(String[] strArr, String str) {
        if (!x3.v.d(str)) {
            return e(false);
        }
        Snackbar.make(this.f28978a.getWindow().getDecorView().findViewById(R.id.content), str, 0).setAction(w.f29173g0, new View.OnClickListener() { // from class: i2.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d0.h(view);
            }
        }).addCallback(new a()).show();
        synchronized (this.f28980c) {
            try {
                this.f28980c.wait();
            } catch (InterruptedException unused) {
                this.f28981d = Boolean.FALSE;
            }
        }
        return k(strArr);
    }

    private Object o() {
        if (this.f28979b.f28995j != null) {
            return this.f28979b.f28995j.a(this);
        }
        return null;
    }

    public Object i(int i10, String[] strArr, int[] iArr) {
        if (this.f28979b.f28992g != i10) {
            throw new IllegalArgumentException(String.format("Improperly forwarded onRequestPermissionsResult -- expected %s, but received %s instead.", Integer.valueOf(this.f28979b.f28992g), Integer.valueOf(i10)));
        }
        boolean g10 = g(strArr, iArr);
        if (!this.f28979b.f28989d) {
            return e(g10);
        }
        this.f28981d = Boolean.valueOf(g10);
        synchronized (this.f28980c) {
            this.f28980c.notify();
        }
        return null;
    }

    public Object l() {
        this.f28981d = null;
        if (this.f28979b.f28987b.isEmpty()) {
            c cVar = this.f28979b;
            cVar.f28987b = cVar.f28986a;
        }
        String[] f10 = x3.v.f(this.f28979b.f28987b);
        boolean e10 = u3.g0.f34478w.e(f10);
        boolean z10 = !m(this.f28979b) || d(f10);
        if (e10 && z10) {
            return e(true);
        }
        if (this.f28978a != null) {
            return (e10 || z10) ? e10 ? j(f10, false) : (x3.v.d(this.f28979b.f28988c) && u3.g0.f34478w.c(this.f28978a, f10)) ? n(f10, this.f28979b.f28988c) : k(f10) : j(f10, true);
        }
        u3.g0.f34465j.d("WithPermission.Builder was not supplied an activity. Asking for permissions is currently impossible without one, so this code will fail.");
        return e(false);
    }

    /* synthetic */ d0(Activity activity, c cVar, a aVar) {
        this(activity, cVar);
    }
}
