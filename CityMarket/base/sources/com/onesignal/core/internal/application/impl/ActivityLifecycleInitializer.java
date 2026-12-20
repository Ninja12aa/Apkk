package com.onesignal.core.internal.application.impl;

import android.app.Application;
import android.content.Context;
import com.onesignal.common.threading.z;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p335v1.b;

/* JADX INFO: compiled from: ActivityLifecycleInitializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onesignal/core/internal/application/impl/ActivityLifecycleInitializer;", "Lv1/b;", "Ln9/e;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ActivityLifecycleInitializer implements b<e> {
    @Override // p335v1.b
    @NotNull
    public final List<Class<? extends b<?>>> a() {
        return EmptyList.f31207a;
    }

    @Override // p335v1.b
    public final e b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        z.f25743a.f(context);
        a.C0298a c0298a = a.f25769m;
        c0298a.getClass();
        a aVar = a.f25770n;
        if (aVar == null) {
            synchronized (c0298a) {
                aVar = a.f25770n;
                if (aVar == null) {
                    aVar = new a();
                    a.f25770n = aVar;
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (!aVar.f25781k) {
                aVar.f25781k = true;
                if (aVar.f25775e == null) {
                    aVar.f25775e = application;
                }
                application.registerActivityLifecycleCallbacks(aVar);
                application.registerComponentCallbacks(aVar.f25782l);
            }
        }
        return aVar;
    }
}
