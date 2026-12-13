package z0;

import v0.InterfaceC1339B;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class e implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final float f17909a;

    /* renamed from: b, reason: collision with root package name */
    public final float f17910b;

    public e(float f9, float f10) {
        AbstractC1506a.b("Invalid latitude or longitude", f9 >= -90.0f && f9 <= 90.0f && f10 >= -180.0f && f10 <= 180.0f);
        this.f17909a = f9;
        this.f17910b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f17909a == eVar.f17909a && this.f17910b == eVar.f17910b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f17910b).hashCode() + ((Float.valueOf(this.f17909a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f17909a + ", longitude=" + this.f17910b;
    }
}
