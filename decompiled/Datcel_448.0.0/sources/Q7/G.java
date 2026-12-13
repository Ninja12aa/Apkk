package Q7;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final J f5524a;

    static {
        String str;
        J j9;
        int i9 = V7.w.f7156a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            X7.e eVar = M.f5529a;
            R7.e eVar2 = V7.o.f7148a;
            R7.e eVar3 = eVar2.f5852e;
            j9 = eVar2;
            if (eVar2 == null) {
                j9 = F.f5521w;
            }
        } else {
            j9 = F.f5521w;
        }
        f5524a = j9;
    }
}
