package b2;

import B.AbstractC0025m0;
import android.util.Base64;
import java.util.Arrays;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f6206a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6207b;

    /* renamed from: c, reason: collision with root package name */
    public final Y1.d f6208c;

    public i(String str, byte[] bArr, Y1.d dVar) {
        this.f6206a = str;
        this.f6207b = bArr;
        this.f6208c = dVar;
    }

    public static C1567k a() {
        C1567k c1567k = new C1567k(25);
        Y1.d dVar = Y1.d.DEFAULT;
        if (dVar != null) {
            c1567k.f12440Q = dVar;
            return c1567k;
        }
        throw new NullPointerException("Null priority");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f6206a.equals(iVar.f6206a) && Arrays.equals(this.f6207b, iVar.f6207b) && this.f6208c.equals(iVar.f6208c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f6206a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6207b)) * 1000003) ^ this.f6208c.hashCode();
    }

    public final String toString() {
        String encodeToString;
        byte[] bArr = this.f6207b;
        if (bArr == null) {
            encodeToString = "";
        } else {
            encodeToString = Base64.encodeToString(bArr, 2);
        }
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f6206a);
        sb.append(", ");
        sb.append(this.f6208c);
        sb.append(", ");
        return AbstractC0025m0.o(sb, encodeToString, ")");
    }
}
