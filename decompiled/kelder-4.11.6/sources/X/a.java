package X;

import D.C0075d;
import D.C0079f;
import D.InterfaceC0072b0;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements InterfaceC0072b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3636a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3637b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3638c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3639d;

    /* renamed from: e, reason: collision with root package name */
    public final C0075d f3640e;

    /* renamed from: f, reason: collision with root package name */
    public final C0079f f3641f;

    public a(int i5, int i6, List list, List list2, C0075d c0075d, C0079f c0079f) {
        this.f3636a = i5;
        this.f3637b = i6;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f3638c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f3639d = list2;
        this.f3640e = c0075d;
        if (c0079f == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f3641f = c0079f;
    }

    @Override // D.InterfaceC0072b0
    public final int a() {
        return this.f3637b;
    }

    @Override // D.InterfaceC0072b0
    public final List b() {
        return this.f3638c;
    }

    @Override // D.InterfaceC0072b0
    public final List c() {
        return this.f3639d;
    }

    @Override // D.InterfaceC0072b0
    public final int d() {
        return this.f3636a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3636a == aVar.f3636a && this.f3637b == aVar.f3637b && this.f3638c.equals(aVar.f3638c) && this.f3639d.equals(aVar.f3639d)) {
                C0075d c0075d = aVar.f3640e;
                C0075d c0075d2 = this.f3640e;
                if (c0075d2 != null ? c0075d2.equals(c0075d) : c0075d == null) {
                    if (this.f3641f.equals(aVar.f3641f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f3636a ^ 1000003) * 1000003) ^ this.f3637b) * 1000003) ^ this.f3638c.hashCode()) * 1000003) ^ this.f3639d.hashCode()) * 1000003;
        C0075d c0075d = this.f3640e;
        return ((hashCode ^ (c0075d == null ? 0 : c0075d.hashCode())) * 1000003) ^ this.f3641f.hashCode();
    }

    public final String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f3636a + ", recommendedFileFormat=" + this.f3637b + ", audioProfiles=" + this.f3638c + ", videoProfiles=" + this.f3639d + ", defaultAudioProfile=" + this.f3640e + ", defaultVideoProfile=" + this.f3641f + "}";
    }
}
