package androidx.camera.core.impl;

import O.K;
import androidx.camera.core.F;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends SessionConfig.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f13699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<K> f13700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f13704f;

    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    public static final class b extends SessionConfig.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K f13705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<K> f13706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f13707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f13708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F f13709e;

        public final e a() {
            String strL = this.f13705a == null ? " surface" : "";
            if (this.f13706b == null) {
                strL = strL.concat(" sharedSurfaces");
            }
            if (this.f13707c == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " mirrorMode");
            }
            if (this.f13708d == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " surfaceGroupId");
            }
            if (this.f13709e == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " dynamicRange");
            }
            if (strL.isEmpty()) {
                return new e(this.f13705a, this.f13706b, null, this.f13707c.intValue(), this.f13708d.intValue(), this.f13709e);
            }
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }
    }

    private e(K k10, List<K> list, String str, int i10, int i11, F f10) {
        this.f13699a = k10;
        this.f13700b = list;
        this.f13701c = str;
        this.f13702d = i10;
        this.f13703e = i11;
        this.f13704f = f10;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final F b() {
        return this.f13704f;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final int c() {
        return this.f13702d;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final String d() {
        return this.f13701c;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final List<K> e() {
        return this.f13700b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SessionConfig.f)) {
            return false;
        }
        SessionConfig.f fVar = (SessionConfig.f) obj;
        return this.f13699a.equals(fVar.f()) && this.f13700b.equals(fVar.e()) && ((str = this.f13701c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f13702d == fVar.c() && this.f13703e == fVar.g() && this.f13704f.equals(fVar.b());
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final K f() {
        return this.f13699a;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public final int g() {
        return this.f13703e;
    }

    public final int hashCode() {
        int iHashCode = (((this.f13699a.hashCode() ^ 1000003) * 1000003) ^ this.f13700b.hashCode()) * 1000003;
        String str = this.f13701c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f13702d) * 1000003) ^ this.f13703e) * 1000003) ^ this.f13704f.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.f13699a + ", sharedSurfaces=" + this.f13700b + ", physicalCameraId=" + this.f13701c + ", mirrorMode=" + this.f13702d + ", surfaceGroupId=" + this.f13703e + ", dynamicRange=" + this.f13704f + "}";
    }
}
