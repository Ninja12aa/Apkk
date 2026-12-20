package G;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mutexes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LG/j;", "LG/C;", "LCe/a;", "mutex", "<init>", "(LCe/a;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ce.a f2344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.a f2345b;

    public j(@NotNull Ce.a mutex) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.f2344a = mutex;
        this.f2345b = p300se.b.a(false);
    }

    @Override // G.C
    public final boolean a() {
        return this.f2345b.b();
    }

    @Override // G.C
    public final boolean release() {
        if (!this.f2345b.a()) {
            return false;
        }
        this.f2344a.b(null);
        return true;
    }
}
