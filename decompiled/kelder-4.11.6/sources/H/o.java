package H;

import android.graphics.Typeface;
import android.widget.TextView;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1759S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f1760T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f1761U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f1762V;

    public o(p pVar, int i5, ListenableFuture listenableFuture) {
        this.f1762V = pVar;
        this.f1760T = i5;
        this.f1761U = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.concurrent.futures.k kVar;
        ArrayList arrayList;
        int decrementAndGet;
        switch (this.f1759S) {
            case 0:
                int i5 = this.f1760T;
                ListenableFuture listenableFuture = (ListenableFuture) this.f1761U;
                p pVar = (p) this.f1762V;
                AtomicInteger atomicInteger = pVar.f1766V;
                ArrayList arrayList2 = pVar.f1764T;
                boolean isDone = pVar.isDone();
                boolean z2 = pVar.f1765U;
                if (isDone || arrayList2 == null) {
                    v0.e.g(z2, "Future was done before all dependencies completed");
                    return;
                }
                try {
                    try {
                        try {
                            try {
                                v0.e.g(listenableFuture.isDone(), "Tried to set value from future which is not done");
                                arrayList2.set(i5, l.d(listenableFuture));
                                decrementAndGet = atomicInteger.decrementAndGet();
                                v0.e.g(decrementAndGet >= 0, "Less than 0 remaining futures");
                            } catch (ExecutionException e6) {
                                if (z2) {
                                    pVar.f1768X.d(e6.getCause());
                                }
                                int decrementAndGet2 = atomicInteger.decrementAndGet();
                                v0.e.g(decrementAndGet2 >= 0, "Less than 0 remaining futures");
                                if (decrementAndGet2 != 0) {
                                    return;
                                }
                                ArrayList arrayList3 = pVar.f1764T;
                                if (arrayList3 != null) {
                                    kVar = pVar.f1768X;
                                    arrayList = new ArrayList(arrayList3);
                                }
                            }
                        } catch (CancellationException unused) {
                            if (z2) {
                                pVar.cancel(false);
                            }
                            int decrementAndGet3 = atomicInteger.decrementAndGet();
                            v0.e.g(decrementAndGet3 >= 0, "Less than 0 remaining futures");
                            if (decrementAndGet3 != 0) {
                                return;
                            }
                            ArrayList arrayList4 = pVar.f1764T;
                            if (arrayList4 != null) {
                                kVar = pVar.f1768X;
                                arrayList = new ArrayList(arrayList4);
                            }
                        }
                    } catch (Error e7) {
                        pVar.f1768X.d(e7);
                        int decrementAndGet4 = atomicInteger.decrementAndGet();
                        v0.e.g(decrementAndGet4 >= 0, "Less than 0 remaining futures");
                        if (decrementAndGet4 != 0) {
                            return;
                        }
                        ArrayList arrayList5 = pVar.f1764T;
                        if (arrayList5 != null) {
                            kVar = pVar.f1768X;
                            arrayList = new ArrayList(arrayList5);
                        }
                    } catch (RuntimeException e8) {
                        if (z2) {
                            pVar.f1768X.d(e8);
                        }
                        int decrementAndGet5 = atomicInteger.decrementAndGet();
                        v0.e.g(decrementAndGet5 >= 0, "Less than 0 remaining futures");
                        if (decrementAndGet5 != 0) {
                            return;
                        }
                        ArrayList arrayList6 = pVar.f1764T;
                        if (arrayList6 != null) {
                            kVar = pVar.f1768X;
                            arrayList = new ArrayList(arrayList6);
                        }
                    }
                    if (decrementAndGet == 0) {
                        ArrayList arrayList7 = pVar.f1764T;
                        if (arrayList7 != null) {
                            kVar = pVar.f1768X;
                            arrayList = new ArrayList(arrayList7);
                            kVar.b(arrayList);
                            return;
                        }
                        v0.e.g(pVar.isDone(), null);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    int decrementAndGet6 = atomicInteger.decrementAndGet();
                    v0.e.g(decrementAndGet6 >= 0, "Less than 0 remaining futures");
                    if (decrementAndGet6 == 0) {
                        ArrayList arrayList8 = pVar.f1764T;
                        if (arrayList8 != null) {
                            pVar.f1768X.b(new ArrayList(arrayList8));
                        } else {
                            v0.e.g(pVar.isDone(), null);
                        }
                    }
                    throw th;
                }
            default:
                ((TextView) this.f1761U).setTypeface((Typeface) this.f1762V, this.f1760T);
                return;
        }
    }

    public o(TextView textView, Typeface typeface, int i5) {
        this.f1761U = textView;
        this.f1762V = typeface;
        this.f1760T = i5;
    }
}
