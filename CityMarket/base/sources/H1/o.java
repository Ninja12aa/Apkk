package H1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: WindowMetricsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f2776a = a.f2777a;

    /* JADX INFO: compiled from: WindowMetricsCalculator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH1/o$a;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f2777a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0039a f2778b = C0039a.f2779a;

        /* JADX INFO: renamed from: H1.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowMetricsCalculator.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LH1/o;", "it", "invoke", "(LH1/o;)LH1/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public static final class C0039a extends Lambda implements Function1<o, o> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0039a f2779a = new C0039a();

            public C0039a() {
                super(1);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final o invoke(o oVar) {
                o it = oVar;
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }

        private a() {
        }
    }
}
