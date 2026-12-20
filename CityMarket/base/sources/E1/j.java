package E1;

import androidx.window.core.VerificationMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B'\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LE1/j;", "", "T", "LE1/i;", "value", "", "tag", "Landroidx/window/core/VerificationMode;", "verificationMode", "LE1/h;", "logger", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/window/core/VerificationMode;LE1/h;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j<T> extends i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final T f1641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final VerificationMode f1643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f1644e;

    public j(@NotNull T value, @NotNull String tag, @NotNull VerificationMode verificationMode, @NotNull h logger) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f1641b = value;
        this.f1642c = tag;
        this.f1643d = verificationMode;
        this.f1644e = logger;
    }

    @Override // E1.i
    @NotNull
    public final T a() {
        return this.f1641b;
    }

    @Override // E1.i
    @NotNull
    public final i<T> c(@NotNull String message, @NotNull Function1<? super T, Boolean> condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return condition.invoke(this.f1641b).booleanValue() ? this : new g(this.f1641b, this.f1642c, message, this.f1644e, this.f1643d);
    }
}
