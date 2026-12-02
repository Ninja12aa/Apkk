package m3;

import e3.AbstractC0924c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements e3.r {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f11752a = Logger.getLogger(r.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f11753b = {0};

    /* renamed from: c, reason: collision with root package name */
    public static final r f11754c = new Object();

    @Override // e3.r
    public final Class a() {
        return e3.o.class;
    }

    @Override // e3.r
    public final Object b(e3.m mVar) {
        byte[] copyOf;
        Iterator it = ((ConcurrentMap) mVar.f7337M).values().iterator();
        while (it.hasNext()) {
            for (e3.p pVar : (List) it.next()) {
                AbstractC0924c abstractC0924c = pVar.f7347h;
                if (abstractC0924c instanceof p) {
                    p pVar2 = (p) abstractC0924c;
                    byte[] bArr = pVar.f7342c;
                    if (bArr == null) {
                        copyOf = null;
                    } else {
                        copyOf = Arrays.copyOf(bArr, bArr.length);
                    }
                    C1668a a6 = C1668a.a(copyOf);
                    if (!a6.equals(pVar2.b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + pVar2.c() + " has wrong output prefix (" + pVar2.b() + ") instead of (" + a6 + ")");
                    }
                }
            }
        }
        return new q(mVar);
    }

    @Override // e3.r
    public final Class c() {
        return e3.o.class;
    }
}
