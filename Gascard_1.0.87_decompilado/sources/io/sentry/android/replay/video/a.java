package io.sentry.android.replay.video;

import G5.i;
import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final File f9735a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9736b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9737c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9738d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9739e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9740f = "video/avc";

    public a(File file, int i6, int i7, int i8, int i9) {
        this.f9735a = file;
        this.f9736b = i6;
        this.f9737c = i7;
        this.f9738d = i8;
        this.f9739e = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (i.a(this.f9735a, aVar.f9735a) && this.f9736b == aVar.f9736b && this.f9737c == aVar.f9737c && this.f9738d == aVar.f9738d && this.f9739e == aVar.f9739e && i.a(this.f9740f, aVar.f9740f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9740f.hashCode() + ((Integer.hashCode(this.f9739e) + ((Integer.hashCode(this.f9738d) + ((Integer.hashCode(this.f9737c) + ((Integer.hashCode(this.f9736b) + (this.f9735a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MuxerConfig(file=" + this.f9735a + ", recordingWidth=" + this.f9736b + ", recordingHeight=" + this.f9737c + ", frameRate=" + this.f9738d + ", bitRate=" + this.f9739e + ", mimeType=" + this.f9740f + ')';
    }
}
