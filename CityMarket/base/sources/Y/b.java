package Y;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f9862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f9865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f9866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9869h;

    public b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f9862a = uuid;
        this.f9863b = i10;
        this.f9864c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f9865d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f9866e = size;
        this.f9867f = i12;
        this.f9868g = z10;
        this.f9869h = z11;
    }

    @Override // Y.e
    public final Rect a() {
        return this.f9865d;
    }

    @Override // Y.e
    public final int b() {
        return this.f9864c;
    }

    @Override // Y.e
    public final int c() {
        return this.f9867f;
    }

    @Override // Y.e
    public final Size d() {
        return this.f9866e;
    }

    @Override // Y.e
    public final int e() {
        return this.f9863b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f9862a.equals(eVar.f()) && this.f9863b == eVar.e() && this.f9864c == eVar.b() && this.f9865d.equals(eVar.a()) && this.f9866e.equals(eVar.d()) && this.f9867f == eVar.c() && this.f9868g == eVar.g() && this.f9869h == eVar.h();
    }

    @Override // Y.e
    public final UUID f() {
        return this.f9862a;
    }

    @Override // Y.e
    public final boolean g() {
        return this.f9868g;
    }

    @Override // Y.e
    public final boolean h() {
        return this.f9869h;
    }

    public final int hashCode() {
        return ((((((((((((((this.f9862a.hashCode() ^ 1000003) * 1000003) ^ this.f9863b) * 1000003) ^ this.f9864c) * 1000003) ^ this.f9865d.hashCode()) * 1000003) ^ this.f9866e.hashCode()) * 1000003) ^ this.f9867f) * 1000003) ^ (this.f9868g ? 1231 : 1237)) * 1000003) ^ (this.f9869h ? 1231 : 1237);
    }

    public final String toString() {
        return "OutConfig{getUuid=" + this.f9862a + ", getTargets=" + this.f9863b + ", getFormat=" + this.f9864c + ", getCropRect=" + this.f9865d + ", getSize=" + this.f9866e + ", getRotationDegrees=" + this.f9867f + ", isMirroring=" + this.f9868g + ", shouldRespectInputCropRect=" + this.f9869h + "}";
    }
}
