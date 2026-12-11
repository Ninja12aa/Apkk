package z3;

import com.google.android.gms.maps.model.LatLng;
import e3.C1306a;

/* renamed from: z3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1906h {

    /* renamed from: a, reason: collision with root package name */
    public final C1306a f12732a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f12733b;

    public C1906h(C1306a c1306a) {
        this.f12732a = c1306a;
        this.f12733b = c1306a.b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1906h)) {
            return false;
        }
        return this.f12732a.equals(((C1906h) obj).f12732a);
    }

    public final int hashCode() {
        return this.f12732a.hashCode();
    }
}
