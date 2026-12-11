package C;

import B.A0;
import D.AbstractC0097o;
import android.util.Size;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public A0 f396b;

    /* renamed from: d, reason: collision with root package name */
    public final Size f398d;

    /* renamed from: e, reason: collision with root package name */
    public final int f399e;

    /* renamed from: f, reason: collision with root package name */
    public final int f400f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f401g;

    /* renamed from: h, reason: collision with root package name */
    public final M.g f402h;

    /* renamed from: i, reason: collision with root package name */
    public final M.g f403i;

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0097o f395a = new k(0);

    /* renamed from: c, reason: collision with root package name */
    public final A0 f397c = null;

    public a(Size size, int i5, int i6, boolean z2, M.g gVar, M.g gVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f398d = size;
        this.f399e = i5;
        this.f400f = i6;
        this.f401g = z2;
        this.f402h = gVar;
        this.f403i = gVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f398d.equals(aVar.f398d) && this.f399e == aVar.f399e && this.f400f == aVar.f400f && this.f401g == aVar.f401g && this.f402h.equals(aVar.f402h) && this.f403i.equals(aVar.f403i);
    }

    public final int hashCode() {
        return ((((((((((((this.f398d.hashCode() ^ 1000003) * 1000003) ^ this.f399e) * 1000003) ^ this.f400f) * 1000003) ^ (this.f401g ? 1231 : 1237)) * 583896283) ^ 35) * 1000003) ^ this.f402h.hashCode()) * 1000003) ^ this.f403i.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.f398d + ", inputFormat=" + this.f399e + ", outputFormat=" + this.f400f + ", virtualCamera=" + this.f401g + ", imageReaderProxyProvider=null, postviewSize=null, postviewImageFormat=35, requestEdge=" + this.f402h + ", errorEdge=" + this.f403i + "}";
    }
}
