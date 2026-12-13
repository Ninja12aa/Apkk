package Y2;

import com.google.crypto.tink.internal.r;
import java.util.HashMap;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f7858a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f7859b;

    /* renamed from: c, reason: collision with root package name */
    public final k f7860c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7861d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7862e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f7863f;

    public h(String str, Integer num, k kVar, long j9, long j10, HashMap hashMap) {
        this.f7858a = str;
        this.f7859b = num;
        this.f7860c = kVar;
        this.f7861d = j9;
        this.f7862e = j10;
        this.f7863f = hashMap;
    }

    public final String a(String str) {
        String str2 = (String) this.f7863f.get(str);
        return str2 == null ? StringUtils.EMPTY : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f7863f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final r c() {
        r rVar = new r();
        String str = this.f7858a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        rVar.f10776a = str;
        rVar.f10781f = this.f7859b;
        k kVar = this.f7860c;
        if (kVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        rVar.f10777b = kVar;
        rVar.f10778c = Long.valueOf(this.f7861d);
        rVar.f10779d = Long.valueOf(this.f7862e);
        rVar.f10780e = new HashMap(this.f7863f);
        return rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!this.f7858a.equals(hVar.f7858a)) {
            return false;
        }
        Integer num = hVar.f7859b;
        Integer num2 = this.f7859b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        return this.f7860c.equals(hVar.f7860c) && this.f7861d == hVar.f7861d && this.f7862e == hVar.f7862e && this.f7863f.equals(hVar.f7863f);
    }

    public final int hashCode() {
        int hashCode = (this.f7858a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f7859b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f7860c.hashCode()) * 1000003;
        long j9 = this.f7861d;
        int i9 = (hashCode2 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f7862e;
        return ((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f7863f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f7858a + ", code=" + this.f7859b + ", encodedPayload=" + this.f7860c + ", eventMillis=" + this.f7861d + ", uptimeMillis=" + this.f7862e + ", autoMetadata=" + this.f7863f + "}";
    }
}
