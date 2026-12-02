package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.util.c0;
import j$.util.d0;
import j$.util.y;
import j$.util.z;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;

/* loaded from: classes2.dex */
public final /* synthetic */ class a implements IntFunction, Supplier, BiConsumer, DoubleBinaryOperator, ObjDoubleConsumer, DoubleFunction, ToDoubleFunction, Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12207a;

    public /* synthetic */ a(int i6) {
        this.f12207a = i6;
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return j$.com.android.tools.r8.a.b(this, predicate);
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f12207a) {
            case 13:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 14:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 15:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 16:
            case 17:
            case 18:
            default:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 19:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
        }
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d6) {
        return Double.valueOf(d6);
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d6, double d7) {
        switch (this.f12207a) {
            case 16:
                return Math.min(d6, d7);
            default:
                return Math.max(d6, d7);
        }
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        return j$.com.android.tools.r8.a.r(this, predicate);
    }

    public Predicate negate() {
        return new j$.util.r(1, this);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return ((d0) obj).f12448a;
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f12207a) {
            case 9:
                return new y();
            case 10:
                return new z();
            case 11:
                return new c0();
            case 12:
                return new LinkedHashSet();
            case 17:
                return new double[4];
            case 26:
                return new double[3];
            default:
                return new Object();
        }
    }

    @Override // java.util.function.ToDoubleFunction
    public double applyAsDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d6) {
        switch (this.f12207a) {
            case 18:
                double[] dArr = (double[]) obj;
                dArr[2] = dArr[2] + 1.0d;
                j$.util.stream.j.a(dArr, d6);
                dArr[3] = dArr[3] + d6;
                return;
            case 19:
            default:
                double[] dArr2 = (double[]) obj;
                j$.util.stream.j.a(dArr2, d6);
                dArr2[2] = dArr2[2] + d6;
                return;
            case 20:
                ((y) obj).accept(d6);
                return;
        }
    }

    public Object a(j$.time.temporal.n nVar) {
        switch (this.f12207a) {
            case 0:
                ZoneId zoneId = (ZoneId) nVar.k(j$.time.temporal.r.f12308a);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 1:
                return (ZoneId) nVar.k(j$.time.temporal.r.f12308a);
            case 2:
                return (j$.time.chrono.m) nVar.k(j$.time.temporal.r.f12309b);
            case 3:
                return (j$.time.temporal.s) nVar.k(j$.time.temporal.r.f12310c);
            case 4:
                j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
                if (nVar.e(aVar)) {
                    return ZoneOffset.I(nVar.h(aVar));
                }
                return null;
            case 5:
                ZoneId zoneId2 = (ZoneId) nVar.k(j$.time.temporal.r.f12308a);
                return zoneId2 != null ? zoneId2 : (ZoneId) nVar.k(j$.time.temporal.r.f12311d);
            case 6:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.EPOCH_DAY;
                if (nVar.e(aVar2)) {
                    return j$.time.g.K(nVar.v(aVar2));
                }
                return null;
            default:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_DAY;
                if (nVar.e(aVar3)) {
                    return j$.time.j.F(nVar.v(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f12207a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case 5:
                return "Zone";
            case 6:
                return "LocalDate";
            case 7:
                return "LocalTime";
            default:
                return super.toString();
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f12207a) {
            case 13:
                ((LinkedHashSet) obj).add(obj2);
                return;
            case 14:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                return;
            case 15:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                j$.util.stream.j.a(dArr, dArr2[0]);
                j$.util.stream.j.a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                return;
            case 16:
            case 17:
            case 18:
            default:
                ((y) obj).a((y) obj2);
                return;
            case 19:
                double[] dArr3 = (double[]) obj;
                double[] dArr4 = (double[]) obj2;
                j$.util.stream.j.a(dArr3, dArr4[0]);
                j$.util.stream.j.a(dArr3, dArr4[1]);
                dArr3[2] = dArr3[2] + dArr4[2];
                dArr3[3] = dArr3[3] + dArr4[3];
                return;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i6) {
        switch (this.f12207a) {
            case 8:
                return new Object[i6];
            default:
                return new Double[i6];
        }
    }
}
