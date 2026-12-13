package O6;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import l0.C0930M;
import l0.C0942a;

/* renamed from: O6.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0207h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5087a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5088b;

    /* renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.i f5089c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5091e;

    public C0207h(boolean z8) {
        this.f5087a = z8;
        this.f5088b = new CopyOnWriteArrayList();
    }

    public void a() {
        switch (this.f5090d) {
            case 1:
                boolean J8 = C0930M.J(3);
                C0930M c0930m = (C0930M) this.f5091e;
                if (J8) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + c0930m);
                }
                c0930m.getClass();
                if (C0930M.J(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + c0930m.f13777h);
                }
                C0942a c0942a = c0930m.f13777h;
                if (c0942a != null) {
                    c0942a.f13869r = false;
                    c0942a.d();
                    C0942a c0942a2 = c0930m.f13777h;
                    com.google.android.material.timepicker.e eVar = new com.google.android.material.timepicker.e(c0930m, 9);
                    if (c0942a2.f13867p == null) {
                        c0942a2.f13867p = new ArrayList();
                    }
                    c0942a2.f13867p.add(eVar);
                    c0930m.f13777h.e(false, true);
                    c0930m.f13778i = true;
                    c0930m.z(true);
                    c0930m.D();
                    c0930m.f13778i = false;
                    c0930m.f13777h = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [I7.a, kotlin.jvm.internal.i] */
    public final void c(boolean z8) {
        this.f5087a = z8;
        ?? r12 = this.f5089c;
        if (r12 != 0) {
            r12.invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0207h(C0930M c0930m) {
        this(false);
        this.f5090d = 1;
        this.f5091e = c0930m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0207h(ComponentCallbacks2C0210k componentCallbacks2C0210k) {
        this(true);
        this.f5090d = 0;
        this.f5091e = componentCallbacks2C0210k;
    }

    public final void b() {
    }
}
