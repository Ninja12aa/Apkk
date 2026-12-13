package v0;

import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: b, reason: collision with root package name */
    public static final W f16854b;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1451L f16855a;

    static {
        C1448I c1448i = AbstractC1451L.f17499b;
        f16854b = new W(i0.f17552e);
        AbstractC1527v.F(0);
    }

    public W(AbstractC1451L abstractC1451L) {
        this.f16855a = AbstractC1451L.D(abstractC1451L);
    }

    public final boolean a(int i9) {
        int i10 = 0;
        while (true) {
            AbstractC1451L abstractC1451L = this.f16855a;
            if (i10 >= abstractC1451L.size()) {
                return false;
            }
            V v9 = (V) abstractC1451L.get(i10);
            boolean[] zArr = v9.f16853e;
            int length = zArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (!zArr[i11]) {
                    i11++;
                } else if (v9.f16850b.f16806c == i9) {
                    return true;
                }
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || W.class != obj.getClass()) {
            return false;
        }
        return this.f16855a.equals(((W) obj).f16855a);
    }

    public final int hashCode() {
        return this.f16855a.hashCode();
    }
}
