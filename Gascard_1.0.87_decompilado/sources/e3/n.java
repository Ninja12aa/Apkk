package e3;

import B.AbstractC0025m0;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import k3.C1372c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f7339a = new CopyOnWriteArrayList();

    public static C1372c a(String str) {
        boolean startsWith;
        Iterator it = f7339a.iterator();
        while (it.hasNext()) {
            C1372c c1372c = (C1372c) it.next();
            synchronized (c1372c) {
                startsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (startsWith) {
                return c1372c;
            }
        }
        throw new GeneralSecurityException(AbstractC0025m0.C("No KMS client does support: ", str));
    }
}
