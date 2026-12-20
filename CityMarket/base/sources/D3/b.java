package D3;

import android.os.Handler;
import android.os.Looper;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: MainHandlerProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/emarsys/emarsys_sdk/provider/MainHandlerProvider;", "", "<init>", "()V", "provide", "Landroid/os/Handler;", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f1138a = new b();

    private b() {
    }

    @NotNull
    public static Handler a() {
        return new Handler(Looper.getMainLooper());
    }
}
