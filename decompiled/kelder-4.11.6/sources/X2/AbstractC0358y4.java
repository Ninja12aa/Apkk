package X2;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import k4.InterfaceC1508d;

/* renamed from: X2.y4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0358y4 implements InterfaceC1508d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4026S = 1;

    public abstract Object a(String str);

    public abstract String b();

    public boolean c() {
        return Boolean.TRUE.equals(a("noResult"));
    }

    public abstract InterfaceC1508d d();

    @Override // k4.InterfaceC1508d
    public void e(Serializable serializable) {
        d().e(serializable);
    }

    public j4.p f() {
        return new j4.p((String) a("sql"), (List) a("arguments"));
    }

    public abstract boolean g();

    @Override // k4.InterfaceC1508d
    public void i(String str, HashMap hashMap) {
        d().i(str, hashMap);
    }

    public String toString() {
        switch (this.f4026S) {
            case 1:
                return b() + " " + ((String) a("sql")) + " " + ((List) a("arguments"));
            default:
                return super.toString();
        }
    }
}
