package p211n5;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F extends D {
    public F(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // p211n5.D
    public final boolean a() {
        return false;
    }

    @Override // p211n5.D
    public final void b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        c(bundle2);
    }
}
