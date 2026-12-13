package C4;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f1095a = new CopyOnWriteArrayList();

    public static I4.c a(String str) {
        boolean startsWith;
        Iterator it = f1095a.iterator();
        while (it.hasNext()) {
            I4.c cVar = (I4.c) it.next();
            synchronized (cVar) {
                startsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (startsWith) {
                return cVar;
            }
        }
        throw new GeneralSecurityException(U4.e.h("No KMS client does support: ", str));
    }
}
