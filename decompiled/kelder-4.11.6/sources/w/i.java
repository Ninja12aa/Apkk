package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final k f12266a;

    public i(int i5, Surface surface) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            this.f12266a = new p(new OutputConfiguration(i5, surface));
            return;
        }
        if (i6 >= 28) {
            this.f12266a = new o(new n(new OutputConfiguration(i5, surface)));
        } else if (i6 >= 26) {
            this.f12266a = new m(new l(new OutputConfiguration(i5, surface)));
        } else {
            this.f12266a = new k(new j(new OutputConfiguration(i5, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f12266a.equals(((i) obj).f12266a);
    }

    public final int hashCode() {
        return this.f12266a.f12271a.hashCode();
    }

    public i(k kVar) {
        this.f12266a = kVar;
    }
}
