package H;

import android.hardware.camera2.CaptureRequest;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0075g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1313a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f1314b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1315c;

    public C0075g(String str, Class cls, CaptureRequest.Key key) {
        if (str != null) {
            this.f1313a = str;
            if (cls != null) {
                this.f1314b = cls;
                this.f1315c = key;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0075g) {
            C0075g c0075g = (C0075g) obj;
            Object obj3 = c0075g.f1315c;
            if (this.f1313a.equals(c0075g.f1313a) && this.f1314b.equals(c0075g.f1314b) && ((obj2 = this.f1315c) != null ? obj2.equals(obj3) : obj3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f1313a.hashCode() ^ 1000003) * 1000003) ^ this.f1314b.hashCode()) * 1000003;
        Object obj = this.f1315c;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public final String toString() {
        return "Option{id=" + this.f1313a + ", valueClass=" + this.f1314b + ", token=" + this.f1315c + "}";
    }
}
