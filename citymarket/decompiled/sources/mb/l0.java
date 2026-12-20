package mb;

import java.util.Hashtable;

/* loaded from: classes3.dex */
class l0 {

    /* renamed from: d, reason: collision with root package name */
    static Hashtable f31376d = new Hashtable();

    /* renamed from: a, reason: collision with root package name */
    public int f31377a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f31378b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f31379c = 0;

    l0() {
    }

    static l0 a(String str) {
        l0 l0Var = (l0) f31376d.get(str);
        if (l0Var != null) {
            return l0Var;
        }
        Hashtable hashtable = f31376d;
        l0 l0Var2 = new l0();
        hashtable.put(str, l0Var2);
        return l0Var2;
    }
}
