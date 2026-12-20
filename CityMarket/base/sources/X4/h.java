package X4;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U4.c f9405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9406b;

    public h(@NonNull U4.c cVar, @NonNull byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f9405a = cVar;
        this.f9406b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f9405a.equals(hVar.f9405a)) {
            return Arrays.equals(this.f9406b, hVar.f9406b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f9405a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9406b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f9405a + ", bytes=[...]}";
    }
}
