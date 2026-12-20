package HTTPClient;

import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.ConnectionResult;
import com.google.common.primitives.UnsignedBytes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
class e extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f81a;

    /* renamed from: b, reason: collision with root package name */
    private int f82b;

    /* renamed from: c, reason: collision with root package name */
    private int f83c;

    /* renamed from: d, reason: collision with root package name */
    private int f84d;

    /* renamed from: e, reason: collision with root package name */
    private int f85e;

    e(InputStream inputStream) {
        super(inputStream);
        this.f81a = new byte[CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE];
        this.f82b = 0;
        this.f83c = 0;
        this.f84d = -1;
        this.f85e = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
    }

    private final void a() {
        int i10 = this.f84d;
        if (i10 > 0) {
            int i11 = this.f83c;
            byte[] bArr = this.f81a;
            if (i11 >= bArr.length) {
                System.arraycopy(bArr, i10, bArr, 0, i11 - i10);
                this.f82b = this.f83c - this.f84d;
            }
        } else if (i10 != 0 || this.f83c >= this.f81a.length) {
            this.f82b = 0;
        }
        this.f83c = this.f82b;
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr2 = this.f81a;
        int i12 = this.f82b;
        int read = inputStream.read(bArr2, i12, bArr2.length - i12 < 524288 ? bArr2.length - i12 : 524288);
        if (read > 0) {
            this.f83c = this.f82b + read;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i10 = this.f83c - this.f82b;
        if (i10 == 0) {
            return ((FilterInputStream) this).in.available();
        }
        try {
            return i10 + ((FilterInputStream) this).in.available();
        } catch (IOException unused) {
            return i10;
        }
    }

    void b() {
        this.f84d = this.f82b;
    }

    int c(byte[] bArr, int[] iArr) {
        int e10 = b1.e(bArr, iArr, this.f81a, this.f84d, this.f82b);
        if (e10 == -1) {
            int i10 = this.f82b;
            this.f84d = i10 > bArr.length ? i10 - bArr.length : 0;
            return e10;
        }
        int length = e10 + bArr.length;
        int i11 = this.f82b - length;
        this.f82b = length;
        this.f84d = -1;
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.f82b >= this.f83c) {
            a();
        }
        int i10 = this.f83c;
        int i11 = this.f82b;
        if (i10 <= i11) {
            return -1;
        }
        byte[] bArr = this.f81a;
        this.f82b = i11 + 1;
        return bArr[i11] & UnsignedBytes.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        int i10 = this.f83c;
        int i11 = this.f82b;
        long j11 = i10 - i11;
        if (j10 <= j11) {
            this.f82b = (int) (i11 + j10);
            return j10;
        }
        this.f82b = i10;
        return j11 + ((FilterInputStream) this).in.skip(j10 - j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 <= 0) {
            return 0;
        }
        int i12 = this.f82b;
        int i13 = this.f83c;
        if (i12 >= i13 && i11 >= this.f85e && this.f84d < 0) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (i11 >= 524288) {
                i11 = 524288;
            }
            return inputStream.read(bArr, i10, i11);
        }
        if (i12 >= i13) {
            a();
        }
        int i14 = this.f82b;
        int i15 = this.f83c;
        if (i14 >= i15) {
            return -1;
        }
        int i16 = i15 - i14;
        if (i11 > i16) {
            i11 = i16;
        }
        System.arraycopy(this.f81a, i14, bArr, i10, i11);
        this.f82b += i11;
        return i11;
    }
}
