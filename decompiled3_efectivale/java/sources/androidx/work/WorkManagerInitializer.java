package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import androidx.work.Configuration;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
