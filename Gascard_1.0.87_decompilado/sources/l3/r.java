package l3;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import o3.C1498a;
import o3.C1499b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final N2.u f11530a = new Object();

    public static void a(e3.m mVar) {
        Integer num;
        e3.g gVar;
        ArrayList arrayList = new ArrayList();
        C1498a c1498a = C1498a.f12188b;
        Iterator it = ((ConcurrentMap) mVar.f7337M).values().iterator();
        while (it.hasNext()) {
            for (e3.p pVar : (List) it.next()) {
                int i6 = g.f11508a[pVar.f7343d.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            gVar = e3.g.f7327e;
                        } else {
                            throw new IllegalStateException("Unknown key status");
                        }
                    } else {
                        gVar = e3.g.f7326d;
                    }
                } else {
                    gVar = e3.g.f7325c;
                }
                int i7 = pVar.f7345f;
                String str = pVar.f7346g;
                if (str.startsWith("type.googleapis.com/google.crypto.")) {
                    str = str.substring(34);
                }
                arrayList.add(new C1499b(gVar, i7, str, pVar.f7344e.name()));
            }
        }
        e3.p pVar2 = (e3.p) mVar.f7338Q;
        if (pVar2 != null) {
            num = Integer.valueOf(pVar2.f7345f);
        } else {
            num = null;
        }
        if (num != null) {
            try {
                int intValue = num.intValue();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((C1499b) it2.next()).f12191b == intValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e5) {
                throw new IllegalStateException(e5);
            }
        }
        Collections.unmodifiableList(arrayList);
    }
}
