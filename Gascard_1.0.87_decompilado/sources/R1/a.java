package R1;

import G5.i;
import O1.c;
import O2.AbstractC0196e1;
import O2.AbstractC0206f1;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import t1.J;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f3920a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3921b;

    public static final void a(Throwable th, Object obj) {
        i.f("o", obj);
        if (f3921b) {
            f3920a.add(obj);
            s sVar = s.f12996a;
            if (J.c()) {
                AbstractC0196e1.a(th);
                AbstractC0206f1.b(th, c.CrashShield).b();
            }
        }
    }

    public static final boolean b(Object obj) {
        i.f("o", obj);
        return f3920a.contains(obj);
    }
}
