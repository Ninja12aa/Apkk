package m6;

import h2.p0;
import h2.s0;
import h2.u0;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public s0 f31119a = h2.b.p();

    public String c() {
        return "DEFAULT";
    }

    public Object[] d(int i10, u0 u0Var, int i11, p0 p0Var, Object[] objArr) {
        return null;
    }

    public l e() {
        return new h();
    }

    public boolean g() {
        return false;
    }

    public void h(int i10, p pVar, Object[] objArr) {
    }

    public void i(StringBuffer stringBuffer, String str) {
        stringBuffer.append(stringBuffer.length() > 0 ? " and " : " WHERE ");
        stringBuffer.append(str);
    }
}
