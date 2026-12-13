package Y4;

import X4.C0316p;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import java.util.HashMap;
import java.util.Map;
import x3.C1439a;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final C1439a f8020a = new C1439a("GetTokenResultFactory", new String[0]);

    public static C0316p a(String str) {
        Map hashMap;
        try {
            hashMap = AbstractC0344w.b(str);
        } catch (zzaag e9) {
            f8020a.b("Error parsing token claims", e9, new Object[0]);
            hashMap = new HashMap();
        }
        C0316p c0316p = new C0316p();
        c0316p.f7563a = str;
        c0316p.f7564b = hashMap;
        return c0316p;
    }
}
