package i1;

import androidx.work.WorkerParameters;

/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private a1.j f28901a;

    /* renamed from: b, reason: collision with root package name */
    private String f28902b;

    /* renamed from: c, reason: collision with root package name */
    private WorkerParameters.a f28903c;

    public l(a1.j jVar, String str, WorkerParameters.a aVar) {
        this.f28901a = jVar;
        this.f28902b = str;
        this.f28903c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f28901a.o().k(this.f28902b, this.f28903c);
    }
}
