package Y2;

import android.util.Base64;
import java.util.Arrays;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f7864a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7865b;

    /* renamed from: c, reason: collision with root package name */
    public final V2.d f7866c;

    public i(String str, byte[] bArr, V2.d dVar) {
        this.f7864a = str;
        this.f7865b = bArr;
        this.f7866c = dVar;
    }

    public static p2.b a() {
        p2.b bVar = new p2.b(20, false);
        bVar.f14914d = V2.d.f7029a;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f7864a.equals(iVar.f7864a) && Arrays.equals(this.f7865b, iVar.f7865b) && this.f7866c.equals(iVar.f7866c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f7864a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f7865b)) * 1000003) ^ this.f7866c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f7865b;
        return "TransportContext(" + this.f7864a + ", " + this.f7866c + ", " + (bArr == null ? StringUtils.EMPTY : Base64.encodeToString(bArr, 2)) + ")";
    }
}
