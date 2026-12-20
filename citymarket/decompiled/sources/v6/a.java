package v6;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f34662a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f34663b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -9, -9, -9, -9, -9, -9, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9};

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f34664c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f34665d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -9, -9, -9, -9, 63, -9, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9};

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f34666e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f34667f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9};

    /* renamed from: v6.a$a, reason: collision with other inner class name */
    public static class C0297a extends FilterOutputStream {

        /* renamed from: a, reason: collision with root package name */
        private boolean f34668a;

        /* renamed from: b, reason: collision with root package name */
        private int f34669b;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f34670c;

        /* renamed from: d, reason: collision with root package name */
        private int f34671d;

        /* renamed from: e, reason: collision with root package name */
        private int f34672e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f34673f;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f34674g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f34675h;

        /* renamed from: i, reason: collision with root package name */
        private int f34676i;

        /* renamed from: j, reason: collision with root package name */
        private byte[] f34677j;

        public C0297a(OutputStream outputStream, int i10) {
            super(outputStream);
            this.f34673f = (i10 & 8) != 8;
            boolean z10 = (i10 & 1) == 1;
            this.f34668a = z10;
            int i11 = z10 ? 3 : 4;
            this.f34671d = i11;
            this.f34670c = new byte[i11];
            this.f34669b = 0;
            this.f34672e = 0;
            this.f34675h = false;
            this.f34674g = new byte[4];
            this.f34676i = i10;
            a.m(i10);
            this.f34677j = a.n(i10);
        }

        public void a() {
            int i10 = this.f34669b;
            if (i10 > 0) {
                if (!this.f34668a) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(a.j(this.f34674g, this.f34670c, i10, this.f34676i));
                this.f34669b = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
            super.close();
            this.f34670c = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) {
            if (this.f34675h) {
                ((FilterOutputStream) this).out.write(i10);
                return;
            }
            if (this.f34668a) {
                byte[] bArr = this.f34670c;
                int i11 = this.f34669b;
                int i12 = i11 + 1;
                this.f34669b = i12;
                bArr[i11] = (byte) i10;
                int i13 = this.f34671d;
                if (i12 < i13) {
                    return;
                }
                ((FilterOutputStream) this).out.write(a.j(this.f34674g, bArr, i13, this.f34676i));
                int i14 = this.f34672e + 4;
                this.f34672e = i14;
                if (this.f34673f && i14 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f34672e = 0;
                }
            } else {
                byte b10 = this.f34677j[i10 & j3.f23712d];
                if (b10 <= -5) {
                    if (b10 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr2 = this.f34670c;
                int i15 = this.f34669b;
                int i16 = i15 + 1;
                this.f34669b = i16;
                bArr2[i15] = (byte) i10;
                if (i16 < this.f34671d) {
                    return;
                }
                ((FilterOutputStream) this).out.write(this.f34674g, 0, a.h(bArr2, 0, this.f34674g, 0, this.f34676i));
            }
            this.f34669b = 0;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            if (this.f34675h) {
                ((FilterOutputStream) this).out.write(bArr, i10, i11);
                return;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                write(bArr[i10 + i12]);
            }
        }
    }

    public static byte[] e(String str) {
        return f(str, 0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x0054
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static byte[] f(java.lang.String r5, int r6) {
        /*
            java.lang.String r0 = "UTF-8"
            byte[] r5 = r5.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L7
            goto Lb
        L7:
            byte[] r5 = r5.getBytes()
        Lb:
            int r0 = r5.length
            r1 = 0
            byte[] r5 = g(r5, r1, r0, r6)
            if (r5 == 0) goto L7c
            int r6 = r5.length
            r0 = 4
            if (r6 < r0) goto L7c
            r6 = r5[r1]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r0 = 1
            r0 = r5[r0]
            int r0 = r0 << 8
            r2 = 65280(0xff00, float:9.1477E-41)
            r0 = r0 & r2
            r6 = r6 | r0
            r0 = 35615(0x8b1f, float:4.9907E-41)
            if (r0 != r6) goto L7c
            r6 = 2048(0x800, float:2.87E-42)
            byte[] r6 = new byte[r6]
            r0 = 0
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            r2.<init>()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L64
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L64
            java.util.zip.GZIPInputStream r4 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5e
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5e
        L3e:
            int r0 = r4.read(r6)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            if (r0 < 0) goto L4d
            r2.write(r6, r1, r0)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            goto L3e
        L48:
            r5 = move-exception
        L49:
            r0 = r2
            goto L6e
        L4b:
            r0 = r2
            goto L78
        L4d:
            byte[] r5 = r2.toByteArray()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            r2.close()     // Catch: java.lang.Exception -> L54
        L54:
            r4.close()     // Catch: java.lang.Exception -> L57
        L57:
            r3.close()     // Catch: java.lang.Exception -> L7c
            goto L7c
        L5b:
            r5 = move-exception
            r4 = r0
            goto L49
        L5e:
            r4 = r0
            goto L4b
        L60:
            r5 = move-exception
            r3 = r0
            r4 = r3
            goto L49
        L64:
            r3 = r0
            r4 = r3
            goto L4b
        L67:
            r5 = move-exception
            r3 = r0
            r4 = r3
            goto L6e
        L6b:
            r3 = r0
            r4 = r3
            goto L78
        L6e:
            r0.close()     // Catch: java.lang.Exception -> L71
        L71:
            r4.close()     // Catch: java.lang.Exception -> L74
        L74:
            r3.close()     // Catch: java.lang.Exception -> L77
        L77:
            throw r5
        L78:
            r0.close()     // Catch: java.lang.Exception -> L54
            goto L54
        L7c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.a.f(java.lang.String, int):byte[]");
    }

    public static byte[] g(byte[] bArr, int i10, int i11, int i12) {
        byte[] n10 = n(i12);
        byte[] bArr2 = new byte[(i11 * 3) / 4];
        byte[] bArr3 = new byte[4];
        int i13 = 0;
        int i14 = 0;
        for (int i15 = i10; i15 < i10 + i11; i15++) {
            byte b10 = (byte) (bArr[i15] & Ascii.DEL);
            byte b11 = n10[b10];
            if (b11 < -5) {
                System.err.println("Bad Base64 input character at " + i15 + ": " + ((int) bArr[i15]) + "(decimal)");
                return null;
            }
            if (b11 >= -1) {
                int i16 = i13 + 1;
                bArr3[i13] = b10;
                if (i16 > 3) {
                    i14 += h(bArr3, 0, bArr2, i14, i12);
                    if (b10 == 61) {
                        break;
                    }
                    i13 = 0;
                } else {
                    i13 = i16;
                }
            }
        }
        byte[] bArr4 = new byte[i14];
        System.arraycopy(bArr2, 0, bArr4, 0, i14);
        return bArr4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        byte[] n10 = n(i12);
        int i13 = i10 + 2;
        byte b10 = bArr[i13];
        if (b10 == 61) {
            bArr2[i11] = (byte) ((((n10[bArr[i10 + 1]] & UnsignedBytes.MAX_VALUE) << 12) | ((n10[bArr[i10]] & UnsignedBytes.MAX_VALUE) << 18)) >>> 16);
            return 1;
        }
        int i14 = i10 + 3;
        byte b11 = bArr[i14];
        if (b11 == 61) {
            int i15 = ((n10[bArr[i10 + 1]] & UnsignedBytes.MAX_VALUE) << 12) | ((n10[bArr[i10]] & UnsignedBytes.MAX_VALUE) << 18) | ((n10[b10] & UnsignedBytes.MAX_VALUE) << 6);
            bArr2[i11] = (byte) (i15 >>> 16);
            bArr2[i11 + 1] = (byte) (i15 >>> 8);
            return 2;
        }
        try {
            int i16 = ((n10[b10] & UnsignedBytes.MAX_VALUE) << 6) | ((n10[bArr[i10]] & UnsignedBytes.MAX_VALUE) << 18) | ((n10[bArr[i10 + 1]] & UnsignedBytes.MAX_VALUE) << 12) | (n10[b11] & UnsignedBytes.MAX_VALUE);
            bArr2[i11] = (byte) (i16 >> 16);
            bArr2[i11 + 1] = (byte) (i16 >> 8);
            bArr2[i11 + 2] = (byte) i16;
            return 3;
        } catch (Exception unused) {
            PrintStream printStream = System.out;
            printStream.println("" + ((int) bArr[i10]) + ": " + ((int) n10[bArr[i10]]));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            int i17 = i10 + 1;
            sb2.append((int) bArr[i17]);
            sb2.append(": ");
            sb2.append((int) n10[bArr[i17]]);
            printStream.println(sb2.toString());
            printStream.println("" + ((int) bArr[i13]) + ": " + ((int) n10[bArr[i13]]));
            printStream.println("" + ((int) bArr[i14]) + ": " + ((int) n10[bArr[i14]]));
            return -1;
        }
    }

    private static byte[] i(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] m10 = m(i13);
        int i14 = (i11 > 0 ? (bArr[i10] << Ascii.CAN) >>> 8 : 0) | (i11 > 1 ? (bArr[i10 + 1] << Ascii.CAN) >>> 16 : 0) | (i11 > 2 ? (bArr[i10 + 2] << Ascii.CAN) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = m10[i14 >>> 18];
            bArr2[i12 + 1] = m10[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 == 2) {
            bArr2[i12] = m10[i14 >>> 18];
            bArr2[i12 + 1] = m10[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = m10[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 != 3) {
            return bArr2;
        }
        bArr2[i12] = m10[i14 >>> 18];
        bArr2[i12 + 1] = m10[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = m10[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = m10[i14 & 63];
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] j(byte[] bArr, byte[] bArr2, int i10, int i11) {
        i(bArr2, 0, i10, bArr, 0, i11);
        return bArr;
    }

    public static String k(byte[] bArr) {
        return l(bArr, 0, bArr.length, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [v6.a$a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [v6.a$a] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.OutputStream, v6.a$a] */
    public static String l(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        GZIPOutputStream gZIPOutputStream;
        int i14 = i12 & 8;
        ?? r32 = i12 & 2;
        ?? r52 = 2;
        if (r32 == 2) {
            OutputStream outputStream = null;
            try {
                try {
                    r32 = new ByteArrayOutputStream();
                } catch (Throwable th) {
                    th = th;
                    outputStream = 1;
                }
            } catch (IOException e10) {
                e = e10;
                r32 = 0;
                gZIPOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                r32 = 0;
                r52 = 0;
            }
            try {
                r52 = new C0297a(r32, i12 | 1);
            } catch (IOException e11) {
                e = e11;
                gZIPOutputStream = null;
                r32 = r32;
                r52 = gZIPOutputStream;
                e.printStackTrace();
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused) {
                }
                try {
                    r52.close();
                } catch (Exception unused2) {
                }
                try {
                    r32.close();
                } catch (Exception unused3) {
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                r52 = 0;
            }
            try {
                gZIPOutputStream = new GZIPOutputStream(r52);
                try {
                    gZIPOutputStream.write(bArr, i10, i11);
                    gZIPOutputStream.close();
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        r52.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        r32.close();
                    } catch (Exception unused6) {
                    }
                    try {
                        return new String(r32.toByteArray(), "UTF-8");
                    } catch (UnsupportedEncodingException unused7) {
                        return new String(r32.toByteArray());
                    }
                } catch (IOException e12) {
                    e = e12;
                    e.printStackTrace();
                    gZIPOutputStream.close();
                    r52.close();
                    r32.close();
                    return null;
                }
            } catch (IOException e13) {
                e = e13;
                gZIPOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                try {
                    outputStream.close();
                } catch (Exception unused8) {
                }
                try {
                    r52.close();
                } catch (Exception unused9) {
                }
                try {
                    r32.close();
                    throw th;
                } catch (Exception unused10) {
                    throw th;
                }
            }
        } else {
            boolean z10 = i14 == 0;
            int i15 = (i11 * 4) / 3;
            byte[] bArr2 = new byte[(i11 % 3 > 0 ? 4 : 0) + i15 + (z10 ? i15 / 76 : 0)];
            int i16 = i11 - 2;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < i16) {
                int i20 = i17;
                i(bArr, i17 + i10, 3, bArr2, i18, i12);
                int i21 = i19 + 4;
                if (z10 && i21 == 76) {
                    bArr2[i18 + 4] = 10;
                    i18++;
                    i19 = 0;
                } else {
                    i19 = i21;
                }
                i17 = i20 + 3;
                i18 += 4;
            }
            int i22 = i17;
            if (i22 < i11) {
                i(bArr, i22 + i10, i11 - i22, bArr2, i18, i12);
                i18 += 4;
            }
            int i23 = i18;
            try {
                i13 = 0;
                try {
                    return new String(bArr2, 0, i23, "UTF-8");
                } catch (UnsupportedEncodingException unused11) {
                    return new String(bArr2, i13, i23);
                }
            } catch (UnsupportedEncodingException unused12) {
                i13 = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] m(int i10) {
        return (i10 & 16) == 16 ? f34664c : (i10 & 32) == 32 ? f34666e : f34662a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] n(int i10) {
        return (i10 & 16) == 16 ? f34665d : (i10 & 32) == 32 ? f34667f : f34663b;
    }
}
