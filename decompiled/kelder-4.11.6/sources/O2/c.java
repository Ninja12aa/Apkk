package O2;

import B.B0;
import V2.r;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import c0.C0714c;
import c3.p;
import d3.h;
import e3.x;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f2808a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714c f2809b;

    public c(C0714c c0714c, Bundle bundle) {
        this.f2808a = bundle;
        Objects.requireNonNull(c0714c);
        this.f2809b = c0714c;
    }

    @Override // O2.f
    public final int a() {
        return 1;
    }

    @Override // O2.f
    public final void b() {
        B0 b02 = (B0) this.f2809b.f6411a;
        Bundle bundle = this.f2808a;
        b02.getClass();
        try {
            Bundle bundle2 = new Bundle();
            d3.d.b(bundle, bundle2);
            h hVar = (h) b02.f64U;
            Parcel K5 = hVar.K();
            r.c(K5, bundle2);
            hVar.M(K5, 2);
            d3.d.b(bundle2, bundle);
            Parcel f6 = hVar.f(hVar.K(), 8);
            a M5 = b.M(f6.readStrongBinder());
            f6.recycle();
            b02.f65V = (View) b.N(M5);
            p pVar = (p) b02.f63T;
            pVar.removeAllViews();
            pVar.addView((View) b02.f65V);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
