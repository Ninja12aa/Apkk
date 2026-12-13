package I0;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f3183a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3184b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3185c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3186d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3187e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3188f;

    public s(int i9, int i10, String str, String str2, String str3, String str4) {
        this.f3183a = i9;
        this.f3184b = i10;
        this.f3185c = str;
        this.f3186d = str2;
        this.f3187e = str3;
        this.f3188f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s.class == obj.getClass()) {
            s sVar = (s) obj;
            if (this.f3183a == sVar.f3183a && this.f3184b == sVar.f3184b && TextUtils.equals(this.f3185c, sVar.f3185c) && TextUtils.equals(this.f3186d, sVar.f3186d) && TextUtils.equals(this.f3187e, sVar.f3187e) && TextUtils.equals(this.f3188f, sVar.f3188f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = ((this.f3183a * 31) + this.f3184b) * 31;
        String str = this.f3185c;
        int hashCode = (i9 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3186d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3187e;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f3188f;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
