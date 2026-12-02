package U2;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.widget.FrameLayout;
import com.google.android.gms.maps.GoogleMapOptions;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public final L4.a f4425H;

    public f(Context context) {
        super(context);
        this.f4425H = new L4.a(this, context, null);
        setClickable(true);
    }

    public final void a(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            L4.a aVar = this.f4425H;
            aVar.getClass();
            aVar.s(bundle, new F2.c(aVar, bundle));
            if (((C1567k) aVar.f1918b) == null) {
                L4.a.o(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void b() {
        L4.a aVar = this.f4425H;
        C1567k c1567k = (C1567k) aVar.f1918b;
        if (c1567k != null) {
            try {
                V2.h hVar = (V2.h) c1567k.f12439M;
                hVar.r(hVar.o(), 5);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        aVar.r(1);
    }

    public f(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f4425H = new L4.a(this, context, googleMapOptions);
        setClickable(true);
    }
}
