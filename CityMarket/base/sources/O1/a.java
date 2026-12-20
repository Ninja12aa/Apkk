package O1;

import V1.r;
import androidx.work.l;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f5422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f5423b;

    public a(b bVar, r rVar) {
        this.f5423b = bVar;
        this.f5422a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVarE = l.e();
        String str = b.f5424d;
        StringBuilder sb2 = new StringBuilder("Scheduling work ");
        r rVar = this.f5422a;
        sb2.append(rVar.f8449a);
        lVarE.a(str, sb2.toString());
        this.f5423b.f5425a.f(rVar);
    }
}
