package o5;

import O2.AbstractC0341s7;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1511H {

    /* renamed from: a, reason: collision with root package name */
    public final String f12239a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1509F f12240b;

    public C1511H(String str, EnumC1509F enumC1509F) {
        G5.i.f("type", enumC1509F);
        this.f12239a = str;
        this.f12240b = enumC1509F;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1511H)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1511H c1511h = (C1511H) obj;
        return AbstractC0341s7.a(AbstractC1730i.d(this.f12239a, this.f12240b), AbstractC1730i.d(c1511h.f12239a, c1511h.f12240b));
    }

    public final int hashCode() {
        return AbstractC1730i.d(this.f12239a, this.f12240b).hashCode();
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f12239a + ", type=" + this.f12240b + ")";
    }
}
