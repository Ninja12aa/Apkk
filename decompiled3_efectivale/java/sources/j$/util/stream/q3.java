package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class q3 extends CountedCompleter implements k5 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.i1 f12769a;

    /* renamed from: b, reason: collision with root package name */
    public final u3 f12770b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12771c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12772d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12773e;

    /* renamed from: f, reason: collision with root package name */
    public int f12774f;

    /* renamed from: g, reason: collision with root package name */
    public int f12775g;

    public abstract q3 a(j$.util.i1 i1Var, long j6, long j7);

    public /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    public /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    public /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    public q3(j$.util.i1 i1Var, u3 u3Var, int i6) {
        this.f12769a = i1Var;
        this.f12770b = u3Var;
        this.f12771c = d.e(i1Var.estimateSize());
        this.f12772d = 0L;
        this.f12773e = i6;
    }

    public q3(q3 q3Var, j$.util.i1 i1Var, long j6, long j7, int i6) {
        super(q3Var);
        this.f12769a = i1Var;
        this.f12770b = q3Var.f12770b;
        this.f12771c = q3Var.f12771c;
        this.f12772d = j6;
        this.f12773e = j7;
        if (j6 < 0 || j7 < 0 || (j6 + j7) - 1 >= i6) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j6), Long.valueOf(j6), Long.valueOf(j7), Integer.valueOf(i6)));
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.i1 trySplit;
        j$.util.i1 i1Var = this.f12769a;
        q3 q3Var = this;
        while (i1Var.estimateSize() > q3Var.f12771c && (trySplit = i1Var.trySplit()) != null) {
            q3Var.setPendingCount(1);
            long estimateSize = trySplit.estimateSize();
            q3 q3Var2 = q3Var;
            q3Var2.a(trySplit, q3Var.f12772d, estimateSize).fork();
            q3Var = q3Var2.a(i1Var, q3Var2.f12772d + estimateSize, q3Var2.f12773e - estimateSize);
        }
        q3 q3Var3 = q3Var;
        q3Var3.f12770b.E0(i1Var, q3Var3);
        q3Var3.propagateCompletion();
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        long j7 = this.f12773e;
        if (j6 > j7) {
            throw new IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i6 = (int) this.f12772d;
        this.f12774f = i6;
        this.f12775g = i6 + ((int) j7);
    }
}
