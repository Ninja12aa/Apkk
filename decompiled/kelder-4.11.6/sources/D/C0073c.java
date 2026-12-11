package D;

import android.hardware.camera2.CaptureRequest;

/* renamed from: D.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0073c {

    /* renamed from: a, reason: collision with root package name */
    public final String f1059a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f1060b;

    /* renamed from: c, reason: collision with root package name */
    public final CaptureRequest.Key f1061c;

    public C0073c(String str, Class cls, CaptureRequest.Key key) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f1059a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f1060b = cls;
        this.f1061c = key;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0073c)) {
            return false;
        }
        C0073c c0073c = (C0073c) obj;
        if (!this.f1059a.equals(c0073c.f1059a) || !this.f1060b.equals(c0073c.f1060b)) {
            return false;
        }
        CaptureRequest.Key key = c0073c.f1061c;
        CaptureRequest.Key key2 = this.f1061c;
        return key2 == null ? key == null : key2.equals(key);
    }

    public final int hashCode() {
        int hashCode = (((this.f1059a.hashCode() ^ 1000003) * 1000003) ^ this.f1060b.hashCode()) * 1000003;
        CaptureRequest.Key key = this.f1061c;
        return hashCode ^ (key == null ? 0 : key.hashCode());
    }

    public final String toString() {
        return "Option{id=" + this.f1059a + ", valueClass=" + this.f1060b + ", token=" + this.f1061c + "}";
    }
}
