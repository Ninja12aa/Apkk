package c9;

import c9.a;

/* loaded from: classes3.dex */
final class b extends a.AbstractC0104a {

    /* renamed from: a, reason: collision with root package name */
    private final String f5796a;

    b(String str) {
        if (str == null) {
            throw new NullPointerException("Null stringValue");
        }
        this.f5796a = str;
    }

    @Override // c9.a.AbstractC0104a
    String c() {
        return this.f5796a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a.AbstractC0104a) {
            return this.f5796a.equals(((a.AbstractC0104a) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f5796a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "AttributeValueString{stringValue=" + this.f5796a + "}";
    }
}
