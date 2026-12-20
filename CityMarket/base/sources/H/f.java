package H;

import E.L;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1386n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureLimiter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LH/f;", "Landroidx/camera/camera2/pipe/t$a;", "LH/m$b;", "", "requestsUntilActive", "<init>", "(J)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements androidx.camera.camera2.pipe.t.a, m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.d f2546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public m f2547c;

    public f(long j10) {
        this.f2545a = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f2546b = p300se.b.c();
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(@NotNull L requestMetadata, long j10, @NotNull C1386n result) {
        long j11;
        long j12;
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        p300se.d dVar = this.f2546b;
        do {
            j11 = dVar.value;
            j12 = j11 != -1 ? 1 + j11 : -1L;
        } while (!dVar.a(j11, j12));
        if (j12 == this.f2545a) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Capture processing is now enabled for " + this.f2547c + " after " + j12 + " frames.");
            }
            m mVar = this.f2547c;
            Intrinsics.c(mVar);
            mVar.n(true);
        }
    }

    @Override // H.m.b
    public final void a() {
        long j10;
        p300se.d dVar = this.f2546b;
        do {
            j10 = dVar.value;
        } while (!dVar.a(j10, j10 != -1 ? 0L : -1L));
        m mVar = this.f2547c;
        Intrinsics.c(mVar);
        mVar.n(false);
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            StringBuilder sb2 = new StringBuilder("Capture processing has been disabled for ");
            m mVar2 = this.f2547c;
            Intrinsics.c(mVar2);
            sb2.append(mVar2);
            sb2.append(" until ");
            sb2.append(this.f2545a);
            sb2.append(" frames have been completed.");
            Log.w("CXCP", sb2.toString());
        }
    }

    @Override // H.m.b
    public final void c() {
        p300se.d dVar = this.f2546b;
        dVar.value = -1L;
        p300se.f fVar = dVar.f35969a;
        if (fVar != se.f.a.f35974a) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter("set(-1)", "event");
        }
        m mVar = this.f2547c;
        Intrinsics.c(mVar);
        mVar.n(false);
    }

    @Override // H.m.b
    public final void g() {
    }
}
