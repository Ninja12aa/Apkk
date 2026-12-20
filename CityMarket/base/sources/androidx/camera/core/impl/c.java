package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.F;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceConfig f13686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f13688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f13689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<UseCaseConfigFactory.CaptureType> f13690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Config f13691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Range<Integer> f13693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13695j;

    public c(SurfaceConfig surfaceConfig, int i10, Size size, F f10, List<UseCaseConfigFactory.CaptureType> list, Config config, int i11, Range<Integer> range, boolean z10, int i12) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f13686a = surfaceConfig;
        this.f13687b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f13688c = size;
        if (f10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f13689d = f10;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f13690e = list;
        this.f13691f = config;
        this.f13692g = i11;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.f13693h = range;
        this.f13694i = z10;
        this.f13695j = i12;
    }

    @Override // androidx.camera.core.impl.b
    public final List<UseCaseConfigFactory.CaptureType> a() {
        return this.f13690e;
    }

    @Override // androidx.camera.core.impl.b
    public final int b() {
        return this.f13695j;
    }

    @Override // androidx.camera.core.impl.b
    public final F c() {
        return this.f13689d;
    }

    @Override // androidx.camera.core.impl.b
    public final int d() {
        return this.f13687b;
    }

    @Override // androidx.camera.core.impl.b
    public final Config e() {
        return this.f13691f;
    }

    public final boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13686a.equals(bVar.h()) && this.f13687b == bVar.d() && this.f13688c.equals(bVar.g()) && this.f13689d.equals(bVar.c()) && this.f13690e.equals(bVar.a()) && ((config = this.f13691f) != null ? config.equals(bVar.e()) : bVar.e() == null) && this.f13692g == bVar.f() && this.f13693h.equals(bVar.i()) && this.f13694i == bVar.j() && this.f13695j == bVar.b();
    }

    @Override // androidx.camera.core.impl.b
    public final int f() {
        return this.f13692g;
    }

    @Override // androidx.camera.core.impl.b
    public final Size g() {
        return this.f13688c;
    }

    @Override // androidx.camera.core.impl.b
    public final SurfaceConfig h() {
        return this.f13686a;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f13686a.hashCode() ^ 1000003) * 1000003) ^ this.f13687b) * 1000003) ^ this.f13688c.hashCode()) * 1000003) ^ this.f13689d.hashCode()) * 1000003) ^ this.f13690e.hashCode()) * 1000003;
        Config config = this.f13691f;
        return ((((((((iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003) ^ this.f13692g) * 1000003) ^ this.f13693h.hashCode()) * 1000003) ^ (this.f13694i ? 1231 : 1237)) * 1000003) ^ this.f13695j;
    }

    @Override // androidx.camera.core.impl.b
    public final Range<Integer> i() {
        return this.f13693h;
    }

    @Override // androidx.camera.core.impl.b
    public final boolean j() {
        return this.f13694i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AttachedSurfaceInfo{surfaceConfig=");
        sb2.append(this.f13686a);
        sb2.append(", imageFormat=");
        sb2.append(this.f13687b);
        sb2.append(", size=");
        sb2.append(this.f13688c);
        sb2.append(", dynamicRange=");
        sb2.append(this.f13689d);
        sb2.append(", captureTypes=");
        sb2.append(this.f13690e);
        sb2.append(", implementationOptions=");
        sb2.append(this.f13691f);
        sb2.append(", sessionType=");
        sb2.append(this.f13692g);
        sb2.append(", targetFrameRate=");
        sb2.append(this.f13693h);
        sb2.append(", strictFrameRateRequired=");
        sb2.append(this.f13694i);
        sb2.append(", customMaxFrameRate=");
        return p183l7.h.g(sb2, this.f13695j, "}");
    }
}
