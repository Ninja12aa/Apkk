package h2;

import java.util.ArrayList;
import java.util.HashMap;
import q2.C1156a;

/* renamed from: h2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0779a extends HashMap {
    public C0779a(C1156a c1156a) {
        put("token", c1156a.f15483e);
        put("userId", c1156a.f15487v);
        put("expires", Long.valueOf(c1156a.f15479a.getTime()));
        put("applicationId", c1156a.f15486u);
        put("lastRefresh", Long.valueOf(c1156a.f15485t.getTime()));
        put("isExpired", Boolean.valueOf(c1156a.a()));
        put("grantedPermissions", new ArrayList(c1156a.f15480b));
        put("declinedPermissions", new ArrayList(c1156a.f15481c));
        put("dataAccessExpirationTime", Long.valueOf(c1156a.f15488w.getTime()));
    }
}
