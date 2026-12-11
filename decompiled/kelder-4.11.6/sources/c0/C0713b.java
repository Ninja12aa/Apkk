package c0;

import B.AbstractC0020i;
import D.W0;
import android.media.MediaFormat;

/* renamed from: c0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713b implements InterfaceC0725n {

    /* renamed from: a, reason: collision with root package name */
    public final String f6405a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6406b;

    /* renamed from: c, reason: collision with root package name */
    public final W0 f6407c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6408d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6409e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6410f;

    public C0713b(String str, int i5, W0 w02, int i6, int i7, int i8) {
        this.f6405a = str;
        this.f6406b = i5;
        this.f6407c = w02;
        this.f6408d = i6;
        this.f6409e = i7;
        this.f6410f = i8;
    }

    @Override // c0.InterfaceC0725n
    public final W0 a() {
        return this.f6407c;
    }

    @Override // c0.InterfaceC0725n
    public final MediaFormat b() {
        String str = this.f6405a;
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, this.f6409e, this.f6410f);
        createAudioFormat.setInteger("bitrate", this.f6408d);
        int i5 = this.f6406b;
        if (i5 != -1) {
            if (str.equals("audio/mp4a-latm")) {
                createAudioFormat.setInteger("aac-profile", i5);
                return createAudioFormat;
            }
            createAudioFormat.setInteger("profile", i5);
        }
        return createAudioFormat;
    }

    @Override // c0.InterfaceC0725n
    public final String c() {
        return this.f6405a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0713b) {
            C0713b c0713b = (C0713b) obj;
            if (this.f6405a.equals(c0713b.f6405a) && this.f6406b == c0713b.f6406b && this.f6407c.equals(c0713b.f6407c) && this.f6408d == c0713b.f6408d && this.f6409e == c0713b.f6409e && this.f6410f == c0713b.f6410f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.f6405a.hashCode() ^ 1000003) * 1000003) ^ this.f6406b) * 1000003) ^ this.f6407c.hashCode()) * 1000003) ^ this.f6408d) * 1000003) ^ this.f6409e) * 1000003) ^ this.f6410f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioEncoderConfig{mimeType=");
        sb.append(this.f6405a);
        sb.append(", profile=");
        sb.append(this.f6406b);
        sb.append(", inputTimebase=");
        sb.append(this.f6407c);
        sb.append(", bitrate=");
        sb.append(this.f6408d);
        sb.append(", sampleRate=");
        sb.append(this.f6409e);
        sb.append(", channelCount=");
        return AbstractC0020i.k(sb, this.f6410f, "}");
    }
}
