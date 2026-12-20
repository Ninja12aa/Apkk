package p394yd;

import com.huawei.hms.android.SystemUtils;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Visibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h0 f38028a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p013ad.d f38029b;

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class a extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f38030c = new a();

        private a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class b extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f38031c = new b();

        private b() {
            super("internal", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class c extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c f38032c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class d extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final d f38033c = new d();

        private d() {
            super("local", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class e extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final e f38034c = new e();

        private e() {
            super("private", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class f extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final f f38035c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // p394yd.i0
        @NotNull
        public final String b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class g extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final g f38036c = new g();

        private g() {
            super("protected", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class h extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final h f38037c = new h();

        private h() {
            super("public", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class i extends i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final i f38038c = new i();

        private i() {
            super(SystemUtils.UNKNOWN, false);
        }
    }

    static {
        p013ad.d builder = new p013ad.d();
        builder.put(f.f38035c, 0);
        builder.put(e.f38034c, 0);
        builder.put(b.f38031c, 1);
        builder.put(g.f38036c, 1);
        builder.put(h.f38037c, 2);
        Intrinsics.checkNotNullParameter(builder, "builder");
        f38029b = builder.c();
    }

    private h0() {
    }
}
