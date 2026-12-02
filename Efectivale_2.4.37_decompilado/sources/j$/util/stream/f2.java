package j$.util.stream;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;

/* loaded from: classes2.dex */
public final /* synthetic */ class f2 implements IntFunction, LongFunction, BinaryOperator, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12618a;

    public /* synthetic */ f2(int i6) {
        this.f12618a = i6;
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0(Object obj) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1(Object obj) {
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void n(Object obj) {
        int i6 = this.f12618a;
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f12618a) {
            case 2:
                return j$.com.android.tools.r8.a.d(this, function);
            case 3:
            case 5:
            default:
                return j$.com.android.tools.r8.a.d(this, function);
            case 4:
                return j$.com.android.tools.r8.a.d(this, function);
            case 6:
                return j$.com.android.tools.r8.a.d(this, function);
        }
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12618a) {
            case 12:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j6) {
        switch (this.f12618a) {
            case 1:
                return u3.i0(j6);
            case 2:
            default:
                return u3.t0(j6);
            case 3:
                return u3.s0(j6);
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i6) {
        switch (this.f12618a) {
            case 0:
                return new Object[i6];
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 12:
            case 13:
            default:
                return new Double[i6];
            case 8:
                return new Object[i6];
            case 9:
                return new Integer[i6];
            case 10:
                return new Long[i6];
            case 11:
                return new Double[i6];
            case 14:
                return new Integer[i6];
            case 15:
                return new Integer[i6];
            case 16:
                return new Long[i6];
            case 17:
                return new Long[i6];
            case 18:
                return new Double[i6];
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.f12618a) {
            case 2:
                return new h2((y1) obj, (y1) obj2);
            case 3:
            case 5:
            default:
                return new h2((e2) obj, (e2) obj2);
            case 4:
                return new h2((a2) obj, (a2) obj2);
            case 6:
                return new h2((c2) obj, (c2) obj2);
        }
    }
}
