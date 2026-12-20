package p211n5;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends D {
    public C(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // p211n5.D
    public final boolean a() {
        return true;
    }

    @Override // p211n5.D
    public final void b(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            c(null);
        } else {
            d(new E(4, "Invalid response to one way request", null));
        }
    }
}
