package androidx.media;

import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    int f3861a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f3862b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f3863c = 0;

    /* renamed from: d, reason: collision with root package name */
    int f3864d = -1;

    public int a() {
        return this.f3862b;
    }

    public int b() {
        int i6 = this.f3863c;
        int c7 = c();
        if (c7 == 6) {
            i6 |= 4;
        } else if (c7 == 7) {
            i6 |= 1;
        }
        return i6 & 273;
    }

    public int c() {
        int i6 = this.f3864d;
        if (i6 != -1) {
            return i6;
        }
        return AudioAttributesCompat.a(false, this.f3863c, this.f3861a);
    }

    public int d() {
        return this.f3861a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f3862b != audioAttributesImplBase.a() || this.f3863c != audioAttributesImplBase.b() || this.f3861a != audioAttributesImplBase.d() || this.f3864d != audioAttributesImplBase.f3864d) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3862b), Integer.valueOf(this.f3863c), Integer.valueOf(this.f3861a), Integer.valueOf(this.f3864d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f3864d != -1) {
            sb.append(" stream=");
            sb.append(this.f3864d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f3861a));
        sb.append(" content=");
        sb.append(this.f3862b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f3863c).toUpperCase());
        return sb.toString();
    }
}
