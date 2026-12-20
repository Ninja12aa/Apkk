package g3;

import g3.q;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public class j0 implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28043a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28044b;

    public j0(t3.b bVar) {
        this.f28043a = bVar.getString("@exprType");
        this.f28044b = bVar.getString("@exprValue");
    }

    private static q.b a(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "directory":
                return q.b.x("");
            case "guid":
                return q.b.C(new UUID(0L, 0L));
            case "geopoint":
                return q.b.B(null);
            default:
                throw new IllegalArgumentException(String.format("Unsupported static type reference: %s", str));
        }
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        if ("datatype".equalsIgnoreCase(this.f28043a)) {
            return a(this.f28044b);
        }
        throw new IllegalStateException(String.format("Unknown static reference type: %s", this.f28043a));
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }

    public String toString() {
        return this.f28044b;
    }
}
