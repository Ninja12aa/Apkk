package androidx.camera.camera2.pipe.compat;

import E.C0568i;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/camera/camera2/pipe/compat/y1;", "", "", "sessionType", "", "Landroidx/camera/camera2/pipe/compat/c1;", "inputConfiguration", "Landroidx/camera/camera2/pipe/compat/f1;", "outputConfigurations", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/camera/camera2/pipe/compat/C0$a;", "stateCallback", "sessionTemplateId", "", "sessionParameters", "LE/i;", "sessionColorSpace", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/concurrent/Executor;Landroidx/camera/camera2/pipe/compat/C0$a;ILjava/util/Map;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final List<C1361c1> f13110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<InterfaceC1370f1> f13111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Executor f13112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0.a f13113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f13115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f13116h;

    /* JADX WARN: Multi-variable type inference failed */
    private y1(int i10, List<C1361c1> list, List<? extends InterfaceC1370f1> outputConfigurations, Executor executor, C0.a stateCallback, int i11, Map<?, ? extends Object> sessionParameters, String str) {
        Intrinsics.checkNotNullParameter(outputConfigurations, "outputConfigurations");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Intrinsics.checkNotNullParameter(sessionParameters, "sessionParameters");
        this.f13109a = i10;
        this.f13110b = list;
        this.f13111c = outputConfigurations;
        this.f13112d = executor;
        this.f13113e = stateCallback;
        this.f13114f = i11;
        this.f13115g = sessionParameters;
        this.f13116h = str;
    }

    public /* synthetic */ y1(int i10, List list, List list2, Executor executor, C0.a aVar, int i11, Map map, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, list2, executor, aVar, i11, map, str);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    public final boolean equals(@Nullable Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        if (this.f13109a != y1Var.f13109a || !Intrinsics.a(this.f13110b, y1Var.f13110b) || !Intrinsics.a(this.f13111c, y1Var.f13111c) || !Intrinsics.a(this.f13112d, y1Var.f13112d) || !Intrinsics.a(this.f13113e, y1Var.f13113e) || this.f13114f != y1Var.f13114f || !Intrinsics.a(this.f13115g, y1Var.f13115g)) {
            return false;
        }
        String str = this.f13116h;
        String str2 = y1Var.f13116h;
        if (str == null) {
            if (str2 == null) {
                zA = true;
            } else {
                zA = false;
            }
        } else if (str2 == null) {
            zA = false;
        } else {
            String str3 = C0568i.f1399b;
            zA = Intrinsics.a(str, str2);
        }
        return zA;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f13109a) * 31;
        int iHashCode2 = 0;
        List<C1361c1> list = this.f13110b;
        int iC = E.z.c(this.f13115g, p183l7.h.e(this.f13114f, (this.f13113e.hashCode() + ((this.f13112d.hashCode() + Dc.a.h((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.f13111c)) * 31)) * 31, 31), 31);
        String str = this.f13116h;
        if (str != null) {
            String str2 = C0568i.f1399b;
            iHashCode2 = str.hashCode();
        }
        return iC + iHashCode2;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionConfigData(sessionType=");
        sb2.append(this.f13109a);
        sb2.append(", inputConfiguration=");
        sb2.append(this.f13110b);
        sb2.append(", outputConfigurations=");
        sb2.append(this.f13111c);
        sb2.append(", executor=");
        sb2.append(this.f13112d);
        sb2.append(", stateCallback=");
        sb2.append(this.f13113e);
        sb2.append(", sessionTemplateId=");
        sb2.append(this.f13114f);
        sb2.append(", sessionParameters=");
        sb2.append(this.f13115g);
        sb2.append(", sessionColorSpace=");
        String str = this.f13116h;
        sb2.append((Object) (str == null ? "null" : C0568i.b(str)));
        sb2.append(')');
        return sb2.toString();
    }
}
