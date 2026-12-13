package E6;

import J5.B;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import s8.k;

/* loaded from: classes.dex */
public final class a extends k {

    /* renamed from: t, reason: collision with root package name */
    public final Map f2082t;

    /* renamed from: u, reason: collision with root package name */
    public final B f2083u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f2084v;

    public a(Map map, boolean z8) {
        super(1);
        this.f2083u = new B(4, false);
        this.f2082t = map;
        this.f2084v = z8;
    }

    public final void B(ArrayList arrayList) {
        if (this.f2084v) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        B b9 = this.f2083u;
        hashMap2.put("code", (String) b9.f3830b);
        hashMap2.put("message", (String) b9.f3832d);
        hashMap2.put("data", (HashMap) b9.f3833e);
        hashMap.put("error", hashMap2);
        arrayList.add(hashMap);
    }

    public final void C(ArrayList arrayList) {
        if (this.f2084v) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("result", (Serializable) this.f2083u.f3831c);
        arrayList.add(hashMap);
    }

    @Override // s8.k
    public final Object i(String str) {
        return this.f2082t.get(str);
    }

    @Override // s8.k
    public final String k() {
        return (String) this.f2082t.get("method");
    }

    @Override // s8.k
    public final boolean l() {
        return this.f2084v;
    }

    @Override // s8.k
    public final d m() {
        return this.f2083u;
    }

    @Override // s8.k
    public final boolean o() {
        return this.f2082t.containsKey("transactionId");
    }
}
