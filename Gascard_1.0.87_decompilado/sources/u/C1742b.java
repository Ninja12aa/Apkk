package u;

import H.C0085l;
import H.G0;
import H.W0;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742b {

    /* renamed from: a, reason: collision with root package name */
    public final String f13209a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f13210b;

    /* renamed from: c, reason: collision with root package name */
    public final G0 f13211c;

    /* renamed from: d, reason: collision with root package name */
    public final W0 f13212d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f13213e;

    /* renamed from: f, reason: collision with root package name */
    public final C0085l f13214f;

    /* renamed from: g, reason: collision with root package name */
    public final List f13215g;

    public C1742b(String str, Class cls, G0 g02, W0 w02, Size size, C0085l c0085l, ArrayList arrayList) {
        if (str != null) {
            this.f13209a = str;
            this.f13210b = cls;
            if (g02 != null) {
                this.f13211c = g02;
                if (w02 != null) {
                    this.f13212d = w02;
                    this.f13213e = size;
                    this.f13214f = c0085l;
                    this.f13215g = arrayList;
                    return;
                }
                throw new NullPointerException("Null useCaseConfig");
            }
            throw new NullPointerException("Null sessionConfig");
        }
        throw new NullPointerException("Null useCaseId");
    }

    public final boolean equals(Object obj) {
        Size size;
        C0085l c0085l;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1742b) {
            C1742b c1742b = (C1742b) obj;
            List list2 = c1742b.f13215g;
            C0085l c0085l2 = c1742b.f13214f;
            Size size2 = c1742b.f13213e;
            if (this.f13209a.equals(c1742b.f13209a) && this.f13210b.equals(c1742b.f13210b) && this.f13211c.equals(c1742b.f13211c) && this.f13212d.equals(c1742b.f13212d) && ((size = this.f13213e) != null ? size.equals(size2) : size2 == null) && ((c0085l = this.f13214f) != null ? c0085l.equals(c0085l2) : c0085l2 == null) && ((list = this.f13215g) != null ? list.equals(list2) : list2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (((((((this.f13209a.hashCode() ^ 1000003) * 1000003) ^ this.f13210b.hashCode()) * 1000003) ^ this.f13211c.hashCode()) * 1000003) ^ this.f13212d.hashCode()) * 1000003;
        int i6 = 0;
        Size size = this.f13213e;
        if (size == null) {
            hashCode = 0;
        } else {
            hashCode = size.hashCode();
        }
        int i7 = (hashCode3 ^ hashCode) * 1000003;
        C0085l c0085l = this.f13214f;
        if (c0085l == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = c0085l.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        List list = this.f13215g;
        if (list != null) {
            i6 = list.hashCode();
        }
        return i8 ^ i6;
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.f13209a + ", useCaseType=" + this.f13210b + ", sessionConfig=" + this.f13211c + ", useCaseConfig=" + this.f13212d + ", surfaceResolution=" + this.f13213e + ", streamSpec=" + this.f13214f + ", captureTypes=" + this.f13215g + "}";
    }
}
