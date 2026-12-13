package e5;

import H1.E;
import a7.C0363a;
import androidx.lifecycle.G;
import c5.C0535d;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import g5.AbstractC0760c;
import g5.C0771n;
import j5.C0864b;
import java.lang.Thread;
import java.util.concurrent.TimeUnit;
import r2.AbstractC1195i;

/* renamed from: e5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0683b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f11575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11576b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11577c;

    public /* synthetic */ RunnableC0683b(s sVar, boolean z8, boolean z9) {
        this.f11575a = sVar;
        this.f11576b = z8;
        this.f11577c = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final s sVar = this.f11575a;
        m mVar = sVar.f11639h;
        AbstractC1195i.k(mVar == m.f11601a, "Not in disconnected state: %s", mVar);
        sVar.f11639h = m.f11602b;
        final long j9 = sVar.f11626B + 1;
        sVar.f11626B = j9;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        s3.k kVar = sVar.f11654y;
        kVar.t("Trying to fetch auth token", null, new Object[0]);
        C0363a c0363a = new C0363a(taskCompletionSource, 7);
        D0.b bVar = sVar.f11651v;
        ((C0535d) bVar.f1249b).b(this.f11576b, new b5.m(15, (C0864b) bVar.f1250c, c0363a));
        final Task task = taskCompletionSource.getTask();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        kVar.t("Trying to fetch app check token", null, new Object[0]);
        G g2 = new G(taskCompletionSource2, 8);
        D0.b bVar2 = sVar.f11652w;
        ((C0535d) bVar2.f1249b).b(this.f11577c, new b5.m(15, (C0864b) bVar2.f1250c, g2));
        final Task task2 = taskCompletionSource2.getTask();
        Task<Void> whenAll = Tasks.whenAll((Task<?>[]) new Task[]{task, task2});
        OnSuccessListener<? super Void> onSuccessListener = new OnSuccessListener() { // from class: e5.d
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                s sVar2 = s.this;
                long j10 = sVar2.f11626B;
                long j11 = j9;
                s3.k kVar2 = sVar2.f11654y;
                if (j11 != j10) {
                    kVar2.t("Ignoring getToken result, because this was not the latest attempt.", null, new Object[0]);
                    return;
                }
                m mVar2 = sVar2.f11639h;
                m mVar3 = m.f11602b;
                if (mVar2 != mVar3) {
                    if (mVar2 == m.f11601a) {
                        kVar2.t("Not opening connection after token refresh, because connection was set to disconnected", null, new Object[0]);
                        return;
                    }
                    return;
                }
                kVar2.t("Successfully fetched token, opening connection", null, new Object[0]);
                String str = (String) task.getResult();
                String str2 = (String) task2.getResult();
                m mVar4 = sVar2.f11639h;
                AbstractC1195i.k(mVar4 == mVar3, "Trying to open network connection while in the wrong state: %s", mVar4);
                if (str == null) {
                    C0771n c0771n = sVar2.f11632a;
                    c0771n.getClass();
                    c0771n.t(AbstractC0760c.f12173c, Boolean.FALSE);
                }
                sVar2.f11646q = str;
                sVar2.f11648s = str2;
                sVar2.f11639h = m.f11603c;
                E e9 = new E(sVar2.f11650u, sVar2.f11633b, sVar2.f11634c, sVar2, sVar2.f11625A, str2);
                sVar2.f11638g = e9;
                s3.k kVar3 = (s3.k) e9.f2523f;
                if (kVar3.N()) {
                    kVar3.t("Opening a connection", null, new Object[0]);
                }
                x xVar = (x) e9.f2521d;
                b5.m mVar5 = xVar.f11664a;
                p5.c cVar = (p5.c) mVar5.f9451b;
                try {
                    cVar.c();
                } catch (p5.d e10) {
                    x xVar2 = (x) mVar5.f9452c;
                    boolean N8 = xVar2.f11673j.N();
                    s3.k kVar4 = xVar2.f11673j;
                    if (N8) {
                        kVar4.t("Error connecting", e10, new Object[0]);
                    }
                    cVar.a();
                    try {
                        p5.g gVar = cVar.f14955g;
                        if (gVar.f14973g.getState() != Thread.State.NEW) {
                            gVar.f14973g.join();
                        }
                        cVar.f14959k.join();
                    } catch (InterruptedException e11) {
                        kVar4.z("Interrupted while shutting down websocket threads", e11);
                    }
                }
                xVar.f11671h = xVar.f11672i.schedule(new v(xVar, 0), 30000L, TimeUnit.MILLISECONDS);
            }
        };
        C0864b c0864b = sVar.f11653x;
        whenAll.addOnSuccessListener(c0864b, onSuccessListener).addOnFailureListener(c0864b, new OnFailureListener() { // from class: e5.e
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                s sVar2 = s.this;
                long j10 = sVar2.f11626B;
                long j11 = j9;
                s3.k kVar2 = sVar2.f11654y;
                if (j11 != j10) {
                    kVar2.t("Ignoring getToken error, because this was not the latest attempt.", null, new Object[0]);
                    return;
                }
                sVar2.f11639h = m.f11601a;
                kVar2.t("Error fetching token: " + exc, null, new Object[0]);
                sVar2.p();
            }
        });
    }
}
