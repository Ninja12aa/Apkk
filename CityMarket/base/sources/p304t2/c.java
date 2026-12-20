package p304t2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Try.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u0000 \r*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\rB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/emarsys/core/api/result/Try;", "T", "", "result", "errorCause", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrorCause", "()Ljava/lang/Throwable;", "Companion", "core-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f36034c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final T f36035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Throwable f36036b;

    /* JADX INFO: compiled from: Try.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006H\u0007¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u000e\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0007¨\u0006\r"}, d2 = {"Lcom/emarsys/core/api/result/Try$Companion;", "", "<init>", "()V", "success", "Lcom/emarsys/core/api/result/Try;", "T", "result", "(Ljava/lang/Object;)Lcom/emarsys/core/api/result/Try;", "failure", "errorCause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "core-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static c a(@Nullable Exception exc) {
            return new c(null, exc);
        }
    }

    public c(@Nullable T t10, @Nullable Throwable th) {
        this.f36035a = t10;
        this.f36036b = th;
    }
}
