package m2;

import com.google.android.gms.internal.measurement.C0981v7;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f10886a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f10887b;

    /* renamed from: c, reason: collision with root package name */
    public final l f10888c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10889d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10890e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f10891f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f10892g;

    /* renamed from: h, reason: collision with root package name */
    public final String f10893h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f10894i;
    public final byte[] j;

    public i(String str, Integer num, l lVar, long j, long j6, HashMap hashMap, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f10886a = str;
        this.f10887b = num;
        this.f10888c = lVar;
        this.f10889d = j;
        this.f10890e = j6;
        this.f10891f = hashMap;
        this.f10892g = num2;
        this.f10893h = str2;
        this.f10894i = bArr;
        this.j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f10891f.get(str);
        return str2 == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f10891f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final C0981v7 c() {
        C0981v7 c0981v7 = new C0981v7();
        String str = this.f10886a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c0981v7.f7615a = str;
        c0981v7.f7616b = this.f10887b;
        c0981v7.f7621g = this.f10892g;
        c0981v7.f7622h = this.f10893h;
        c0981v7.f7623i = this.f10894i;
        c0981v7.j = this.j;
        l lVar = this.f10888c;
        if (lVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c0981v7.f7617c = lVar;
        c0981v7.f7618d = Long.valueOf(this.f10889d);
        c0981v7.f7619e = Long.valueOf(this.f10890e);
        c0981v7.f7620f = new HashMap(this.f10891f);
        return c0981v7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f10886a.equals(iVar.f10886a)) {
            return false;
        }
        Integer num = iVar.f10887b;
        Integer num2 = this.f10887b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.f10888c.equals(iVar.f10888c) || this.f10889d != iVar.f10889d || this.f10890e != iVar.f10890e || !this.f10891f.equals(iVar.f10891f)) {
            return false;
        }
        Integer num3 = iVar.f10892g;
        Integer num4 = this.f10892g;
        if (num4 == null) {
            if (num3 != null) {
                return false;
            }
        } else if (!num4.equals(num3)) {
            return false;
        }
        String str = iVar.f10893h;
        String str2 = this.f10893h;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return Arrays.equals(this.f10894i, iVar.f10894i) && Arrays.equals(this.j, iVar.j);
    }

    public final int hashCode() {
        int hashCode = (this.f10886a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f10887b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f10888c.hashCode()) * 1000003;
        long j = this.f10889d;
        int i5 = (hashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j6 = this.f10890e;
        int hashCode3 = (((i5 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ this.f10891f.hashCode()) * 1000003;
        Integer num2 = this.f10892g;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f10893h;
        return ((((hashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f10894i)) * 1000003) ^ Arrays.hashCode(this.j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f10886a + ", code=" + this.f10887b + ", encodedPayload=" + this.f10888c + ", eventMillis=" + this.f10889d + ", uptimeMillis=" + this.f10890e + ", autoMetadata=" + this.f10891f + ", productId=" + this.f10892g + ", pseudonymousId=" + this.f10893h + ", experimentIdsClear=" + Arrays.toString(this.f10894i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + "}";
    }
}
