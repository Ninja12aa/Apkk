package t;

import java.util.Arrays;

/* renamed from: t.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1254e {

    /* renamed from: a, reason: collision with root package name */
    public final int f16082a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f16083b;

    public C1254e(int i9, CharSequence charSequence) {
        this.f16082a = i9;
        this.f16083b = charSequence;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1254e)) {
            return false;
        }
        C1254e c1254e = (C1254e) obj;
        if (this.f16082a != c1254e.f16082a) {
            return false;
        }
        CharSequence charSequence = this.f16083b;
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence3 = c1254e.f16083b;
        String charSequence4 = charSequence3 != null ? charSequence3.toString() : null;
        if (charSequence2 == null && charSequence4 == null) {
            return true;
        }
        return charSequence2 != null && charSequence2.equals(charSequence4);
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f16082a);
        CharSequence charSequence = this.f16083b;
        return Arrays.hashCode(new Object[]{valueOf, charSequence != null ? charSequence.toString() : null});
    }
}
