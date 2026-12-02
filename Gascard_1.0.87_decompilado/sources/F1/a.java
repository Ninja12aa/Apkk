package F1;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f944b;

    /* renamed from: a, reason: collision with root package name */
    public static final a f943a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static HashSet f945c = new HashSet();

    public static final void a(Bundle bundle) {
        if (!R1.a.b(a.class)) {
            try {
                if (f944b && bundle != null) {
                    Iterator it = f945c.iterator();
                    while (it.hasNext()) {
                        bundle.remove((String) it.next());
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, a.class);
            }
        }
    }
}
