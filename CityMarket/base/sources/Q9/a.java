package Q9;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ9/a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {
    public a() {
        b(LogLevel.WARN);
        a(LogLevel.NONE);
    }

    public final void a(@NotNull LogLevel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        S9.a aVar = S9.a.f7866a;
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        S9.a.f7873h = value;
    }

    public final void b(@NotNull LogLevel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        S9.a aVar = S9.a.f7866a;
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        S9.a.f7872g = value;
    }
}
