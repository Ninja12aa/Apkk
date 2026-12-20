package R;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f6442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f6443c;

    public m(k kVar, int i10, ListenableFuture listenableFuture) {
        this.f6443c = kVar;
        this.f6441a = i10;
        this.f6442b = listenableFuture;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        h0.b.a aVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i10 = this.f6441a;
        ListenableFuture listenableFuture = this.f6442b;
        k kVar = this.f6443c;
        AtomicInteger atomicInteger = kVar.f6436d;
        ArrayList arrayList7 = kVar.f6434b;
        boolean zIsDone = kVar.isDone();
        boolean z10 = kVar.f6435c;
        if (zIsDone || arrayList7 == null) {
            D0.f.g("Future was done before all dependencies completed", z10);
            return;
        }
        try {
            D0.f.g("Tried to set value from future which is not done", listenableFuture.isDone());
            arrayList7.set(i10, g.b(listenableFuture));
            int iDecrementAndGet = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet >= 0);
            if (iDecrementAndGet == 0) {
                if (arrayList6 != null) {
                    aVar = kVar.f6438f;
                    arrayList2 = new ArrayList(arrayList6);
                    aVar.a(arrayList2);
                }
            }
        } catch (ExecutionException e10) {
            if (z10) {
                kVar.f6438f.c(e10.getCause());
            }
            int iDecrementAndGet2 = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
            if (iDecrementAndGet2 == 0) {
                if (arrayList5 != null) {
                    aVar = kVar.f6438f;
                    arrayList2 = new ArrayList(arrayList5);
                }
            }
        } catch (Error e11) {
            kVar.f6438f.c(e11);
            int iDecrementAndGet3 = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
            if (iDecrementAndGet3 == 0) {
                if (arrayList4 != null) {
                    aVar = kVar.f6438f;
                    arrayList2 = new ArrayList(arrayList4);
                }
            }
        } catch (CancellationException unused) {
            if (z10) {
                kVar.cancel(false);
            }
            int iDecrementAndGet4 = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
            if (iDecrementAndGet4 == 0) {
                if (arrayList3 != null) {
                    aVar = kVar.f6438f;
                    arrayList2 = new ArrayList(arrayList3);
                }
            }
        } catch (RuntimeException e12) {
            if (z10) {
                kVar.f6438f.c(e12);
            }
            int iDecrementAndGet5 = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
            if (iDecrementAndGet5 == 0) {
                if (arrayList != null) {
                    aVar = kVar.f6438f;
                    arrayList2 = new ArrayList(arrayList);
                }
            }
        } finally {
            int iDecrementAndGet6 = atomicInteger.decrementAndGet();
            D0.f.g("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
            if (iDecrementAndGet6 == 0) {
                ArrayList arrayList8 = kVar.f6434b;
                if (arrayList8 != null) {
                    kVar.f6438f.a(new ArrayList(arrayList8));
                } else {
                    D0.f.g(null, kVar.isDone());
                }
            }
        }
    }
}
