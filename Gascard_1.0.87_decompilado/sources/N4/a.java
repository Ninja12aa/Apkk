package N4;

import O2.AbstractC0176c1;
import O3.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC0176c1 {

    /* renamed from: L, reason: collision with root package name */
    public final Map f2251L;

    /* renamed from: M, reason: collision with root package name */
    public final y f2252M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f2253Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O3.y] */
    public a(Map map, boolean z3) {
        this.f2251L = map;
        this.f2253Q = z3;
    }

    @Override // O2.AbstractC0176c1
    public final Object b(String str) {
        return this.f2251L.get(str);
    }

    @Override // O2.AbstractC0176c1
    public final String d() {
        return (String) this.f2251L.get("method");
    }

    @Override // O2.AbstractC0176c1
    public final boolean e() {
        return this.f2253Q;
    }

    @Override // O2.AbstractC0176c1
    public final d f() {
        return this.f2252M;
    }

    @Override // O2.AbstractC0176c1
    public final boolean g() {
        return this.f2251L.containsKey("transactionId");
    }

    public final void h(ArrayList arrayList) {
        if (!this.f2253Q) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            y yVar = this.f2252M;
            hashMap2.put("code", (String) yVar.f3284H);
            hashMap2.put("message", (String) yVar.f3286M);
            hashMap2.put("data", yVar.f3287Q);
            hashMap.put("error", hashMap2);
            arrayList.add(hashMap);
        }
    }

    public final void i(ArrayList arrayList) {
        if (!this.f2253Q) {
            HashMap hashMap = new HashMap();
            hashMap.put("result", this.f2252M.f3285L);
            arrayList.add(hashMap);
        }
    }
}
