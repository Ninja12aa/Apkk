package u1;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1787v implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f13467H;

    public C1787v() {
        this.f13467H = new HashMap();
    }

    private final Object writeReplace() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            return new C1786u(this.f13467H);
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final void a(C1767b c1767b, List list) {
        HashMap hashMap = this.f13467H;
        if (!R1.a.b(this)) {
            try {
                G5.i.f("appEvents", list);
                if (!hashMap.containsKey(c1767b)) {
                    hashMap.put(c1767b, AbstractC1729h.y(list));
                    return;
                }
                List list2 = (List) hashMap.get(c1767b);
                if (list2 != null) {
                    list2.addAll(list);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public C1787v(HashMap hashMap) {
        G5.i.f("appEventMap", hashMap);
        HashMap hashMap2 = new HashMap();
        this.f13467H = hashMap2;
        hashMap2.putAll(hashMap);
    }
}
