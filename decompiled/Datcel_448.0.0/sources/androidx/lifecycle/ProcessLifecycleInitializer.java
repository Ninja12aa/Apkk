package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements Q1.b {
    @Override // Q1.b
    public final List a() {
        return y7.o.f17859a;
    }

    @Override // Q1.b
    public final Object b(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        Q1.a c3 = Q1.a.c(context);
        kotlin.jvm.internal.k.e(c3, "getInstance(context)");
        if (!c3.f5420b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0406q.f9110a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.k.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0405p());
        }
        H h9 = H.f9049v;
        h9.getClass();
        h9.f9054e = new Handler();
        h9.f9055f.e(EnumC0402m.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.k.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new F(h9));
        return h9;
    }
}
