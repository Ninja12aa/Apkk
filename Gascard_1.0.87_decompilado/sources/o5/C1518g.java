package o5;

import O2.AbstractC0341s7;
import java.util.List;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1518g {

    /* renamed from: a, reason: collision with root package name */
    public final String f12252a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12253b;

    public C1518g(String str, boolean z3) {
        this.f12252a = str;
        this.f12253b = z3;
    }

    public final List a() {
        return AbstractC1730i.d(this.f12252a, Boolean.valueOf(this.f12253b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1518g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC0341s7.a(a(), ((C1518g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f12252a + ", useDataStore=" + this.f12253b + ")";
    }
}
