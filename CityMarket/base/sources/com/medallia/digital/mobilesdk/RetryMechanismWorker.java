package com.medallia.digital.mobilesdk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public class RetryMechanismWorker extends Worker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24286d = 90;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<C2622w2> f24287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CountDownLatch f24288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.k.a[] f24289c;

    public class a implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2622w2 f24290a;

        public a(C2622w2 c2622w2) {
            this.f24290a = c2622w2;
        }

        private void a(C2622w2 c2622w2) {
            RetryMechanismWorker.this.f24287a.remove(c2622w2);
            if (!RetryMechanismWorker.this.f24287a.isEmpty()) {
                RetryMechanismWorker retryMechanismWorker = RetryMechanismWorker.this;
                retryMechanismWorker.a((C2622w2) retryMechanismWorker.f24287a.poll());
            } else {
                Broadcasts.i.a(Broadcasts.i.a.submitFeedback);
                RetryMechanismWorker.this.a((C2622w2) null);
                RetryMechanismWorker.this.f24289c[0] = new androidx.work.k.a.c();
                RetryMechanismWorker.this.f24288b.countDown();
            }
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J1.c("Stored Media feedback failed to submit. MediaFeedback UUID: " + this.f24290a.b());
            a(this.f24290a);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            J1.b("Stored Media feedback was submitted successfully. MediaFeedback UUID: " + this.f24290a.b());
            a(this.f24290a);
        }
    }

    public RetryMechanismWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f24287a = new LinkedList();
        this.f24288b = new CountDownLatch(1);
        this.f24289c = new androidx.work.k.a[]{new androidx.work.k.a.b()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.work.k.a a(C2622w2 c2622w2) {
        if (c2622w2 == null) {
            this.f24289c[0] = new androidx.work.k.a.c();
            return this.f24289c[0];
        }
        C2541i0.a().a(c2622w2);
        c2622w2.i();
        C2555k2.f().a(c2622w2, (C2607t2) null, Boolean.FALSE, new a(c2622w2));
        try {
            this.f24288b.await();
        } catch (InterruptedException e10) {
            J1.c(e10.getMessage());
        }
        return this.f24289c[0];
    }

    public androidx.work.k.a a() {
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.MediaFeedback, new Object[0]);
        ArrayList<? extends A> arrayListC2 = C2541i0.a().c(A.a.WorkerManager, new Object[0]);
        if (arrayListC == null || arrayListC.isEmpty()) {
            this.f24288b.countDown();
        } else {
            if (arrayListC2 != null && !arrayListC2.isEmpty()) {
                int size = arrayListC.size();
                int i10 = 0;
                while (i10 < size) {
                    A a10 = arrayListC.get(i10);
                    i10++;
                    C2622w2 c2622w2 = (C2622w2) a10;
                    int size2 = arrayListC2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        A a11 = arrayListC2.get(i11);
                        i11++;
                        if (c2622w2.d().equals(((t4) a11).a())) {
                            J1.b("Removed Feedback: " + ((C2622w2) arrayListC.get(0)).d());
                            arrayListC.remove(c2622w2);
                            N1.C cB = N1.C.b(S1.c().b());
                            UUID id2 = getId();
                            cB.getClass();
                            cB.f4884d.a(new W1.b(cB, id2));
                        }
                    }
                }
            }
            if (!arrayListC.isEmpty()) {
                J1.b("Loaded Feedback: " + ((C2622w2) arrayListC.get(0)).d());
                AnalyticsBridge.getInstance().reportMediaFeedbackRetryMechanismEvent(arrayListC.size());
                this.f24287a.addAll(arrayListC);
                C2541i0.a().a(A.a.MediaFeedback, Long.valueOf(System.currentTimeMillis() - 7776000000L));
                return a(this.f24287a.poll());
            }
            this.f24288b.countDown();
        }
        try {
            this.f24288b.await();
        } catch (InterruptedException e10) {
            J1.c(e10.getMessage());
        }
        return new androidx.work.k.a.c();
    }

    @Override // androidx.work.Worker
    @NonNull
    public androidx.work.k.a doWork() {
        return a();
    }
}
