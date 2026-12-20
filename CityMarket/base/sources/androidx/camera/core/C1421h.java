package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: androidx.camera.core.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1421h extends n0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f13619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f13620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13621c;

    /* JADX INFO: renamed from: androidx.camera.core.h$b */
    /* JADX INFO: compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
    public static final class b extends n0.a.AbstractC0184a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Size f13622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Rect f13623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f13624c;
    }

    private C1421h(Size size, Rect rect, int i10) {
        this.f13619a = size;
        this.f13620b = rect;
        this.f13621c = i10;
    }

    @Override // androidx.camera.core.n0.a
    public final Rect a() {
        return this.f13620b;
    }

    @Override // androidx.camera.core.n0.a
    public final Size b() {
        return this.f13619a;
    }

    @Override // androidx.camera.core.n0.a
    public final int c() {
        return this.f13621c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0.a)) {
            return false;
        }
        n0.a aVar = (n0.a) obj;
        return this.f13619a.equals(aVar.b()) && this.f13620b.equals(aVar.a()) && this.f13621c == aVar.c();
    }

    public final int hashCode() {
        return ((((this.f13619a.hashCode() ^ 1000003) * 1000003) ^ this.f13620b.hashCode()) * 1000003) ^ this.f13621c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResolutionInfoInternal{resolution=");
        sb2.append(this.f13619a);
        sb2.append(", cropRect=");
        sb2.append(this.f13620b);
        sb2.append(", rotationDegrees=");
        return p183l7.h.g(sb2, this.f13621c, "}");
    }
}
