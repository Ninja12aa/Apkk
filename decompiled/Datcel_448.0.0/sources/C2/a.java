package C2;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1052b;

    /* renamed from: a, reason: collision with root package name */
    public static final a f1051a = new a();

    /* renamed from: c, reason: collision with root package name */
    public static HashSet f1053c = new HashSet();

    public static final void a(Bundle bundle) {
        if (O2.a.b(a.class)) {
            return;
        }
        try {
            if (f1052b && bundle != null) {
                Iterator it = f1053c.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, a.class);
        }
    }
}
