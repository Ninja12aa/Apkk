package androidx.emoji2.text;

import H0.i;
import H0.j;
import H0.l;
import H0.r;
import android.content.Context;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.InterfaceC0695u;
import androidx.lifecycle.ProcessLifecycleInitializer;
import c1.C0738a;
import c1.InterfaceC0739b;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC0739b {
    @Override // c1.InterfaceC0739b
    public final Object a(Context context) {
        Object obj;
        r rVar = new r(new l(context, 0));
        rVar.f1809b = 1;
        if (i.f1776k == null) {
            synchronized (i.j) {
                try {
                    if (i.f1776k == null) {
                        i.f1776k = new i(rVar);
                    }
                } finally {
                }
            }
        }
        C0738a c6 = C0738a.c(context);
        c6.getClass();
        synchronized (C0738a.f6529e) {
            try {
                obj = c6.f6530a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c6.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        AbstractC0691p lifecycle = ((InterfaceC0695u) obj).getLifecycle();
        lifecycle.a(new j(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // c1.InterfaceC0739b
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
