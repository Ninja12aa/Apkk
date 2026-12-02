package H;

import android.util.Range;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0085l {

    /* renamed from: h, reason: collision with root package name */
    public static final Range f1337h = new Range(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final Size f1338a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f1339b;

    /* renamed from: c, reason: collision with root package name */
    public final B.E f1340c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1341d;

    /* renamed from: e, reason: collision with root package name */
    public final Range f1342e;

    /* renamed from: f, reason: collision with root package name */
    public final U f1343f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1344g;

    public C0085l(Size size, Size size2, B.E e5, int i6, Range range, U u6, boolean z3) {
        this.f1338a = size;
        this.f1339b = size2;
        this.f1340c = e5;
        this.f1341d = i6;
        this.f1342e = range;
        this.f1343f = u6;
        this.f1344g = z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n.H0] */
    public static n.H0 a(Size size) {
        ?? obj = new Object();
        if (size != null) {
            obj.f11847H = size;
            obj.f11848L = size;
            obj.f11850Q = 0;
            Range range = f1337h;
            if (range != null) {
                obj.f11851X = range;
                obj.f11849M = B.E.f107d;
                obj.f11853Z = Boolean.FALSE;
                return obj;
            }
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        throw new NullPointerException("Null resolution");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n.H0] */
    public final n.H0 b() {
        ?? obj = new Object();
        obj.f11847H = this.f1338a;
        obj.f11848L = this.f1339b;
        obj.f11849M = this.f1340c;
        obj.f11850Q = Integer.valueOf(this.f1341d);
        obj.f11851X = this.f1342e;
        obj.f11852Y = this.f1343f;
        obj.f11853Z = Boolean.valueOf(this.f1344g);
        return obj;
    }

    public final boolean equals(Object obj) {
        U u6;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0085l) {
            C0085l c0085l = (C0085l) obj;
            U u7 = c0085l.f1343f;
            if (this.f1338a.equals(c0085l.f1338a) && this.f1339b.equals(c0085l.f1339b) && this.f1340c.equals(c0085l.f1340c) && this.f1341d == c0085l.f1341d && this.f1342e.equals(c0085l.f1342e) && ((u6 = this.f1343f) != null ? u6.equals(u7) : u7 == null) && this.f1344g == c0085l.f1344g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6;
        int hashCode2 = (((((((((this.f1338a.hashCode() ^ 1000003) * 1000003) ^ this.f1339b.hashCode()) * 1000003) ^ this.f1340c.hashCode()) * 1000003) ^ this.f1341d) * 1000003) ^ this.f1342e.hashCode()) * 1000003;
        U u6 = this.f1343f;
        if (u6 == null) {
            hashCode = 0;
        } else {
            hashCode = u6.hashCode();
        }
        int i7 = (hashCode2 ^ hashCode) * 1000003;
        if (this.f1344g) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return i7 ^ i6;
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.f1338a + ", originalConfiguredResolution=" + this.f1339b + ", dynamicRange=" + this.f1340c + ", sessionType=" + this.f1341d + ", expectedFrameRateRange=" + this.f1342e + ", implementationOptions=" + this.f1343f + ", zslDisabled=" + this.f1344g + "}";
    }
}
