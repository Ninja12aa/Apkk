package p227o5;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f33919g;

    public v(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f33919g = bArr;
    }

    @Override // p227o5.u
    public final byte[] M3() {
        return this.f33919g;
    }
}
