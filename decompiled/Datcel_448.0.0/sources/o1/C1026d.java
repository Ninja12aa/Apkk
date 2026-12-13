package o1;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: o1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1026d extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14508b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14509c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14510d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f14511e;

    /* renamed from: f, reason: collision with root package name */
    public final j[] f14512f;

    public C1026d(String str, boolean z8, boolean z9, String[] strArr, j[] jVarArr) {
        super("CTOC");
        this.f14508b = str;
        this.f14509c = z8;
        this.f14510d = z9;
        this.f14511e = strArr;
        this.f14512f = jVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1026d.class == obj.getClass()) {
            C1026d c1026d = (C1026d) obj;
            if (this.f14509c == c1026d.f14509c && this.f14510d == c1026d.f14510d && Objects.equals(this.f14508b, c1026d.f14508b) && Arrays.equals(this.f14511e, c1026d.f14511e) && Arrays.equals(this.f14512f, c1026d.f14512f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = (((527 + (this.f14509c ? 1 : 0)) * 31) + (this.f14510d ? 1 : 0)) * 31;
        String str = this.f14508b;
        return i9 + (str != null ? str.hashCode() : 0);
    }
}
