package c0;

import B.AbstractC0020i;
import D.W0;
import android.media.MediaFormat;
import android.util.Size;

/* renamed from: c0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0715d implements InterfaceC0725n {

    /* renamed from: a, reason: collision with root package name */
    public final String f6420a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6421b;

    /* renamed from: c, reason: collision with root package name */
    public final W0 f6422c;

    /* renamed from: d, reason: collision with root package name */
    public final Size f6423d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6424e;

    /* renamed from: f, reason: collision with root package name */
    public final C0716e f6425f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6426g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6427h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6428i;

    public C0715d(String str, int i5, W0 w02, Size size, int i6, C0716e c0716e, int i7, int i8, int i9) {
        this.f6420a = str;
        this.f6421b = i5;
        this.f6422c = w02;
        this.f6423d = size;
        this.f6424e = i6;
        this.f6425f = c0716e;
        this.f6426g = i7;
        this.f6427h = i8;
        this.f6428i = i9;
    }

    public static C0714c d() {
        C0714c c0714c = new C0714c();
        c0714c.f6412b = -1;
        c0714c.f6415e = 1;
        c0714c.f6413c = 2130708361;
        c0714c.f6419i = C0716e.f6429d;
        return c0714c;
    }

    @Override // c0.InterfaceC0725n
    public final W0 a() {
        return this.f6422c;
    }

    @Override // c0.InterfaceC0725n
    public final MediaFormat b() {
        Size size = this.f6423d;
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(this.f6420a, size.getWidth(), size.getHeight());
        createVideoFormat.setInteger("color-format", this.f6424e);
        createVideoFormat.setInteger("bitrate", this.f6428i);
        createVideoFormat.setInteger("frame-rate", this.f6426g);
        createVideoFormat.setInteger("i-frame-interval", this.f6427h);
        int i5 = this.f6421b;
        if (i5 != -1) {
            createVideoFormat.setInteger("profile", i5);
        }
        C0716e c0716e = this.f6425f;
        int i6 = c0716e.f6433a;
        if (i6 != 0) {
            createVideoFormat.setInteger("color-standard", i6);
        }
        int i7 = c0716e.f6434b;
        if (i7 != 0) {
            createVideoFormat.setInteger("color-transfer", i7);
        }
        int i8 = c0716e.f6435c;
        if (i8 != 0) {
            createVideoFormat.setInteger("color-range", i8);
        }
        return createVideoFormat;
    }

    @Override // c0.InterfaceC0725n
    public final String c() {
        return this.f6420a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0715d) {
            C0715d c0715d = (C0715d) obj;
            if (this.f6420a.equals(c0715d.f6420a) && this.f6421b == c0715d.f6421b && this.f6422c.equals(c0715d.f6422c) && this.f6423d.equals(c0715d.f6423d) && this.f6424e == c0715d.f6424e && this.f6425f.equals(c0715d.f6425f) && this.f6426g == c0715d.f6426g && this.f6427h == c0715d.f6427h && this.f6428i == c0715d.f6428i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f6420a.hashCode() ^ 1000003) * 1000003) ^ this.f6421b) * 1000003) ^ this.f6422c.hashCode()) * 1000003) ^ this.f6423d.hashCode()) * 1000003) ^ this.f6424e) * 1000003) ^ this.f6425f.hashCode()) * 1000003) ^ this.f6426g) * 1000003) ^ this.f6427h) * 1000003) ^ this.f6428i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderConfig{mimeType=");
        sb.append(this.f6420a);
        sb.append(", profile=");
        sb.append(this.f6421b);
        sb.append(", inputTimebase=");
        sb.append(this.f6422c);
        sb.append(", resolution=");
        sb.append(this.f6423d);
        sb.append(", colorFormat=");
        sb.append(this.f6424e);
        sb.append(", dataSpace=");
        sb.append(this.f6425f);
        sb.append(", frameRate=");
        sb.append(this.f6426g);
        sb.append(", IFrameInterval=");
        sb.append(this.f6427h);
        sb.append(", bitrate=");
        return AbstractC0020i.k(sb, this.f6428i, "}");
    }
}
