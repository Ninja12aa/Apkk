package L0;

import android.text.TextUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f4270a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4271b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4272c;

    public u(String str, boolean z8, boolean z9) {
        this.f4270a = str;
        this.f4271b = z8;
        this.f4272c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == u.class) {
            u uVar = (u) obj;
            if (TextUtils.equals(this.f4270a, uVar.f4270a) && this.f4271b == uVar.f4271b && this.f4272c == uVar.f4272c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC1330t.a(31, 31, this.f4270a) + (this.f4271b ? 1231 : 1237)) * 31) + (this.f4272c ? 1231 : 1237);
    }
}
