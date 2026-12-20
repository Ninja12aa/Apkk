package androidx.work;

import android.content.Context;
import androidx.work.b;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements v0.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4964a = l.f("WrkMgrInitializer");

    @Override // v0.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v a(Context context) {
        l.c().a(f4964a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        v.h(context, new b.C0085b().a());
        return v.g(context);
    }

    @Override // v0.a
    public List dependencies() {
        return Collections.emptyList();
    }
}
