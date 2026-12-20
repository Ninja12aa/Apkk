package H1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FoldingFeature.kt */
/* JADX INFO: loaded from: classes.dex */
public interface c extends H1.a {

    /* JADX INFO: compiled from: FoldingFeature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LH1/c$a;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "a", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f2737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f2738c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f2739a;

        /* JADX INFO: renamed from: H1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FoldingFeature.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"LH1/c$a$a;", "", "<init>", "()V", "LH1/c$a;", "FULL", "LH1/c$a;", "NONE", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0036a {
            private C0036a() {
            }

            public /* synthetic */ C0036a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new C0036a(null);
            f2737b = new a("NONE");
            f2738c = new a("FULL");
        }

        private a(String str) {
            this.f2739a = str;
        }

        @NotNull
        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2739a() {
            return this.f2739a;
        }
    }

    /* JADX INFO: compiled from: FoldingFeature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LH1/c$b;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "a", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f2740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f2741c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f2742a;

        /* JADX INFO: compiled from: FoldingFeature.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"LH1/c$b$a;", "", "<init>", "()V", "LH1/c$b;", "FLAT", "LH1/c$b;", "HALF_OPENED", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
            f2740b = new b("FLAT");
            f2741c = new b("HALF_OPENED");
        }

        private b(String str) {
            this.f2742a = str;
        }

        @NotNull
        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2742a() {
            return this.f2742a;
        }
    }

    @NotNull
    a a();

    @NotNull
    b getState();
}
