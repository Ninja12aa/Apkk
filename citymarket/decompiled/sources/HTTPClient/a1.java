package HTTPClient;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
class a1 extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    byte[] f29a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f30b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f31c;

    /* renamed from: d, reason: collision with root package name */
    private int[] f32d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f33e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f34f;

    /* renamed from: g, reason: collision with root package name */
    private int f35g;

    /* renamed from: h, reason: collision with root package name */
    private int f36h;

    /* renamed from: i, reason: collision with root package name */
    private int f37i;

    /* renamed from: j, reason: collision with root package name */
    private int f38j;

    /* renamed from: k, reason: collision with root package name */
    private int f39k;

    /* renamed from: l, reason: collision with root package name */
    private int f40l;

    /* renamed from: m, reason: collision with root package name */
    private byte f41m;

    /* renamed from: n, reason: collision with root package name */
    private int f42n;

    /* renamed from: o, reason: collision with root package name */
    private int f43o;

    /* renamed from: p, reason: collision with root package name */
    private byte[] f44p;

    /* renamed from: q, reason: collision with root package name */
    private int f45q;

    /* renamed from: r, reason: collision with root package name */
    private int f46r;

    /* renamed from: s, reason: collision with root package name */
    private int f47s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f48t;

    public a1(InputStream inputStream) {
        super(inputStream);
        this.f29a = new byte[1];
        this.f32d = new int[256];
        this.f44p = new byte[ModuleDescriptor.MODULE_VERSION];
        this.f45q = 0;
        this.f46r = 0;
        this.f47s = 0;
        this.f48t = false;
        b();
    }

    private final void a() {
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f44p;
        int i10 = this.f46r;
        int read = inputStream.read(bArr, i10, (bArr.length - 1) - i10);
        this.f47s = read;
        if (read > 0) {
            this.f46r += read;
        }
    }

    private void b() {
        int read = ((FilterInputStream) this).in.read();
        if (read < 0) {
            throw new EOFException("Failed to read magic number");
        }
        int i10 = (read & j3.f23711c) << 8;
        int read2 = ((FilterInputStream) this).in.read();
        if (read2 < 0) {
            throw new EOFException("Failed to read magic number");
        }
        int i11 = i10 + (read2 & j3.f23711c);
        if (i11 != 8093) {
            throw new IOException("Input not in compress format (read magic number 0x" + Integer.toHexString(i11) + ")");
        }
        int read3 = ((FilterInputStream) this).in.read();
        if (read3 < 0) {
            throw new EOFException("Failed to read header");
        }
        boolean z10 = (read3 & 128) > 0;
        this.f34f = z10;
        int i12 = read3 & 31;
        this.f36h = i12;
        if (i12 > 16) {
            throw new IOException("Stream compressed with " + this.f36h + " bits, but can only handle 16 bits");
        }
        if ((read3 & 32) > 0) {
            throw new IOException("Header extension bit set");
        }
        if ((read3 & 64) > 0) {
            throw new IOException("Header bit 6 set");
        }
        this.f37i = 1 << i12;
        this.f35g = 9;
        int i13 = (1 << 9) - 1;
        this.f38j = i13;
        this.f39k = i13;
        this.f40l = -1;
        this.f41m = (byte) 0;
        this.f43o = z10 ? 257 : 256;
        this.f30b = new int[1 << i12];
        this.f31c = new byte[1 << i12];
        byte[] bArr = new byte[1 << i12];
        this.f33e = bArr;
        this.f42n = bArr.length;
        for (int i14 = j3.f23711c; i14 >= 0; i14--) {
            this.f31c[i14] = (byte) i14;
        }
    }

    private final int c(int i10) {
        int i11 = i10 >> 3;
        byte[] bArr = this.f44p;
        System.arraycopy(bArr, i11, bArr, 0, this.f46r - i11);
        this.f46r -= i11;
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        if (this.f48t) {
            return 0;
        }
        return ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        if (((FilterInputStream) this).in.read(this.f29a, 0, 1) != 1) {
            return -1;
        }
        return this.f29a[0] & UnsignedBytes.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        int i10 = (int) j10;
        int read = read(new byte[i10], 0, i10);
        if (read <= 0) {
            return 0L;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2;
        int i14;
        int c10;
        int i15;
        int i16;
        int i17 = i11;
        synchronized (this) {
            try {
                if (this.f48t) {
                    return -1;
                }
                int[] iArr = this.f30b;
                byte[] bArr3 = this.f31c;
                byte[] bArr4 = this.f33e;
                int i18 = this.f35g;
                int i19 = this.f38j;
                int i20 = this.f37i;
                int i21 = this.f39k;
                int i22 = this.f40l;
                byte b10 = this.f41m;
                int i23 = this.f42n;
                int i24 = this.f43o;
                byte[] bArr5 = this.f44p;
                int i25 = this.f45q;
                int length = bArr4.length - i23;
                if (length > 0) {
                    if (length >= i17) {
                        length = i17;
                    }
                    System.arraycopy(bArr4, i23, bArr, i10, length);
                    i12 = i10 + length;
                    i17 -= length;
                    i23 += length;
                } else {
                    i12 = i10;
                }
                if (i17 == 0) {
                    this.f42n = i23;
                    i15 = i12 - i10;
                } else {
                    int i26 = i17;
                    int i27 = i18;
                    loop0: while (true) {
                        int i28 = i22;
                        if (this.f46r < 64) {
                            a();
                        }
                        if (this.f47s > 0) {
                            int i29 = this.f46r;
                            i13 = (i29 - (i29 % i27)) << 3;
                        } else {
                            i13 = (this.f46r << 3) - (i27 - 1);
                        }
                        int i30 = i26;
                        int i31 = i25;
                        int i32 = i20;
                        int i33 = i23;
                        byte b11 = b10;
                        int i34 = i28;
                        int i35 = i33;
                        while (true) {
                            if (i31 >= i13) {
                                bArr2 = bArr5;
                                i14 = i32;
                                c10 = c(i31);
                                break;
                            }
                            if (i24 > i19) {
                                int i36 = i27 << 3;
                                int i37 = (i31 - 1) + i36;
                                int i38 = i37 - (i37 % i36);
                                i27++;
                                int i39 = i27 == this.f36h ? i32 : (1 << i27) - 1;
                                c10 = c(i38);
                                bArr2 = bArr5;
                                i21 = (1 << i27) - 1;
                                i14 = i32;
                                i19 = i39;
                            } else {
                                int i40 = i31 >> 3;
                                int i41 = i13;
                                int i42 = (((((bArr5[i40 + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr5[i40] & UnsignedBytes.MAX_VALUE)) | ((bArr5[i40 + 2] & UnsignedBytes.MAX_VALUE) << 16)) >> (i31 & 7)) & i21;
                                i31 += i27;
                                bArr2 = bArr5;
                                if (i34 != -1) {
                                    if (i42 == 256 && this.f34f) {
                                        int[] iArr2 = this.f32d;
                                        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                                        int i43 = i27 << 3;
                                        int i44 = (i31 - 1) + i43;
                                        c10 = c(i44 - (i44 % i43));
                                        i14 = i32;
                                        i27 = 9;
                                        i19 = 511;
                                        i21 = 511;
                                        i24 = 256;
                                        break;
                                    }
                                    int length2 = bArr4.length;
                                    if (i42 < i24) {
                                        i16 = i42;
                                    } else {
                                        if (i42 > i24) {
                                            throw new IOException("corrupt input: code=" + i42 + ", free_ent=" + i24);
                                        }
                                        length2--;
                                        bArr4[length2] = b11;
                                        i16 = i34;
                                    }
                                    while (i16 >= 256) {
                                        length2--;
                                        bArr4[length2] = bArr3[i16];
                                        i16 = iArr[i16];
                                    }
                                    b11 = bArr3[i16];
                                    int i45 = i12 + 1;
                                    bArr[i12] = b11;
                                    int i46 = i30 - 1;
                                    int length3 = bArr4.length - length2;
                                    if (length3 >= i46) {
                                        length3 = i46;
                                    }
                                    System.arraycopy(bArr4, length2, bArr, i45, length3);
                                    i12 = i45 + length3;
                                    i30 = i46 - length3;
                                    int i47 = length3 + length2;
                                    int i48 = i32;
                                    if (i24 < i48) {
                                        iArr[i24] = i34;
                                        bArr3[i24] = b11;
                                        i24++;
                                    }
                                    if (i30 == 0) {
                                        this.f35g = i27;
                                        this.f38j = i19;
                                        this.f39k = i21;
                                        this.f40l = i42;
                                        this.f41m = b11;
                                        this.f42n = i47;
                                        this.f43o = i24;
                                        this.f45q = i31;
                                        break loop0;
                                    }
                                    i35 = i47;
                                    i34 = i42;
                                    i32 = i48;
                                    i31 = i31;
                                } else {
                                    if (i42 >= 256) {
                                        throw new IOException("corrupt input: " + i42 + " > 255");
                                    }
                                    b11 = (byte) i42;
                                    bArr[i12] = b11;
                                    i30--;
                                    i34 = i42;
                                    i12++;
                                }
                                bArr5 = bArr2;
                                i13 = i41;
                            }
                        }
                        if (this.f47s <= 0) {
                            this.f35g = i27;
                            this.f38j = i19;
                            this.f39k = i21;
                            this.f40l = i34;
                            this.f41m = b11;
                            this.f42n = i35;
                            this.f43o = i24;
                            this.f45q = c10;
                            this.f48t = true;
                            break;
                        }
                        i25 = c10;
                        i20 = i14;
                        i26 = i30;
                        i22 = i34;
                        b10 = b11;
                        bArr5 = bArr2;
                        i23 = i35;
                    }
                    i15 = i12 - i10;
                }
                return i15;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
