package E6;

import Z6.o;
import Z6.q;
import java.util.Map;
import org.json.JSONObject;
import s8.k;

/* loaded from: classes.dex */
public final class c extends k {

    /* renamed from: t, reason: collision with root package name */
    public final b f2086t;

    /* renamed from: u, reason: collision with root package name */
    public final o f2087u;

    public c(o oVar, q qVar) {
        super(1);
        this.f2087u = oVar;
        this.f2086t = new b(qVar);
    }

    @Override // s8.k
    public final Object i(String str) {
        return this.f2087u.a(str);
    }

    @Override // s8.k
    public final String k() {
        return this.f2087u.f8214a;
    }

    @Override // s8.k
    public final d m() {
        return this.f2086t;
    }

    @Override // s8.k
    public final boolean o() {
        Object obj = this.f2087u.f8215b;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Map) {
            return ((Map) obj).containsKey("transactionId");
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).has("transactionId");
        }
        throw new ClassCastException();
    }
}
