package a2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends r {

    /* renamed from: a, reason: collision with root package name */
    public final long f5442a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f5443b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5444c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f5445d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5446e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5447f;

    /* renamed from: g, reason: collision with root package name */
    public final v f5448g;

    public k(long j, Integer num, long j6, byte[] bArr, String str, long j7, v vVar) {
        this.f5442a = j;
        this.f5443b = num;
        this.f5444c = j6;
        this.f5445d = bArr;
        this.f5446e = str;
        this.f5447f = j7;
        this.f5448g = vVar;
    }

    public final boolean equals(Object obj) {
        Integer num;
        byte[] bArr;
        String str;
        v vVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            k kVar = (k) rVar;
            v vVar2 = kVar.f5448g;
            String str2 = kVar.f5446e;
            Integer num2 = kVar.f5443b;
            if (this.f5442a == kVar.f5442a && ((num = this.f5443b) != null ? num.equals(num2) : num2 == null) && this.f5444c == kVar.f5444c) {
                if (rVar instanceof k) {
                    bArr = ((k) rVar).f5445d;
                } else {
                    bArr = kVar.f5445d;
                }
                if (Arrays.equals(this.f5445d, bArr) && ((str = this.f5446e) != null ? str.equals(str2) : str2 == null) && this.f5447f == kVar.f5447f && ((vVar = this.f5448g) != null ? vVar.equals(vVar2) : vVar2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        long j = this.f5442a;
        int i6 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        int i7 = 0;
        Integer num = this.f5443b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i8 = (i6 ^ hashCode) * 1000003;
        long j6 = this.f5444c;
        int hashCode3 = (((i8 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f5445d)) * 1000003;
        String str = this.f5446e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i9 = (hashCode3 ^ hashCode2) * 1000003;
        long j7 = this.f5447f;
        int i10 = (i9 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        v vVar = this.f5448g;
        if (vVar != null) {
            i7 = vVar.hashCode();
        }
        return i10 ^ i7;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f5442a + ", eventCode=" + this.f5443b + ", eventUptimeMs=" + this.f5444c + ", sourceExtension=" + Arrays.toString(this.f5445d) + ", sourceExtensionJsonProto3=" + this.f5446e + ", timezoneOffsetSeconds=" + this.f5447f + ", networkConnectionInfo=" + this.f5448g + "}";
    }
}
