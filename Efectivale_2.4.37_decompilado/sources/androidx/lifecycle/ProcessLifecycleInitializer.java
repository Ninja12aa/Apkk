package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.n;
import androidx.startup.Initializer;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements Initializer<LifecycleOwner> {
    @Override // androidx.startup.Initializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner create(Context context) {
        s5.h.f(context, "context");
        androidx.startup.a e6 = androidx.startup.a.e(context);
        s5.h.e(e6, "getInstance(context)");
        if (e6.g(ProcessLifecycleInitializer.class)) {
            g.a(context);
            n.b bVar = n.f3805l;
            bVar.b(context);
            return bVar.a();
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return kotlin.collections.m.j();
    }
}
