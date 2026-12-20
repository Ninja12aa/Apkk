package y3;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class u1 implements u3.w {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36348a;

    public u1(Context context) {
        this.f36348a = context;
    }

    private SharedPreferences f(String str) {
        return this.f36348a.getSharedPreferences(str, 0);
    }

    @Override // u3.w
    public u3.c a() {
        return e(null, null);
    }

    @Override // u3.w
    public u3.c b(String str) {
        return new c(f(str));
    }

    @Override // u3.w
    public u3.c c(String str) {
        return e(null, str);
    }

    @Override // u3.w
    public u3.c d(e3.z zVar) {
        return e(zVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u3.c e(e3.z zVar, String str) {
        String str2;
        if (zVar == null) {
            if (!u3.g0.f34456a.n()) {
                zVar = u3.g0.f34456a.get();
                str2 = zVar.getName() + zVar.e();
                if (u3.g0.f34473r.i(str)) {
                    str2 = str2 + "." + str;
                }
                return new c(f(str2), zVar);
            }
            u3.g0.f34456a.u();
            zVar = null;
        }
        str2 = l3.i.h(zVar);
        if (u3.g0.f34473r.i(str)) {
        }
        return new c(f(str2), zVar);
    }
}
