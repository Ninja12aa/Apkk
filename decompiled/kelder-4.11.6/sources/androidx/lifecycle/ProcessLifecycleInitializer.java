package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import c1.C0738a;
import c1.InterfaceC0739b;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC0739b {
    @Override // c1.InterfaceC0739b
    public final Object a(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        C0738a c6 = C0738a.c(context);
        kotlin.jvm.internal.l.e(c6, "getInstance(context)");
        if (!c6.f6531b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!r.f6190a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0692q());
        }
        K k6 = K.f6124a0;
        k6.getClass();
        k6.f6129W = new Handler();
        k6.f6130X.e(EnumC0689n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new I(k6));
        return k6;
    }

    @Override // c1.InterfaceC0739b
    public final List dependencies() {
        return G4.s.f1729S;
    }
}
