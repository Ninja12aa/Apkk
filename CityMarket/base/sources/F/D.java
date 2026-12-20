package F;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1817b;

    public /* synthetic */ D(int i10, ArrayList arrayList) {
        this.f1816a = i10;
        this.f1817b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        switch (this.f1816a) {
            case 0:
                ArrayList arrayList = this.f1817b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ExecutorService) it.next()).shutdownNow();
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ExecutorService) it2.next()).awaitTermination(1L, TimeUnit.SECONDS);
                }
                break;
            default:
                ArrayList transitioningViews = this.f1817b;
                Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
                androidx.fragment.app.C.c(4, transitioningViews);
                break;
        }
    }
}
