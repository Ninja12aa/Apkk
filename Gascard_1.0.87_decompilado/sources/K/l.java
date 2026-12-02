package K;

import android.graphics.Typeface;
import android.widget.TextView;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1615H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ int f1616L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f1617M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f1618Q;

    public l(m mVar, int i6, InterfaceFutureC0908a interfaceFutureC0908a) {
        this.f1618Q = mVar;
        this.f1616L = i6;
        this.f1617M = interfaceFutureC0908a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0.i iVar;
        ArrayList arrayList;
        int decrementAndGet;
        switch (this.f1615H) {
            case 0:
                m mVar = (m) this.f1618Q;
                int i6 = this.f1616L;
                InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) this.f1617M;
                boolean z3 = mVar.f1621M;
                AtomicInteger atomicInteger = mVar.f1622Q;
                ArrayList arrayList2 = mVar.f1620L;
                if (!mVar.isDone() && arrayList2 != null) {
                    boolean z4 = true;
                    try {
                        try {
                            try {
                                try {
                                    AbstractC1394c.f("Tried to set value from future which is not done", interfaceFutureC0908a.isDone());
                                    arrayList2.set(i6, i.b(interfaceFutureC0908a));
                                    decrementAndGet = atomicInteger.decrementAndGet();
                                    if (decrementAndGet < 0) {
                                        z4 = false;
                                    }
                                    AbstractC1394c.f("Less than 0 remaining futures", z4);
                                } catch (ExecutionException e5) {
                                    if (z3) {
                                        mVar.f1624Y.b(e5.getCause());
                                    }
                                    int decrementAndGet2 = atomicInteger.decrementAndGet();
                                    if (decrementAndGet2 < 0) {
                                        z4 = false;
                                    }
                                    AbstractC1394c.f("Less than 0 remaining futures", z4);
                                    if (decrementAndGet2 == 0) {
                                        ArrayList arrayList3 = mVar.f1620L;
                                        if (arrayList3 != null) {
                                            iVar = mVar.f1624Y;
                                            arrayList = new ArrayList(arrayList3);
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            } catch (CancellationException unused) {
                                if (z3) {
                                    mVar.cancel(false);
                                }
                                int decrementAndGet3 = atomicInteger.decrementAndGet();
                                if (decrementAndGet3 < 0) {
                                    z4 = false;
                                }
                                AbstractC1394c.f("Less than 0 remaining futures", z4);
                                if (decrementAndGet3 == 0) {
                                    ArrayList arrayList4 = mVar.f1620L;
                                    if (arrayList4 != null) {
                                        iVar = mVar.f1624Y;
                                        arrayList = new ArrayList(arrayList4);
                                    }
                                } else {
                                    return;
                                }
                            }
                        } catch (Error e6) {
                            mVar.f1624Y.b(e6);
                            int decrementAndGet4 = atomicInteger.decrementAndGet();
                            if (decrementAndGet4 < 0) {
                                z4 = false;
                            }
                            AbstractC1394c.f("Less than 0 remaining futures", z4);
                            if (decrementAndGet4 == 0) {
                                ArrayList arrayList5 = mVar.f1620L;
                                if (arrayList5 != null) {
                                    iVar = mVar.f1624Y;
                                    arrayList = new ArrayList(arrayList5);
                                }
                            } else {
                                return;
                            }
                        } catch (RuntimeException e7) {
                            if (z3) {
                                mVar.f1624Y.b(e7);
                            }
                            int decrementAndGet5 = atomicInteger.decrementAndGet();
                            if (decrementAndGet5 < 0) {
                                z4 = false;
                            }
                            AbstractC1394c.f("Less than 0 remaining futures", z4);
                            if (decrementAndGet5 == 0) {
                                ArrayList arrayList6 = mVar.f1620L;
                                if (arrayList6 != null) {
                                    iVar = mVar.f1624Y;
                                    arrayList = new ArrayList(arrayList6);
                                }
                            } else {
                                return;
                            }
                        }
                        if (decrementAndGet == 0) {
                            ArrayList arrayList7 = mVar.f1620L;
                            if (arrayList7 != null) {
                                iVar = mVar.f1624Y;
                                arrayList = new ArrayList(arrayList7);
                                iVar.a(arrayList);
                                return;
                            }
                            AbstractC1394c.f(null, mVar.isDone());
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        int decrementAndGet6 = atomicInteger.decrementAndGet();
                        if (decrementAndGet6 < 0) {
                            z4 = false;
                        }
                        AbstractC1394c.f("Less than 0 remaining futures", z4);
                        if (decrementAndGet6 == 0) {
                            ArrayList arrayList8 = mVar.f1620L;
                            if (arrayList8 != null) {
                                mVar.f1624Y.a(new ArrayList(arrayList8));
                            } else {
                                AbstractC1394c.f(null, mVar.isDone());
                            }
                        }
                        throw th;
                    }
                }
                AbstractC1394c.f("Future was done before all dependencies completed", z3);
                return;
            default:
                ((TextView) this.f1617M).setTypeface((Typeface) this.f1618Q, this.f1616L);
                return;
        }
    }

    public l(TextView textView, Typeface typeface, int i6) {
        this.f1617M = textView;
        this.f1618Q = typeface;
        this.f1616L = i6;
    }
}
