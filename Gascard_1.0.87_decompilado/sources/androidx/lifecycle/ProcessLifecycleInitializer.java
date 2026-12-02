package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements O0.b {
    @Override // O0.b
    public final List a() {
        return t5.p.f13078H;
    }

    @Override // O0.b
    public final Object b(Context context) {
        G5.i.f("context", context);
        O0.a c6 = O0.a.c(context);
        G5.i.e("getInstance(context)", c6);
        if (c6.f2282b.contains(ProcessLifecycleInitializer.class)) {
            if (!r.f6051a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                G5.i.d("null cannot be cast to non-null type android.app.Application", applicationContext);
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0719q());
            }
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f6008b0;
            processLifecycleOwner.getClass();
            processLifecycleOwner.f6013X = new Handler();
            processLifecycleOwner.f6014Y.e(EnumC0716n.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            G5.i.d("null cannot be cast to non-null type android.app.Application", applicationContext2);
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new I(processLifecycleOwner));
            return processLifecycleOwner;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
