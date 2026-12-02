package b2;

import java.util.HashMap;
import java.util.Map;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f6200a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f6201b;

    /* renamed from: c, reason: collision with root package name */
    public final l f6202c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6203d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6204e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f6205f;

    public h(String str, Integer num, l lVar, long j, long j6, HashMap hashMap) {
        this.f6200a = str;
        this.f6201b = num;
        this.f6202c = lVar;
        this.f6203d = j;
        this.f6204e = j6;
        this.f6205f = hashMap;
    }

    public final String a(String str) {
        String str2 = (String) this.f6205f.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f6205f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [u.f0, java.lang.Object] */
    public final f0 c() {
        ?? obj = new Object();
        String str = this.f6200a;
        if (str != null) {
            obj.f13239H = str;
            obj.f13240L = this.f6201b;
            l lVar = this.f6202c;
            if (lVar != null) {
                obj.f13241M = lVar;
                obj.f13242Q = Long.valueOf(this.f6203d);
                obj.f13243X = Long.valueOf(this.f6204e);
                obj.f13244Y = new HashMap(this.f6205f);
                return obj;
            }
            throw new NullPointerException("Null encodedPayload");
        }
        throw new NullPointerException("Null transportName");
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            Integer num2 = hVar.f6201b;
            if (this.f6200a.equals(hVar.f6200a) && ((num = this.f6201b) != null ? num.equals(num2) : num2 == null) && this.f6202c.equals(hVar.f6202c) && this.f6203d == hVar.f6203d && this.f6204e == hVar.f6204e && this.f6205f.equals(hVar.f6205f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f6200a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f6201b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f6202c.hashCode()) * 1000003;
        long j = this.f6203d;
        int i6 = (hashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j6 = this.f6204e;
        return ((i6 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ this.f6205f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f6200a + ", code=" + this.f6201b + ", encodedPayload=" + this.f6202c + ", eventMillis=" + this.f6203d + ", uptimeMillis=" + this.f6204e + ", autoMetadata=" + this.f6205f + "}";
    }
}
