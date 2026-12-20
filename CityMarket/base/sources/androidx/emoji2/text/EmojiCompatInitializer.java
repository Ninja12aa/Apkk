package androidx.emoji2.text;

import A0.l;
import O.RunnableC0950a;
import android.content.Context;
import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements p335v1.b<Boolean> {

    public static class a extends d.c {
        public a(Context context) {
            super(new b(context));
            this.f14859b = 1;
        }
    }

    public static class b implements d.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14839a;

        public b(Context context) {
            this.f14839a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.d.h
        public final void a(@NonNull d.i iVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new U0.a("EmojiCompatInitializer"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new RunnableC0950a(3, this, iVar, threadPoolExecutor));
        }
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                int i10 = l.f77a;
                Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                if (d.f14845k != null) {
                    d.a().d();
                }
            } finally {
                int i11 = l.f77a;
                Trace.endSection();
            }
        }
    }

    @Override // p335v1.b
    @NonNull
    public final List<Class<? extends p335v1.b<?>>> a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p335v1.b
    @NonNull
    public final Boolean b(@NonNull Context context) {
        Object objB;
        d.c(new a(context));
        p335v1.a aVarC = p335v1.a.c(context);
        aVarC.getClass();
        synchronized (p335v1.a.f36619e) {
            try {
                objB = aVarC.f36620a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Lifecycle lifecycle = ((InterfaceC1494q) objB).getLifecycle();
        lifecycle.a(new U0.c(this, lifecycle));
        return Boolean.TRUE;
    }
}
