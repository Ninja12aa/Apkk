package androidx.emoji2.text;

import Q1.a;
import Q1.b;
import android.content.Context;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.InterfaceC0408t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import g0.C0736i;
import g0.C0737j;
import g0.C0744q;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import u3.k;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // Q1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // Q1.b
    public final Object b(Context context) {
        Object obj;
        C0744q c0744q = new C0744q(new k(context, 4));
        c0744q.f4689a = 1;
        if (C0736i.f12053k == null) {
            synchronized (C0736i.f12052j) {
                try {
                    if (C0736i.f12053k == null) {
                        C0736i.f12053k = new C0736i(c0744q);
                    }
                } finally {
                }
            }
        }
        a c3 = a.c(context);
        c3.getClass();
        synchronized (a.f5418e) {
            try {
                obj = c3.f5419a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c3.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        C0410v k2 = ((InterfaceC0408t) obj).k();
        k2.a(new C0737j(this, k2));
        return Boolean.TRUE;
    }
}
