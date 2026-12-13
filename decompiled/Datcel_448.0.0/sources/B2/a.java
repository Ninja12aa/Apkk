package B2;

import java.util.Currency;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f310a;

    /* renamed from: b, reason: collision with root package name */
    public final double f311b;

    /* renamed from: c, reason: collision with root package name */
    public final Currency f312c;

    public a(String eventName, double d4, Currency currency) {
        kotlin.jvm.internal.k.f(eventName, "eventName");
        this.f310a = eventName;
        this.f311b = d4;
        this.f312c = currency;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.k.a(this.f310a, aVar.f310a) && Double.compare(this.f311b, aVar.f311b) == 0 && kotlin.jvm.internal.k.a(this.f312c, aVar.f312c);
    }

    public final int hashCode() {
        return this.f312c.hashCode() + ((Double.hashCode(this.f311b) + (this.f310a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InAppPurchase(eventName=" + this.f310a + ", amount=" + this.f311b + ", currency=" + this.f312c + ')';
    }
}
