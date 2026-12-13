package I0;

import B2.v;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import v0.InterfaceC1339B;

/* loaded from: classes.dex */
public final class t implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final String f3189a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3190b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3191c;

    public t(String str, List list, String str2) {
        this.f3189a = str;
        this.f3190b = str2;
        this.f3191c = Collections.unmodifiableList(new ArrayList(list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (TextUtils.equals(this.f3189a, tVar.f3189a) && TextUtils.equals(this.f3190b, tVar.f3190b) && this.f3191c.equals(tVar.f3191c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3189a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3190b;
        return this.f3191c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f3189a;
        sb.append(str != null ? v.n(h.e.l(" [", str, ", "), this.f3190b, "]") : StringUtils.EMPTY);
        return sb.toString();
    }
}
