package e3;

import B.AbstractC0025m0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0924c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f7321a = new byte[0];

    public static j a(String str) {
        Map unmodifiableMap;
        AtomicReference atomicReference = s.f7349a;
        synchronized (s.class) {
            unmodifiableMap = Collections.unmodifiableMap(s.f7352d);
        }
        j jVar = (j) unmodifiableMap.get(str);
        if (jVar != null) {
            return jVar;
        }
        throw new GeneralSecurityException(AbstractC0025m0.C("cannot find key template: ", str));
    }
}
