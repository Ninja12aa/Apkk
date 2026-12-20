package androidx.camera.camera2.pipe;

import E.E;
import E.K;
import E.L;
import E.N;
import E.Q;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Requests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012Bq\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/pipe/t;", "", "", "LE/Q;", "streams", "", "Landroid/hardware/camera2/CaptureRequest$Key;", Constants.PARAMETERS, "Landroidx/camera/camera2/pipe/q$a;", "extras", "Landroidx/camera/camera2/pipe/t$a;", "listeners", "LE/N;", "template", "LE/E;", "inputRequest", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;LE/N;LE/E;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<Q> f13402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<CaptureRequest.Key<?>, Object> f13403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<q.a<?>, Object> f13404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<a> f13405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final N f13406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final E f13407f;

    /* JADX INFO: compiled from: Requests.kt */
    public interface a {
        default void D(@NotNull L requestMetadata, long j10, @NotNull C1386n result) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(result, "result");
        }

        default void L(@NotNull L requestMetadata) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void M(@NotNull t request) {
            Intrinsics.checkNotNullParameter(request, "request");
        }

        default void S(@NotNull L requestMetadata, long j10, long j11) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void e(@NotNull L requestMetadata, long j10, @NotNull K requestFailure) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        }

        default void j(@NotNull L requestMetadata) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void k(@NotNull L requestMetadata) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void l(@NotNull L requestMetadata, long j10, @NotNull C1388o captureResult) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        }

        default void m(@NotNull L requestMetadata, long j10, int i10, int i11) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void o(@NotNull L requestMetadata, long j10) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void r(@NotNull L requestMetadata, int i10) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }

        default void u(@NotNull L requestMetadata, long j10, @NotNull C1386n totalCaptureResult) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        }

        default void w(@NotNull L requestMetadata, long j10, long j11) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private t(List<Q> streams, Map<CaptureRequest.Key<?>, ? extends Object> parameters, Map<q.a<?>, ? extends Object> extras, List<? extends a> listeners, N n10, E e10) {
        Intrinsics.checkNotNullParameter(streams, "streams");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.f13402a = streams;
        this.f13403b = parameters;
        this.f13404c = extras;
        this.f13405d = listeners;
        this.f13406e = n10;
        this.f13407f = e10;
    }

    public t(List list, Map map, Map map2, List list2, N n10, E e10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? I.f() : map, (i10 & 4) != 0 ? I.f() : map2, (i10 & 8) != 0 ? EmptyList.f31207a : list2, (i10 & 16) != 0 ? null : n10, (i10 & 32) != 0 ? null : e10, null);
    }

    public /* synthetic */ t(List list, Map map, Map map2, List list2, N n10, E e10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, map, map2, list2, n10, e10);
    }

    @NotNull
    public final List<a> a() {
        return this.f13405d;
    }

    @NotNull
    public final String toString() {
        String str;
        N n10 = this.f13406e;
        if (n10 == null) {
            str = "";
        } else {
            str = ", template=" + ((Object) N.c(n10.f1348a));
        }
        return "Request(streams=" + this.f13402a + str + ")@" + Integer.toHexString(hashCode());
    }
}
