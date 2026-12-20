package androidx.camera.camera2.pipe.internal;

import E.w;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListenerState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/r;", "", "LE/w$a;", "listener", "<init>", "(LE/w$a;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w.a f13258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.a f13259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.a f13260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p300se.a f13261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p300se.a f13262e;

    public r(@NotNull w.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f13258a = listener;
        this.f13259b = p300se.b.a(false);
        this.f13260c = p300se.b.a(false);
        this.f13261d = p300se.b.a(false);
        this.f13262e = p300se.b.a(false);
    }

    public final void a(long j10, long j11) {
        boolean zA = this.f13259b.a();
        w.a aVar = this.f13258a;
        if (zA) {
            aVar.a();
        }
        if (this.f13261d.a()) {
            aVar.c();
        }
    }

    public final void b(long j10, long j11) {
        boolean zA = this.f13259b.a();
        w.a aVar = this.f13258a;
        if (zA) {
            aVar.a();
        }
        if (this.f13260c.a()) {
            aVar.b();
        }
    }
}
