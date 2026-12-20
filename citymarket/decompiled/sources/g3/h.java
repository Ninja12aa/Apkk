package g3;

import java.util.HashMap;

/* loaded from: classes.dex */
abstract class h implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28033a;

    public h(t3.b bVar) {
        this.f28033a = bVar.getString("@exprValue");
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }

    protected String a() {
        return this.f28033a;
    }

    public String toString() {
        return this.f28033a;
    }
}
