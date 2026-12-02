package E1;

import java.util.Currency;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f787a;

    /* renamed from: b, reason: collision with root package name */
    public final double f788b;

    /* renamed from: c, reason: collision with root package name */
    public final Currency f789c;

    public a(String str, double d6, Currency currency) {
        G5.i.f("eventName", str);
        this.f787a = str;
        this.f788b = d6;
        this.f789c = currency;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (G5.i.a(this.f787a, aVar.f787a) && Double.compare(this.f788b, aVar.f788b) == 0 && G5.i.a(this.f789c, aVar.f789c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f789c.hashCode() + ((Double.hashCode(this.f788b) + (this.f787a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InAppPurchase(eventName=" + this.f787a + ", amount=" + this.f788b + ", currency=" + this.f789c + ')';
    }
}
