package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import androidx.work.Configuration;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements Initializer<p> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4934a = i.f("WrkMgrInitializer");

    @Override // androidx.startup.Initializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public p create(Context context) {
        i.c().a(f4934a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        p.g(context, new Configuration.b().a());
        return p.f(context);
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
