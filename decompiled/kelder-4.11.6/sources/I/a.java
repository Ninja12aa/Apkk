package I;

import D.C0081g;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2058a;

    /* renamed from: b, reason: collision with root package name */
    public final C0081g f2059b;

    public a(String str, C0081g c0081g) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f2058a = str;
        if (c0081g == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f2059b = c0081g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2058a.equals(aVar.f2058a) && this.f2059b.equals(aVar.f2059b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2058a.hashCode() ^ 1000003) * 1000003) ^ this.f2059b.hashCode();
    }

    public final String toString() {
        return "CameraId{cameraIdString=" + this.f2058a + ", cameraConfigId=" + this.f2059b + "}";
    }
}
