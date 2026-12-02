package r2;

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f12523a;

    /* renamed from: b, reason: collision with root package name */
    public final b3.j f12524b = new b3.j();

    /* renamed from: c, reason: collision with root package name */
    public final int f12525c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f12526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12527e;

    public m(int i6, int i7, Bundle bundle, int i8) {
        this.f12527e = i8;
        this.f12523a = i6;
        this.f12525c = i7;
        this.f12526d = bundle;
    }

    public final boolean a() {
        switch (this.f12527e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(n nVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + nVar.toString());
        }
        this.f12524b.a(nVar);
    }

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.f12524b.b(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f12525c + " id=" + this.f12523a + " oneWay=" + a() + "}";
    }
}
