package androidx.emoji2.text;

import O0.a;
import O0.b;
import android.content.Context;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.InterfaceC0722u;
import androidx.lifecycle.ProcessLifecycleInitializer;
import io.flutter.plugins.googlemaps.r;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import w0.C1863i;
import w0.C1864j;
import w0.o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // O0.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // O0.b
    public final Object b(Context context) {
        Object obj;
        o oVar = new o(new r(context, 20));
        oVar.f13904b = 1;
        if (C1863i.f13881k == null) {
            synchronized (C1863i.j) {
                try {
                    if (C1863i.f13881k == null) {
                        C1863i.f13881k = new C1863i(oVar);
                    }
                } finally {
                }
            }
        }
        a c6 = a.c(context);
        c6.getClass();
        synchronized (a.f2280e) {
            try {
                obj = c6.f2281a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c6.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        C0724w a6 = ((InterfaceC0722u) obj).a();
        a6.a(new C1864j(this, a6));
        return Boolean.TRUE;
    }
}
