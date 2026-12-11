package V;

import java.io.File;

/* renamed from: V.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0188d {

    /* renamed from: a, reason: collision with root package name */
    public final long f3335a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3336b;

    /* renamed from: c, reason: collision with root package name */
    public final File f3337c;

    public C0188d(long j, long j6, File file) {
        this.f3335a = j;
        this.f3336b = j6;
        this.f3337c = file;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0188d)) {
            return false;
        }
        C0188d c0188d = (C0188d) obj;
        return this.f3335a == c0188d.f3335a && this.f3336b == c0188d.f3336b && this.f3337c.equals(c0188d.f3337c);
    }

    public final int hashCode() {
        long j = this.f3335a;
        int i5 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f3336b;
        return ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * (-721379959)) ^ this.f3337c.hashCode();
    }

    public final String toString() {
        return "FileOutputOptionsInternal{fileSizeLimit=" + this.f3335a + ", durationLimitMillis=" + this.f3336b + ", location=null, file=" + this.f3337c + "}";
    }
}
