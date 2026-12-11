package B2;

import B.C0028p;
import android.os.Bundle;
import android.util.Log;
import k3.C1498k;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f365a;

    /* renamed from: b, reason: collision with root package name */
    public final C1498k f366b = new C1498k();

    /* renamed from: c, reason: collision with root package name */
    public final int f367c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f369e;

    public p(int i5, int i6, Bundle bundle, int i7) {
        this.f369e = i7;
        this.f365a = i5;
        this.f367c = i6;
        this.f368d = bundle;
    }

    public final boolean a() {
        switch (this.f369e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(C0028p c0028p) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + c0028p.toString());
        }
        this.f366b.a(c0028p);
    }

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.f366b.b(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f367c + " id=" + this.f365a + " oneWay=" + a() + "}";
    }
}
