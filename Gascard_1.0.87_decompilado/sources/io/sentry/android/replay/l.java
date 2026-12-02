package io.sentry.android.replay;

import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final File f9619a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9620b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9621c;

    public l(File file, long j, String str) {
        G5.i.f("screenshot", file);
        this.f9619a = file;
        this.f9620b = j;
        this.f9621c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (G5.i.a(this.f9619a, lVar.f9619a) && this.f9620b == lVar.f9620b && G5.i.a(this.f9621c, lVar.f9621c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (Long.hashCode(this.f9620b) + (this.f9619a.hashCode() * 31)) * 31;
        String str = this.f9621c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "ReplayFrame(screenshot=" + this.f9619a + ", timestamp=" + this.f9620b + ", screen=" + this.f9621c + ')';
    }
}
