package androidx.work;

import N1.C;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements p335v1.b<WorkManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16025a = l.g("WrkMgrInitializer");

    @Override // p335v1.b
    @NonNull
    public final List<Class<? extends p335v1.b<?>>> a() {
        return Collections.emptyList();
    }

    @Override // p335v1.b
    @NonNull
    public final WorkManager b(@NonNull Context context) {
        l.e().a(f16025a, "Initializing WorkManager with default configuration.");
        C.c(context, new b(new b.a()));
        return C.b(context);
    }
}
