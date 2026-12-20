package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.F;

/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f13710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f13711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f13712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Range<Integer> f13714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Config f13715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13716h;

    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    public static final class b extends u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Size f13717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Size f13718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F f13719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f13720d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Range<Integer> f13721e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Config f13722f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Boolean f13723g;

        public b() {
        }

        private b(u uVar) {
            this.f13717a = uVar.f();
            this.f13718b = uVar.e();
            this.f13719c = uVar.b();
            this.f13720d = Integer.valueOf(uVar.g());
            this.f13721e = uVar.c();
            this.f13722f = uVar.d();
            this.f13723g = Boolean.valueOf(uVar.h());
        }

        public final f a() {
            String strL = this.f13717a == null ? " resolution" : "";
            if (this.f13718b == null) {
                strL = strL.concat(" originalConfiguredResolution");
            }
            if (this.f13719c == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " dynamicRange");
            }
            if (this.f13720d == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " sessionType");
            }
            if (this.f13721e == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " expectedFrameRateRange");
            }
            if (this.f13723g == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " zslDisabled");
            }
            if (strL.isEmpty()) {
                return new f(this.f13717a, this.f13718b, this.f13719c, this.f13720d.intValue(), this.f13721e, this.f13722f, this.f13723g.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }

        public final b b(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f13717a = size;
            return this;
        }
    }

    private f(Size size, Size size2, F f10, int i10, Range<Integer> range, Config config, boolean z10) {
        this.f13710b = size;
        this.f13711c = size2;
        this.f13712d = f10;
        this.f13713e = i10;
        this.f13714f = range;
        this.f13715g = config;
        this.f13716h = z10;
    }

    @Override // androidx.camera.core.impl.u
    public final F b() {
        return this.f13712d;
    }

    @Override // androidx.camera.core.impl.u
    public final Range<Integer> c() {
        return this.f13714f;
    }

    @Override // androidx.camera.core.impl.u
    public final Config d() {
        return this.f13715g;
    }

    @Override // androidx.camera.core.impl.u
    public final Size e() {
        return this.f13711c;
    }

    public final boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f13710b.equals(uVar.f()) && this.f13711c.equals(uVar.e()) && this.f13712d.equals(uVar.b()) && this.f13713e == uVar.g() && this.f13714f.equals(uVar.c()) && ((config = this.f13715g) != null ? config.equals(uVar.d()) : uVar.d() == null) && this.f13716h == uVar.h();
    }

    @Override // androidx.camera.core.impl.u
    public final Size f() {
        return this.f13710b;
    }

    @Override // androidx.camera.core.impl.u
    public final int g() {
        return this.f13713e;
    }

    @Override // androidx.camera.core.impl.u
    public final boolean h() {
        return this.f13716h;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f13710b.hashCode() ^ 1000003) * 1000003) ^ this.f13711c.hashCode()) * 1000003) ^ this.f13712d.hashCode()) * 1000003) ^ this.f13713e) * 1000003) ^ this.f13714f.hashCode()) * 1000003;
        Config config = this.f13715g;
        return ((iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003) ^ (this.f13716h ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.u
    public final b i() {
        return new b(this);
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.f13710b + ", originalConfiguredResolution=" + this.f13711c + ", dynamicRange=" + this.f13712d + ", sessionType=" + this.f13713e + ", expectedFrameRateRange=" + this.f13714f + ", implementationOptions=" + this.f13715g + ", zslDisabled=" + this.f13716h + "}";
    }
}
