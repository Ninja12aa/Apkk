package com.onesignal;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import com.onesignal.a;
import com.onesignal.w3;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes3.dex */
class f3 {

    /* renamed from: b, reason: collision with root package name */
    private static final String f25127b = "com.onesignal.f3";

    /* renamed from: a, reason: collision with root package name */
    private final c f25128a;

    class a extends n.l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.n f25129a;

        a(androidx.fragment.app.n nVar) {
            this.f25129a = nVar;
        }

        @Override // androidx.fragment.app.n.l
        public void e(androidx.fragment.app.n nVar, Fragment fragment) {
            super.e(nVar, fragment);
            if (fragment instanceof androidx.fragment.app.d) {
                this.f25129a.s1(this);
                f3.this.f25128a.c();
            }
        }
    }

    interface b {
        void a(String str, a.c cVar);
    }

    interface c {
        void c();
    }

    f3(c cVar) {
        this.f25128a = cVar;
    }

    boolean b(Context context) {
        if (!(context instanceof androidx.appcompat.app.d)) {
            return false;
        }
        androidx.fragment.app.n supportFragmentManager = ((androidx.appcompat.app.d) context).getSupportFragmentManager();
        supportFragmentManager.b1(new a(supportFragmentManager), true);
        List s02 = supportFragmentManager.s0();
        int size = s02.size();
        if (size <= 0) {
            return false;
        }
        Fragment fragment = (Fragment) s02.get(size - 1);
        return fragment.isVisible() && (fragment instanceof androidx.fragment.app.d);
    }

    boolean c() {
        if (w3.R() == null) {
            w3.g1(w3.w.WARN, "OSSystemConditionObserver curActivity null");
            return false;
        }
        try {
            if (b(w3.R())) {
                w3.g1(w3.w.WARN, "OSSystemConditionObserver dialog fragment detected");
                return false;
            }
        } catch (NoClassDefFoundError e10) {
            w3.g1(w3.w.INFO, "AppCompatActivity is not used in this app, skipping 'isDialogFragmentShowing' check: " + e10);
        }
        com.onesignal.a b10 = com.onesignal.b.b();
        boolean l10 = s3.l(new WeakReference(w3.R()));
        if (l10 && b10 != null) {
            b10.c(f25127b, this.f25128a);
            w3.g1(w3.w.WARN, "OSSystemConditionObserver keyboard up detected");
        }
        return !l10;
    }
}
