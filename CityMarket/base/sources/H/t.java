package H;

import E.L;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Listener3A.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LH/t;", "Landroidx/camera/camera2/pipe/t$a;", "LH/m$b;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t implements androidx.camera.camera2.pipe.t.a, m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<u> f2659a = new CopyOnWriteArrayList<>();

    @Override // H.m.b
    public final void a() {
        Iterator<u> it = this.f2659a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().g();
        }
    }

    @Override // H.m.b
    public final void c() {
        Iterator<u> it = this.f2659a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().g();
        }
    }

    @Override // H.m.b
    public final void g() {
        Iterator<u> it = this.f2659a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().g();
        }
    }

    public final void h(@NotNull v listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f2659a.add(listener);
    }

    public final void i(long j10, E.y yVar) {
        CopyOnWriteArrayList<u> copyOnWriteArrayList = this.f2659a;
        Iterator<u> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            u next = it.next();
            if (next.d(j10, yVar)) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void k(@NotNull L requestMetadata) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Iterator<u> it = this.f2659a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().f(requestMetadata.getF12491i());
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void l(@NotNull L requestMetadata, long j10, @NotNull C1388o captureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        i(requestMetadata.getF12491i(), captureResult);
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void u(@NotNull L requestMetadata, long j10, @NotNull C1386n totalCaptureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        i(requestMetadata.getF12491i(), totalCaptureResult.f13001c);
    }
}
