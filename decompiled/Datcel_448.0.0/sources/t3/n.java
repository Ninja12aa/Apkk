package t3;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f16291a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f16292b = new TaskCompletionSource();

    /* renamed from: c, reason: collision with root package name */
    public final int f16293c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f16294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16295e;

    public n(int i9, int i10, Bundle bundle, int i11) {
        this.f16295e = i11;
        this.f16291a = i9;
        this.f16293c = i10;
        this.f16294d = bundle;
    }

    public final boolean a() {
        switch (this.f16295e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(E0.l lVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + lVar.toString());
        }
        this.f16292b.setException(lVar);
    }

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.f16292b.setResult(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f16293c + " id=" + this.f16291a + " oneWay=" + a() + "}";
    }
}
