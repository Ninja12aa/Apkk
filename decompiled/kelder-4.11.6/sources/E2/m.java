package E2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1362S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final int f1363T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f1364U;

    public m(n nVar, int i5) {
        this.f1363T = i5;
        Objects.requireNonNull(nVar);
        this.f1364U = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1362S) {
            case 0:
                ((n) this.f1364U).b(this.f1363T);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f1364U;
                int size = arrayList.size();
                int i5 = 0;
                if (this.f1363T == 1) {
                    while (i5 < size) {
                        ((H0.g) arrayList.get(i5)).b();
                        i5++;
                    }
                    break;
                } else {
                    while (i5 < size) {
                        ((H0.g) arrayList.get(i5)).a();
                        i5++;
                    }
                    break;
                }
            default:
                try {
                    Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
                } catch (InterruptedException unused) {
                }
                ((y3.c) this.f1364U).E(this.f1363T);
                break;
        }
    }

    public m(y3.c cVar, int i5) {
        this.f1364U = cVar;
        this.f1363T = i5;
    }

    public m(List list, int i5, Throwable th) {
        v0.e.f(list, "initCallbacks cannot be null");
        this.f1364U = new ArrayList(list);
        this.f1363T = i5;
    }
}
