package V;

import B.AbstractC0020i;
import android.util.Range;

/* renamed from: V.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185a {

    /* renamed from: f, reason: collision with root package name */
    public static final Range f3322f = new Range(0, Integer.MAX_VALUE);

    /* renamed from: g, reason: collision with root package name */
    public static final Range f3323g = new Range(0, Integer.MAX_VALUE);

    /* renamed from: a, reason: collision with root package name */
    public final Range f3324a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3325b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3326c;

    /* renamed from: d, reason: collision with root package name */
    public final Range f3327d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3328e;

    static {
        C.l a3 = a();
        a3.f433W = 0;
        a3.d();
    }

    public C0185a(Range range, int i5, int i6, Range range2, int i7) {
        this.f3324a = range;
        this.f3325b = i5;
        this.f3326c = i6;
        this.f3327d = range2;
        this.f3328e = i7;
    }

    public static C.l a() {
        C.l lVar = new C.l();
        lVar.f431U = -1;
        lVar.f432V = -1;
        lVar.f433W = -1;
        Range range = f3322f;
        if (range == null) {
            throw new NullPointerException("Null bitrate");
        }
        lVar.f430T = range;
        Range range2 = f3323g;
        if (range2 == null) {
            throw new NullPointerException("Null sampleRate");
        }
        lVar.f429S = range2;
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0185a) {
            C0185a c0185a = (C0185a) obj;
            if (this.f3324a.equals(c0185a.f3324a) && this.f3325b == c0185a.f3325b && this.f3326c == c0185a.f3326c && this.f3327d.equals(c0185a.f3327d) && this.f3328e == c0185a.f3328e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f3324a.hashCode() ^ 1000003) * 1000003) ^ this.f3325b) * 1000003) ^ this.f3326c) * 1000003) ^ this.f3327d.hashCode()) * 1000003) ^ this.f3328e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioSpec{bitrate=");
        sb.append(this.f3324a);
        sb.append(", sourceFormat=");
        sb.append(this.f3325b);
        sb.append(", source=");
        sb.append(this.f3326c);
        sb.append(", sampleRate=");
        sb.append(this.f3327d);
        sb.append(", channelCount=");
        return AbstractC0020i.k(sb, this.f3328e, "}");
    }
}
