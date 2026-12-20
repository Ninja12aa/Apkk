package H;

import E.A;
import E.M;
import E.O;
import android.hardware.camera2.CaptureResult;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: Result3AStateListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB?\b\u0010\u0012\u001c\u0010\u0010\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u0011¨\u0006\u0012"}, d2 = {"LH/v;", "LH/u;", "Lkotlin/Function1;", "LE/y;", "", "exitCondition", "", "frameLimit", "", "timeLimitNs", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;Ljava/lang/Long;)V", "", "Landroid/hardware/camera2/CaptureResult$Key;", "", "", "exitConditionForKeys", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Long;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<E.y, Boolean> f2660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f2661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Long f2662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C3304t f2663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public volatile A f2664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile Long f2665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public M f2666g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Map<CaptureResult.Key<?>, ? extends List<? extends Object>> exitConditionForKeys, @Nullable Integer num, @Nullable Long l9) {
        this(w.a(exitConditionForKeys), num, l9);
        Intrinsics.checkNotNullParameter(exitConditionForKeys, "exitConditionForKeys");
    }

    public /* synthetic */ v(Map map, Integer num, Long l9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Map<CaptureResult.Key<?>, ? extends List<? extends Object>>) map, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : l9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(@NotNull Function1<? super E.y, Boolean> exitCondition, @Nullable Integer num, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(exitCondition, "exitCondition");
        this.f2660a = exitCondition;
        this.f2661b = num;
        this.f2662c = l9;
        this.f2663d = C3279g.b();
    }

    public /* synthetic */ v(Function1 function1, Integer num, Long l9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function1<? super E.y, Boolean>) function1, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : l9);
    }

    @Override // H.m.b
    public final void a() {
        O.a.f1351b.getClass();
        this.f2663d.W(new O(O.a.f1354e, null, 2, null));
    }

    @Override // H.m.b
    public final void c() {
        O.a.f1351b.getClass();
        this.f2663d.W(new O(O.a.f1354e, null, 2, null));
    }

    @Override // H.u
    public final boolean d(long j10, @NotNull E.y frameMetadata) {
        Integer num;
        Intrinsics.checkNotNullParameter(frameMetadata, "frameMetadata");
        if (this.f2663d.B0() || this.f2663d.isCancelled()) {
            return true;
        }
        synchronized (this) {
            M m10 = this.f2666g;
            if (m10 != null && j10 >= m10.f1347a) {
                Unit unit = Unit.f31176a;
                CaptureResult.Key SENSOR_TIMESTAMP = CaptureResult.SENSOR_TIMESTAMP;
                Intrinsics.checkNotNullExpressionValue(SENSOR_TIMESTAMP, "SENSOR_TIMESTAMP");
                Long l9 = (Long) frameMetadata.f0(SENSOR_TIMESTAMP);
                long jM0 = frameMetadata.M0();
                if (l9 != null && this.f2665f == null) {
                    this.f2665f = l9;
                }
                Long l10 = this.f2665f;
                if (this.f2662c != null && l10 != null && l9 != null && l9.longValue() - l10.longValue() > this.f2662c.longValue()) {
                    C3304t c3304t = this.f2663d;
                    O.a.f1351b.getClass();
                    c3304t.W(new O(O.a.f1353d, frameMetadata, null));
                    return true;
                }
                if (this.f2664e == null) {
                    this.f2664e = A.a(jM0);
                }
                A a10 = this.f2664e;
                if (a10 != null && (num = this.f2661b) != null && jM0 - a10.f1318a > num.intValue()) {
                    C3304t c3304t2 = this.f2663d;
                    O.a.f1351b.getClass();
                    c3304t2.W(new O(O.a.f1352c, frameMetadata, null));
                    return true;
                }
                if (!this.f2660a.invoke(frameMetadata).booleanValue()) {
                    return false;
                }
                C3304t c3304t3 = this.f2663d;
                O.a.f1351b.getClass();
                c3304t3.W(new O(0, frameMetadata, null));
                return true;
            }
            return false;
        }
    }

    @Override // H.u
    public final void f(long j10) {
        synchronized (this) {
            try {
                if (this.f2666g == null) {
                    this.f2666g = M.a(j10);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.m.b
    public final void g() {
        O.a.f1351b.getClass();
        this.f2663d.W(new O(O.a.f1354e, null, 2, null));
    }
}
