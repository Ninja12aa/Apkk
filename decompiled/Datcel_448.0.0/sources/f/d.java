package f;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.T;
import l0.AbstractActivityC0918A;
import x7.C1502k;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11845b;

    public /* synthetic */ d(AbstractActivityC0918A abstractActivityC0918A, int i9) {
        this.f11844a = i9;
        this.f11845b = abstractActivityC0918A;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f11844a) {
            case 0:
                this.f11845b.reportFullyDrawn();
                return C1502k.f17666a;
            case 1:
                AbstractActivityC0918A abstractActivityC0918A = this.f11845b;
                return new n(abstractActivityC0918A.f11876f, new d(abstractActivityC0918A, 0));
            case 2:
                AbstractActivityC0918A abstractActivityC0918A2 = this.f11845b;
                return new T(abstractActivityC0918A2.getApplication(), abstractActivityC0918A2, abstractActivityC0918A2.getIntent() != null ? abstractActivityC0918A2.getIntent().getExtras() : null);
            default:
                AbstractActivityC0918A abstractActivityC0918A3 = this.f11845b;
                v vVar = new v(new c(abstractActivityC0918A3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC0918A3.f2946a.a(new e(vVar, abstractActivityC0918A3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Z4.d(11, abstractActivityC0918A3, vVar));
                    }
                }
                return vVar;
        }
    }
}
