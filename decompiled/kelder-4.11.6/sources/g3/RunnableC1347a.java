package g3;

import h0.C1434e;
import java.util.Objects;

/* renamed from: g3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1347a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9416S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f9417T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f9418U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1417y f9419V;

    public RunnableC1347a(C1417y c1417y, String str, long j, int i5) {
        this.f9416S = i5;
        switch (i5) {
            case 1:
                this.f9417T = str;
                this.f9418U = j;
                Objects.requireNonNull(c1417y);
                this.f9419V = c1417y;
                break;
            default:
                this.f9417T = str;
                this.f9418U = j;
                Objects.requireNonNull(c1417y);
                this.f9419V = c1417y;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9416S) {
            case 0:
                C1417y c1417y = this.f9419V;
                c1417y.C();
                String str = this.f9417T;
                F2.C.e(str);
                C1434e c1434e = c1417y.f9808U;
                boolean isEmpty = c1434e.isEmpty();
                long j = this.f9418U;
                if (isEmpty) {
                    c1417y.f9809V = j;
                }
                Integer num = (Integer) c1434e.get(str);
                if (num == null) {
                    if (c1434e.f9899U < 100) {
                        c1434e.put(str, 1);
                        c1417y.f9807T.put(str, Long.valueOf(j));
                        break;
                    } else {
                        X x6 = ((C1396q0) c1417y.f2277S).f9713X;
                        C1396q0.i(x6);
                        x6.f9398a0.a("Too many ads visible");
                        break;
                    }
                } else {
                    c1434e.put(str, Integer.valueOf(num.intValue() + 1));
                    break;
                }
            default:
                C1417y c1417y2 = this.f9419V;
                c1417y2.C();
                String str2 = this.f9417T;
                F2.C.e(str2);
                C1434e c1434e2 = c1417y2.f9808U;
                Integer num2 = (Integer) c1434e2.get(str2);
                C1396q0 c1396q0 = (C1396q0) c1417y2.f2277S;
                if (num2 == null) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.b(str2, "Call to endAdUnitExposure for unknown ad unit id");
                    break;
                } else {
                    C1361e1 c1361e1 = c1396q0.f9719d0;
                    C1396q0.h(c1361e1);
                    C1352b1 G5 = c1361e1.G(false);
                    int intValue = num2.intValue() - 1;
                    if (intValue != 0) {
                        c1434e2.put(str2, Integer.valueOf(intValue));
                        break;
                    } else {
                        c1434e2.remove(str2);
                        C1434e c1434e3 = c1417y2.f9807T;
                        Long l6 = (Long) c1434e3.get(str2);
                        long j6 = this.f9418U;
                        X x8 = c1396q0.f9713X;
                        if (l6 == null) {
                            C1396q0.i(x8);
                            x8.f9395X.a("First ad unit exposure time was never set");
                        } else {
                            long longValue = j6 - l6.longValue();
                            c1434e3.remove(str2);
                            c1417y2.H(str2, longValue, G5);
                        }
                        if (c1434e2.isEmpty()) {
                            long j7 = c1417y2.f9809V;
                            if (j7 != 0) {
                                c1417y2.G(j6 - j7, G5);
                                c1417y2.f9809V = 0L;
                                break;
                            } else {
                                C1396q0.i(x8);
                                x8.f9395X.a("First ad exposure time was never set");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
