package io.sentry.android.replay;

import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final File f9588a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9589b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9590c;

    public e(File file, int i6, long j) {
        this.f9588a = file;
        this.f9589b = i6;
        this.f9590c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (G5.i.a(this.f9588a, eVar.f9588a) && this.f9589b == eVar.f9589b && this.f9590c == eVar.f9590c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9590c) + ((Integer.hashCode(this.f9589b) + (this.f9588a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GeneratedVideo(video=" + this.f9588a + ", frameCount=" + this.f9589b + ", duration=" + this.f9590c + ')';
    }
}
