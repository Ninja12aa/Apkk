package o5;

import j5.AbstractC0876n;

/* loaded from: classes.dex */
public class c implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final c f14660b = new c("[MIN_NAME]");

    /* renamed from: c, reason: collision with root package name */
    public static final c f14661c = new c("[MAX_KEY]");

    /* renamed from: d, reason: collision with root package name */
    public static final c f14662d = new c(".priority");

    /* renamed from: e, reason: collision with root package name */
    public static final c f14663e = new c(".info");

    /* renamed from: a, reason: collision with root package name */
    public final String f14664a;

    public c(String str) {
        this.f14664a = str;
    }

    public static c b(String str) {
        Integer g2 = AbstractC0876n.g(str);
        if (g2 != null) {
            return new b(str, g2.intValue());
        }
        if (str.equals(".priority")) {
            return f14662d;
        }
        AbstractC0876n.c(!str.contains("/"));
        return new c(str);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(c cVar) {
        if (this == cVar) {
            return 0;
        }
        String str = this.f14664a;
        if (!str.equals("[MIN_NAME]") && !cVar.f14664a.equals("[MAX_KEY]")) {
            String str2 = cVar.f14664a;
            if (str2.equals("[MIN_NAME]") || str.equals("[MAX_KEY]")) {
                return 1;
            }
            if (!(this instanceof b)) {
                if (cVar instanceof b) {
                    return 1;
                }
                return str.compareTo(str2);
            }
            if (cVar instanceof b) {
                int c3 = cVar.c();
                char[] cArr = AbstractC0876n.f13403a;
                int i9 = ((b) this).f14659f;
                int i10 = i9 < c3 ? -1 : i9 == c3 ? 0 : 1;
                if (i10 != 0) {
                    return i10;
                }
                int length = str.length();
                int length2 = str2.length();
                if (length < length2) {
                    return -1;
                }
                return length == length2 ? 0 : 1;
            }
        }
        return -1;
    }

    public int c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f14664a.equals(((c) obj).f14664a);
    }

    public final int hashCode() {
        return this.f14664a.hashCode();
    }

    public String toString() {
        return B2.v.n(new StringBuilder("ChildKey(\""), this.f14664a, "\")");
    }
}
