package H;

import E.C0560a;
import E.C0561b;
import E.C0562c;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphState3A.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LH/x;", "", "LE/a;", "aeMode", "LE/b;", "afMode", "LE/c;", "awbMode", "LE/v;", "flashMode", "", "Landroid/hardware/camera2/params/MeteringRectangle;", "aeRegions", "afRegions", "awbRegions", "", "aeLock", "afLock", "awbLock", "<init>", "(LE/a;LE/b;LE/c;LE/v;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final C0560a f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C0561b f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final C0562c f2669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final E.v f2670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final List<MeteringRectangle> f2671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final List<MeteringRectangle> f2672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final List<MeteringRectangle> f2673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Boolean f2674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Boolean f2675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Boolean f2676j;

    private x(C0560a c0560a, C0561b c0561b, C0562c c0562c, E.v vVar, List<MeteringRectangle> list, List<MeteringRectangle> list2, List<MeteringRectangle> list3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.f2667a = c0560a;
        this.f2668b = c0561b;
        this.f2669c = c0562c;
        this.f2670d = vVar;
        this.f2671e = list;
        this.f2672f = list2;
        this.f2673g = list3;
        this.f2674h = bool;
        this.f2675i = bool2;
        this.f2676j = bool3;
    }

    public /* synthetic */ x(C0560a c0560a, C0561b c0561b, C0562c c0562c, E.v vVar, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c0560a, (i10 & 2) != 0 ? null : c0561b, (i10 & 4) != 0 ? null : c0562c, (i10 & 8) != 0 ? null : vVar, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : list2, (i10 & 64) != 0 ? null : list3, (i10 & 128) != 0 ? null : bool, (i10 & 256) != 0 ? null : bool2, (i10 & 512) == 0 ? bool3 : null, null);
    }

    public /* synthetic */ x(C0560a c0560a, C0561b c0561b, C0562c c0562c, E.v vVar, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0560a, c0561b, c0562c, vVar, list, list2, list3, bool, bool2, bool3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.a(this.f2667a, xVar.f2667a) && Intrinsics.a(this.f2668b, xVar.f2668b) && Intrinsics.a(this.f2669c, xVar.f2669c) && Intrinsics.a(this.f2670d, xVar.f2670d) && Intrinsics.a(this.f2671e, xVar.f2671e) && Intrinsics.a(this.f2672f, xVar.f2672f) && Intrinsics.a(this.f2673g, xVar.f2673g) && Intrinsics.a(this.f2674h, xVar.f2674h) && Intrinsics.a(this.f2675i, xVar.f2675i) && Intrinsics.a(this.f2676j, xVar.f2676j);
    }

    public final int hashCode() {
        C0560a c0560a = this.f2667a;
        int iHashCode = (c0560a == null ? 0 : Integer.hashCode(c0560a.f1390a)) * 31;
        C0561b c0561b = this.f2668b;
        int iHashCode2 = (iHashCode + (c0561b == null ? 0 : Integer.hashCode(c0561b.f1394a))) * 31;
        C0562c c0562c = this.f2669c;
        int iHashCode3 = (iHashCode2 + (c0562c == null ? 0 : Integer.hashCode(c0562c.f1397a))) * 31;
        E.v vVar = this.f2670d;
        int iHashCode4 = (iHashCode3 + (vVar == null ? 0 : Integer.hashCode(vVar.f1456a))) * 31;
        List<MeteringRectangle> list = this.f2671e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<MeteringRectangle> list2 = this.f2672f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<MeteringRectangle> list3 = this.f2673g;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.f2674h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f2675i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f2676j;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "State3A(aeMode=" + this.f2667a + ", afMode=" + this.f2668b + ", awbMode=" + this.f2669c + ", flashMode=" + this.f2670d + ", aeRegions=" + this.f2671e + ", afRegions=" + this.f2672f + ", awbRegions=" + this.f2673g + ", aeLock=" + this.f2674h + ", afLock=" + this.f2675i + ", awbLock=" + this.f2676j + ')';
    }
}
