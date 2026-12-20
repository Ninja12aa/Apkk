package androidx.camera.camera2.pipe.compat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/camera/camera2/pipe/compat/a1;", "", "", "sessionType", "", "Landroidx/camera/camera2/pipe/compat/f1;", "outputConfigurations", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/camera/camera2/pipe/compat/C0$a;", "stateCallback", "sessionTemplateId", "", "sessionParameters", "extensionMode", "Landroidx/camera/camera2/pipe/compat/F0$a;", "extensionStateCallback", "postviewOutputConfiguration", "<init>", "(ILjava/util/List;Ljava/util/concurrent/Executor;Landroidx/camera/camera2/pipe/compat/C0$a;ILjava/util/Map;Ljava/lang/Integer;Landroidx/camera/camera2/pipe/compat/F0$a;Landroidx/camera/camera2/pipe/compat/f1;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1355a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<InterfaceC1370f1> f12801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Executor f12802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0.a f12803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f12805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final Integer f12806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final F0.a f12807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final InterfaceC1370f1 f12808i;

    /* JADX WARN: Multi-variable type inference failed */
    public C1355a1(int i10, @NotNull List<? extends InterfaceC1370f1> outputConfigurations, @NotNull Executor executor, @NotNull C0.a stateCallback, int i11, @NotNull Map<?, ? extends Object> sessionParameters, @Nullable Integer num, @Nullable F0.a aVar, @Nullable InterfaceC1370f1 interfaceC1370f1) {
        Intrinsics.checkNotNullParameter(outputConfigurations, "outputConfigurations");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Intrinsics.checkNotNullParameter(sessionParameters, "sessionParameters");
        this.f12800a = i10;
        this.f12801b = outputConfigurations;
        this.f12802c = executor;
        this.f12803d = stateCallback;
        this.f12804e = i11;
        this.f12805f = sessionParameters;
        this.f12806g = num;
        this.f12807h = aVar;
        this.f12808i = interfaceC1370f1;
    }

    public /* synthetic */ C1355a1(int i10, List list, Executor executor, C0.a aVar, int i11, Map map, Integer num, F0.a aVar2, InterfaceC1370f1 interfaceC1370f1, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, executor, aVar, i11, map, (i12 & 64) != 0 ? null : num, (i12 & 128) != 0 ? null : aVar2, (i12 & 256) != 0 ? null : interfaceC1370f1);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355a1)) {
            return false;
        }
        C1355a1 c1355a1 = (C1355a1) obj;
        return this.f12800a == c1355a1.f12800a && Intrinsics.a(this.f12801b, c1355a1.f12801b) && Intrinsics.a(this.f12802c, c1355a1.f12802c) && Intrinsics.a(this.f12803d, c1355a1.f12803d) && this.f12804e == c1355a1.f12804e && Intrinsics.a(this.f12805f, c1355a1.f12805f) && Intrinsics.a(this.f12806g, c1355a1.f12806g) && Intrinsics.a(this.f12807h, c1355a1.f12807h) && Intrinsics.a(this.f12808i, c1355a1.f12808i);
    }

    public final int hashCode() {
        int iC = E.z.c(this.f12805f, p183l7.h.e(this.f12804e, (this.f12803d.hashCode() + ((this.f12802c.hashCode() + Dc.a.h(Integer.hashCode(this.f12800a) * 31, 31, this.f12801b)) * 31)) * 31, 31), 31);
        Integer num = this.f12806g;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        F0.a aVar = this.f12807h;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        InterfaceC1370f1 interfaceC1370f1 = this.f12808i;
        return iHashCode2 + (interfaceC1370f1 != null ? interfaceC1370f1.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "ExtensionSessionConfigData(sessionType=" + this.f12800a + ", outputConfigurations=" + this.f12801b + ", executor=" + this.f12802c + ", stateCallback=" + this.f12803d + ", sessionTemplateId=" + this.f12804e + ", sessionParameters=" + this.f12805f + ", extensionMode=" + this.f12806g + ", extensionStateCallback=" + this.f12807h + ", postviewOutputConfiguration=" + this.f12808i + ')';
    }
}
