package androidx.media;

import java.util.Arrays;

/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    int f4004a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f4005b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f4006c = 0;

    /* renamed from: d, reason: collision with root package name */
    int f4007d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f4005b;
    }

    public int b() {
        int i10 = this.f4006c;
        int c10 = c();
        if (c10 == 6) {
            i10 |= 4;
        } else if (c10 == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f4007d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f4006c, this.f4004a);
    }

    public int d() {
        return this.f4004a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4005b == audioAttributesImplBase.a() && this.f4006c == audioAttributesImplBase.b() && this.f4004a == audioAttributesImplBase.d() && this.f4007d == audioAttributesImplBase.f4007d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4005b), Integer.valueOf(this.f4006c), Integer.valueOf(this.f4004a), Integer.valueOf(this.f4007d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f4007d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f4007d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f4004a));
        sb2.append(" content=");
        sb2.append(this.f4005b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f4006c).toUpperCase());
        return sb2.toString();
    }
}
