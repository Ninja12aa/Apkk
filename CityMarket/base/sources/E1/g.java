package E1;

import androidx.window.core.VerificationMode;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LE1/g;", "", "T", "LE1/i;", "value", "", "tag", "message", "LE1/h;", "logger", "Landroidx/window/core/VerificationMode;", "verificationMode", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;LE1/h;Landroidx/window/core/VerificationMode;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g<T> extends i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final T f1633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f1635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f1636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final VerificationMode f1637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final l f1638g;

    /* JADX INFO: compiled from: SpecificationComputer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1639a;

        static {
            int[] iArr = new int[VerificationMode.values().length];
            try {
                iArr[VerificationMode.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationMode.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationMode.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1639a = iArr;
        }
    }

    public g(@NotNull T value, @NotNull String tag, @NotNull String message, @NotNull h logger, @NotNull VerificationMode verificationMode) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        this.f1633b = value;
        this.f1634c = tag;
        this.f1635d = message;
        this.f1636e = logger;
        this.f1637f = verificationMode;
        l lVar = new l(i.b(value, message));
        StackTraceElement[] stackTrace = lVar.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        lVar.setStackTrace((StackTraceElement[]) C2978n.s(2, stackTrace).toArray(new StackTraceElement[0]));
        this.f1638g = lVar;
    }

    @Override // E1.i
    @Nullable
    public final T a() throws l {
        int i10 = a.f1639a[this.f1637f.ordinal()];
        if (i10 == 1) {
            throw this.f1638g;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.f1636e.a(this.f1634c, i.b(this.f1633b, this.f1635d));
        return null;
    }

    @Override // E1.i
    @NotNull
    public final i<T> c(@NotNull String message, @NotNull Function1<? super T, Boolean> condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return this;
    }
}
