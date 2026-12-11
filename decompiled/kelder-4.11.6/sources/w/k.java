package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12271a;

    public k(Object obj) {
        this.f12271a = obj;
    }

    public void a(Surface surface) {
        if (e() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!f()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    public void b() {
        ((j) this.f12271a).f12269c = true;
    }

    public Object c() {
        Object obj = this.f12271a;
        v0.e.a(obj instanceof j);
        return ((j) obj).f12267a;
    }

    public String d() {
        return ((j) this.f12271a).f12268b;
    }

    public final Surface e() {
        return ((OutputConfiguration) c()).getSurface();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return Objects.equals(this.f12271a, ((k) obj).f12271a);
    }

    public boolean f() {
        return ((j) this.f12271a).f12269c;
    }

    public void g(long j) {
        ((j) this.f12271a).f12270d = j;
    }

    public final int hashCode() {
        return this.f12271a.hashCode();
    }

    public void i(String str) {
        ((j) this.f12271a).f12268b = str;
    }

    public void h(int i5) {
    }

    public void j(long j) {
    }
}
