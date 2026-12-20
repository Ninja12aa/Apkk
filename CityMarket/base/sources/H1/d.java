package H1;

import android.graphics.Rect;
import com.medallia.digital.mobilesdk.S0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HardwareFoldingFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"LH1/d;", "LH1/c;", "LE1/b;", "featureBounds", "LH1/d$b;", S0.f24292a, "LH1/c$b;", "state", "<init>", "(LE1/b;LH1/d$b;LH1/c$b;)V", "a", "b", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f2743d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E1.b f2744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from toString */
    @NotNull
    public final b type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from toString */
    @NotNull
    public final c.b state;

    /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH1/d$a;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LH1/d$b;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "a", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f2747b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f2748c = new b("FOLD");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final b f2749d = new b("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f2750a;

        /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH1/d$b$a;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public static b a() {
                return b.f2748c;
            }

            @NotNull
            public static b b() {
                return b.f2749d;
            }
        }

        private b(String str) {
            this.f2750a = str;
        }

        @NotNull
        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2750a() {
            return this.f2750a;
        }
    }

    public d(@NotNull E1.b bounds, @NotNull b type, @NotNull c.b state) {
        Intrinsics.checkNotNullParameter(bounds, "featureBounds");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f2744a = bounds;
        this.type = type;
        this.state = state;
        f2743d.getClass();
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.b() == 0 && bounds.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bounds.f1619a != 0 && bounds.f1620b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // H1.c
    @NotNull
    public final c.a a() {
        E1.b bVar = this.f2744a;
        return (bVar.b() == 0 || bVar.a() == 0) ? c.a.f2737b : c.a.f2738c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        d dVar = (d) obj;
        return Intrinsics.a(this.f2744a, dVar.f2744a) && Intrinsics.a(this.type, dVar.type) && Intrinsics.a(this.state, dVar.state);
    }

    @Override // H1.a
    @NotNull
    public final Rect getBounds() {
        return this.f2744a.c();
    }

    @Override // H1.c
    @NotNull
    public final c.b getState() {
        return this.state;
    }

    public final int hashCode() {
        return this.state.hashCode() + ((this.type.hashCode() + (this.f2744a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return d.class.getSimpleName() + " { " + this.f2744a + ", type=" + this.type + ", state=" + this.state + " }";
    }
}
