package Y7;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionGenerator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/L;", "", "LY7/U;", "timeProvider", "LY7/W;", "uuidGenerator", "<init>", "(LY7/U;LY7/W;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U f9950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final W f9951b;

    public L(@NotNull U timeProvider, @NotNull W uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f9950a = timeProvider;
        this.f9951b = uuidGenerator;
    }

    @NotNull
    public final E a(@Nullable E e10) {
        String str;
        String string = this.f9951b.next().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = p174kotlin.text.n.o(string, "-", "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new E(lowerCase, (e10 == null || (str = e10.f9917b) == null) ? lowerCase : str, e10 != null ? e10.f9918c + 1 : 0, this.f9950a.a().f9974b);
    }
}
