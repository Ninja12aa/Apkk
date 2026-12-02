package G;

import B.E0;
import android.util.Size;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public E0 f1016a;

    /* renamed from: b, reason: collision with root package name */
    public E0 f1017b;

    /* renamed from: c, reason: collision with root package name */
    public final E0 f1018c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Size f1019d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1020e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f1021f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1022g;

    /* renamed from: h, reason: collision with root package name */
    public final P.d f1023h;

    /* renamed from: i, reason: collision with root package name */
    public final P.d f1024i;

    public a(Size size, int i6, ArrayList arrayList, boolean z3, P.d dVar, P.d dVar2) {
        if (size != null) {
            this.f1019d = size;
            this.f1020e = i6;
            this.f1021f = arrayList;
            this.f1022g = z3;
            this.f1023h = dVar;
            this.f1024i = dVar2;
            return;
        }
        throw new NullPointerException("Null size");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f1019d.equals(aVar.f1019d) && this.f1020e == aVar.f1020e && this.f1021f.equals(aVar.f1021f) && this.f1022g == aVar.f1022g && this.f1023h.equals(aVar.f1023h) && this.f1024i.equals(aVar.f1024i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f1019d.hashCode() ^ 1000003) * 1000003) ^ this.f1020e) * 1000003) ^ this.f1021f.hashCode()) * 1000003;
        if (this.f1022g) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((hashCode ^ i6) * 583896283) ^ this.f1023h.hashCode()) * 1000003) ^ this.f1024i.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.f1019d + ", inputFormat=" + this.f1020e + ", outputFormats=" + this.f1021f + ", virtualCamera=" + this.f1022g + ", imageReaderProxyProvider=null, postviewSettings=null, requestEdge=" + this.f1023h + ", errorEdge=" + this.f1024i + "}";
    }
}
