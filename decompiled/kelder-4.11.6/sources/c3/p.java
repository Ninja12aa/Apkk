package c3;

import B.B0;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.widget.FrameLayout;
import c0.C0714c;
import com.google.android.gms.maps.GoogleMapOptions;
import e3.x;

/* loaded from: classes.dex */
public final class p extends FrameLayout {

    /* renamed from: S, reason: collision with root package name */
    public final C0714c f6538S;

    public p(Context context) {
        super(context);
        this.f6538S = new C0714c(this, context, null);
        setClickable(true);
    }

    public final void a(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            C0714c c0714c = this.f6538S;
            c0714c.getClass();
            c0714c.d(bundle, new O2.c(c0714c, bundle));
            if (((B0) c0714c.f6411a) == null) {
                C0714c.b(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void b() {
        C0714c c0714c = this.f6538S;
        B0 b02 = (B0) c0714c.f6411a;
        if (b02 == null) {
            c0714c.c(1);
            return;
        }
        try {
            d3.h hVar = (d3.h) b02.f64U;
            hVar.M(hVar.K(), 5);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public p(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f6538S = new C0714c(this, context, googleMapOptions);
        setClickable(true);
    }
}
