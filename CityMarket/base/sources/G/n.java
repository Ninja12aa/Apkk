package G;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Permissions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LG/n;", "", "Landroid/content/Context;", "cameraPipeContext", "<init>", "(Landroid/content/Context;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f2352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f2353b;

    public n(@NotNull Context cameraPipeContext) {
        Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
        this.f2352a = cameraPipeContext;
    }
}
