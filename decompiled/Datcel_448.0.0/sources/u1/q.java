package u1;

import a1.H;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16456b;

    /* renamed from: c, reason: collision with root package name */
    public final H f16457c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16458d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f16459e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (r7.equals("cbc1") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q(boolean z8, String str, int i9, byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = 2;
        char c3 = 0;
        AbstractC1506a.c((i9 == 0) ^ (bArr2 == null));
        this.f16455a = z8;
        this.f16456b = str;
        this.f16458d = i9;
        this.f16459e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    break;
                case 3046671:
                    if (str.equals("cbcs")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3049879:
                    if (str.equals("cenc")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3049895:
                    if (str.equals("cens")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                case 1:
                    break;
                default:
                    AbstractC1506a.A("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                case 2:
                case 3:
                    i12 = 1;
                    break;
            }
            this.f16457c = new H(i12, bArr, i10, i11);
        }
        i12 = 1;
        this.f16457c = new H(i12, bArr, i10, i11);
    }
}
