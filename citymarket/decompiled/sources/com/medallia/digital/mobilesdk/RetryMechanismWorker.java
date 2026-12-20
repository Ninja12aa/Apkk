package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.Intent;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.medallia.digital.mobilesdk.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public class RetryMechanismWorker extends Worker {

    /* renamed from: d, reason: collision with root package name */
    private static final int f22943d = 90;

    /* renamed from: a, reason: collision with root package name */
    private final Queue<c5> f22944a;

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f22945b;

    /* renamed from: c, reason: collision with root package name */
    private final ListenableWorker.a[] f22946c;

    class a implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c5 f22947a;

        a(c5 c5Var) {
            this.f22947a = c5Var;
        }

        private void a(c5 c5Var) {
            RetryMechanismWorker.this.f22944a.remove(c5Var);
            if (!RetryMechanismWorker.this.f22944a.isEmpty()) {
                RetryMechanismWorker retryMechanismWorker = RetryMechanismWorker.this;
                retryMechanismWorker.a((c5) retryMechanismWorker.f22944a.poll());
            } else {
                o4.a(g4.c().b()).a(new Intent("com.medallia.digital.mobilesdk.sync_userjourney_action"));
                RetryMechanismWorker.this.a((c5) null);
                RetryMechanismWorker.this.f22946c[0] = ListenableWorker.a.c();
                RetryMechanismWorker.this.f22945b.countDown();
            }
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c("Stored Media feedback failed to submit. MediaFeedback UUID: " + this.f22947a.b());
            a(this.f22947a);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            z3.b("Stored Media feedback was submitted successfully. MediaFeedback UUID: " + this.f22947a.b());
            a(this.f22947a);
        }
    }

    public RetryMechanismWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f22944a = new LinkedList();
        this.f22945b = new CountDownLatch(1);
        this.f22946c = new ListenableWorker.a[]{ListenableWorker.a.b()};
    }

    protected ListenableWorker.a a() {
        ArrayList<? extends a0> c10 = e1.a().c(a0.a.MediaFeedback, new Object[0]);
        ArrayList<? extends a0> c11 = e1.a().c(a0.a.WorkerManager, new Object[0]);
        if (c10 != null && !c10.isEmpty()) {
            if (c11 != null && !c11.isEmpty()) {
                Iterator<? extends a0> it = c10.iterator();
                while (it.hasNext()) {
                    c5 c5Var = (c5) it.next();
                    Iterator<? extends a0> it2 = c11.iterator();
                    while (it2.hasNext()) {
                        if (c5Var.d().equals(((w8) it2.next()).a())) {
                            z3.b("Removed Feedback: " + ((c5) c10.get(0)).d());
                            c10.remove(c5Var);
                            androidx.work.v.g(g4.c().b()).b(getId());
                        }
                    }
                }
            }
            if (!c10.isEmpty()) {
                z3.b("Loaded Feedback: " + ((c5) c10.get(0)).d());
                AnalyticsBridge.getInstance().reportMediaFeedbackRetryMechanismEvent(c10.size());
                this.f22944a.addAll(c10);
                e1.a().a(a0.a.MediaFeedback, Long.valueOf(System.currentTimeMillis() - 7776000000L));
                return a(this.f22944a.poll());
            }
        }
        this.f22945b.countDown();
        try {
            this.f22945b.await();
        } catch (InterruptedException e10) {
            z3.c(e10.getMessage());
        }
        return ListenableWorker.a.c();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        return a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ListenableWorker.a a(c5 c5Var) {
        if (c5Var == null) {
            this.f22946c[0] = ListenableWorker.a.c();
            return this.f22946c[0];
        }
        e1.a().a(c5Var);
        c5Var.i();
        q4.h().a(c5Var, (z4) null, Boolean.FALSE, new a(c5Var));
        try {
            this.f22945b.await();
        } catch (InterruptedException e10) {
            z3.c(e10.getMessage());
        }
        return this.f22946c[0];
    }
}
