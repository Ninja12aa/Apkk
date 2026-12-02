package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13863a;

    public j(Object obj) {
        this.f13863a = obj;
    }

    public void a(Surface surface) {
        if (e() != surface) {
            if (!f()) {
                throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
            }
            throw new IllegalArgumentException("Exceeds maximum number of surfaces");
        }
        throw new IllegalStateException("Surface is already added!");
    }

    public void b() {
        ((i) this.f13863a).f13861c = true;
    }

    public Object c() {
        Object obj = this.f13863a;
        AbstractC1394c.b(obj instanceof i);
        return ((i) obj).f13859a;
    }

    public String d() {
        return ((i) this.f13863a).f13860b;
    }

    public final Surface e() {
        return ((OutputConfiguration) c()).getSurface();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return Objects.equals(this.f13863a, ((j) obj).f13863a);
    }

    public boolean f() {
        return ((i) this.f13863a).f13861c;
    }

    public void g(long j) {
        ((i) this.f13863a).f13862d = j;
    }

    public final int hashCode() {
        return this.f13863a.hashCode();
    }

    public void i(String str) {
        ((i) this.f13863a).f13860b = str;
    }

    public void h(int i6) {
    }

    public void j(long j) {
    }
}
