package com.google.firebase.analytics.connector.internal;

import K7.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1624e6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import p183l7.f;
import p213n7.a;
import p213n7.c;
import p261q7.b;
import p261q7.i;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static a lambda$getComponents$0(b bVar) {
        f fVar = (f) bVar.get(f.class);
        Context context = (Context) bVar.get(Context.class);
        d dVar = (d) bVar.get(d.class);
        C3247p.h(fVar);
        C3247p.h(context);
        C3247p.h(dVar);
        C3247p.h(context.getApplicationContext());
        if (c.f33666c == null) {
            synchronized (c.class) {
                try {
                    if (c.f33666c == null) {
                        Bundle bundle = new Bundle(1);
                        if ("[DEFAULT]".equals(fVar.getName())) {
                            dVar.c(new Executor() { // from class: n7.e
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new K7.b() { // from class: n7.d
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // K7.b
                                public final void a(K7.a aVar) {
                                    boolean z10 = ((p183l7.b) aVar.f4228b).f33061a;
                                    synchronized (c.class) {
                                        c cVar = c.f33666c;
                                        C3247p.h(cVar);
                                        C1860s6 c1860s6 = cVar.f33667a.f19461a;
                                        c1860s6.getClass();
                                        c1860s6.a(new C1624e6(c1860s6, z10));
                                    }
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", fVar.k());
                        }
                        c.f33666c = new c(C1860s6.c(context, bundle).f18338c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c.f33666c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<p261q7.a<?>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(a.class);
        bVarA.a(i.e(f.class));
        bVarA.a(i.e(Context.class));
        bVarA.a(i.e(d.class));
        bVarA.c(new p261q7.d() { // from class: o7.a
            @Override // p261q7.d
            public final /* synthetic */ Object create(b bVar) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(bVar);
            }
        });
        bVarA.d(2);
        return Arrays.asList(bVarA.b(), W7.f.a("fire-analytics", "24.0.0"));
    }
}
