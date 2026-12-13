package N5;

import Q4.i;
import android.net.Uri;
import s3.k;

/* loaded from: classes.dex */
public final class e extends d {
    public final Uri m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f4762n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4763o;

    public e(k kVar, i iVar, Uri uri, byte[] bArr, long j9, int i9, boolean z8) {
        super(kVar, iVar);
        if (j9 < 0) {
            this.f4752a = new IllegalArgumentException("offset cannot be negative");
        }
        this.f4763o = i9;
        this.m = uri;
        this.f4762n = i9 <= 0 ? null : bArr;
        q("X-Goog-Upload-Protocol", "resumable");
        if (z8 && i9 > 0) {
            q("X-Goog-Upload-Command", "upload, finalize");
        } else if (z8) {
            q("X-Goog-Upload-Command", "finalize");
        } else {
            q("X-Goog-Upload-Command", "upload");
        }
        q("X-Goog-Upload-Offset", Long.toString(j9));
    }

    @Override // N5.c
    public final String d() {
        return "POST";
    }

    @Override // N5.c
    public final byte[] f() {
        return this.f4762n;
    }

    @Override // N5.c
    public final int g() {
        int i9 = this.f4763o;
        if (i9 > 0) {
            return i9;
        }
        return 0;
    }

    @Override // N5.c
    public final Uri k() {
        return this.m;
    }
}
