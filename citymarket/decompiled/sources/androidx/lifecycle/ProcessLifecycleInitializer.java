package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.x;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements v0.a {
    @Override // v0.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o a(Context context) {
        aa.k.f(context, "context");
        androidx.startup.a e10 = androidx.startup.a.e(context);
        aa.k.e(e10, "getInstance(context)");
        if (!e10.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        l.a(context);
        x.b bVar = x.f3946i;
        bVar.b(context);
        return bVar.a();
    }

    @Override // v0.a
    public List dependencies() {
        return o9.o.h();
    }
}
