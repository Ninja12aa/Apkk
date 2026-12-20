package p211n5;

import W5.C1246k;
import android.os.Bundle;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1246k f33602b = new C1246k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f33604d;

    public D(int i10, int i11, Bundle bundle) {
        this.f33601a = i10;
        this.f33603c = i11;
        this.f33604d = bundle;
    }

    public abstract boolean a();

    public abstract void b(Bundle bundle);

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String strValueOf = String.valueOf(bundle);
            Log.d("MessengerIpcClient", C1443e.o(new StringBuilder(string.length() + 16 + strValueOf.length()), "Finishing ", string, " with ", strValueOf));
        }
        this.f33602b.b(bundle);
    }

    public final void d(E e10) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String string2 = e10.toString();
            Log.d("MessengerIpcClient", C1443e.o(new StringBuilder(string.length() + 14 + string2.length()), "Failing ", string, " with ", string2));
        }
        this.f33602b.a(e10);
    }

    public final String toString() {
        int i10 = this.f33603c;
        int length = String.valueOf(i10).length();
        int i11 = this.f33601a;
        int length2 = String.valueOf(i11).length();
        boolean zA = a();
        StringBuilder sb2 = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zA).length() + 1);
        sb2.append("Request { what=");
        sb2.append(i10);
        sb2.append(" id=");
        sb2.append(i11);
        sb2.append(" oneWay=");
        sb2.append(zA);
        sb2.append("}");
        return sb2.toString();
    }
}
