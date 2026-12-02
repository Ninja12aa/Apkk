package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final j f13858a;

    public h(int i6, Surface surface) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            this.f13858a = new j(new OutputConfiguration(i6, surface));
            return;
        }
        if (i7 >= 28) {
            this.f13858a = new j(new m(new OutputConfiguration(i6, surface)));
        } else if (i7 >= 26) {
            this.f13858a = new j(new k(new OutputConfiguration(i6, surface)));
        } else {
            this.f13858a = new j(new i(new OutputConfiguration(i6, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f13858a.equals(((h) obj).f13858a);
    }

    public final int hashCode() {
        return this.f13858a.f13863a.hashCode();
    }

    public h(j jVar) {
        this.f13858a = jVar;
    }
}
