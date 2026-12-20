package com.genexus.android.core.application;

import aa.g;
import aa.k;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.n;
import androidx.work.v;
import androidx.work.w;
import u3.g0;
import y3.n2;
import y3.x0;

/* loaded from: classes.dex */
public abstract class ApplicationTrimCacheHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6659a = new a(null);

    public static final class OneTimeTrimCacheWorker extends Worker {

        /* renamed from: f, reason: collision with root package name */
        private final Context f6660f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneTimeTrimCacheWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            k.f(context, "context");
            k.f(workerParameters, "workerParams");
            this.f6660f = context;
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            g0.f34465j.b("TrimCache Work Started");
            n2.a();
            x0.B();
            x0.C(this.f6660f.getCacheDir());
            g0.f34465j.b("TrimCache Work Finish");
            ListenableWorker.a c10 = ListenableWorker.a.c();
            k.e(c10, "success()");
            return c10;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a() {
            g0.f34465j.b("TrimCache Work add to run");
            w b10 = ((n.a) new n.a(OneTimeTrimCacheWorker.class).a("one-time-trim-cache")).b();
            k.e(b10, "Builder(OneTimeTrimCache…\n                .build()");
            v.g(g0.f34456a.i()).c((n) b10);
        }
    }
}
