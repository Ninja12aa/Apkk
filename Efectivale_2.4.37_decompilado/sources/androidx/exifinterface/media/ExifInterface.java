package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.a;
import j$.util.DesugarTimeZone;
import j$.util.Objects;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ExifInterface {
    private static SimpleDateFormat T;
    private static SimpleDateFormat U;
    private static final d[] Y;
    private static final d[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final d[] f3298a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final d[] f3299b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final d[] f3300c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final d f3301d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final d[] f3302e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final d[] f3303f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final d[] f3304g0;

    /* renamed from: h0, reason: collision with root package name */
    private static final d[] f3305h0;

    /* renamed from: i0, reason: collision with root package name */
    static final d[][] f3306i0;

    /* renamed from: j0, reason: collision with root package name */
    private static final d[] f3307j0;

    /* renamed from: k0, reason: collision with root package name */
    private static final HashMap[] f3308k0;

    /* renamed from: l0, reason: collision with root package name */
    private static final HashMap[] f3309l0;

    /* renamed from: m0, reason: collision with root package name */
    private static final HashSet f3310m0;

    /* renamed from: n0, reason: collision with root package name */
    private static final HashMap f3311n0;

    /* renamed from: o0, reason: collision with root package name */
    static final Charset f3312o0;

    /* renamed from: p0, reason: collision with root package name */
    static final byte[] f3313p0;

    /* renamed from: q0, reason: collision with root package name */
    private static final byte[] f3314q0;

    /* renamed from: r0, reason: collision with root package name */
    private static final Pattern f3315r0;

    /* renamed from: s0, reason: collision with root package name */
    private static final Pattern f3316s0;

    /* renamed from: t0, reason: collision with root package name */
    private static final Pattern f3317t0;

    /* renamed from: u0, reason: collision with root package name */
    private static final Pattern f3319u0;

    /* renamed from: a, reason: collision with root package name */
    private String f3325a;

    /* renamed from: b, reason: collision with root package name */
    private FileDescriptor f3326b;

    /* renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f3327c;

    /* renamed from: d, reason: collision with root package name */
    private int f3328d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3329e;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap[] f3330f;

    /* renamed from: g, reason: collision with root package name */
    private Set f3331g;

    /* renamed from: h, reason: collision with root package name */
    private ByteOrder f3332h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3333i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3334j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3335k;

    /* renamed from: l, reason: collision with root package name */
    private int f3336l;

    /* renamed from: m, reason: collision with root package name */
    private int f3337m;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f3338n;

    /* renamed from: o, reason: collision with root package name */
    private int f3339o;

    /* renamed from: p, reason: collision with root package name */
    private int f3340p;

    /* renamed from: q, reason: collision with root package name */
    private int f3341q;

    /* renamed from: r, reason: collision with root package name */
    private int f3342r;

    /* renamed from: s, reason: collision with root package name */
    private int f3343s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3344t;

    /* renamed from: u, reason: collision with root package name */
    private static final boolean f3318u = Log.isLoggable("ExifInterface", 3);

    /* renamed from: v, reason: collision with root package name */
    private static final List f3320v = Arrays.asList(1, 6, 3, 8);

    /* renamed from: w, reason: collision with root package name */
    private static final List f3321w = Arrays.asList(2, 7, 4, 5);

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f3322x = {8, 8, 8};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f3323y = {4};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f3324z = {8};
    static final byte[] A = {-1, -40, -1};
    private static final byte[] B = {102, 116, 121, 112};
    private static final byte[] C = {109, 105, 102, 49};
    private static final byte[] D = {104, 101, 105, 99};
    private static final byte[] E = {79, 76, 89, 77, 80, 0};
    private static final byte[] F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] G = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] H = {101, 88, 73, 102};
    private static final byte[] I = {73, 72, 68, 82};
    private static final byte[] J = {73, 69, 78, 68};
    private static final byte[] K = {82, 73, 70, 70};
    private static final byte[] L = {87, 69, 66, 80};
    private static final byte[] M = {69, 88, 73, 70};
    private static final byte[] N = {-99, 1, 42};
    private static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] X = {65, 83, 67, 73, 73, 0, 0, 0};

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ExifStreamType {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface IfdType {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends InputStream implements DataInput {

        /* renamed from: h, reason: collision with root package name */
        private static final ByteOrder f3348h = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: i, reason: collision with root package name */
        private static final ByteOrder f3349i = ByteOrder.BIG_ENDIAN;

        /* renamed from: b, reason: collision with root package name */
        final DataInputStream f3350b;

        /* renamed from: e, reason: collision with root package name */
        private ByteOrder f3351e;

        /* renamed from: f, reason: collision with root package name */
        int f3352f;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f3353g;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f3350b.available();
        }

        public int b() {
            return this.f3352f;
        }

        public long c() {
            return readInt() & 4294967295L;
        }

        public void j(ByteOrder byteOrder) {
            this.f3351e = byteOrder;
        }

        public void m(int i6) {
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i6 - i7;
                int skip = (int) this.f3350b.skip(i8);
                if (skip <= 0) {
                    if (this.f3353g == null) {
                        this.f3353g = new byte[8192];
                    }
                    skip = this.f3350b.read(this.f3353g, 0, Math.min(8192, i8));
                    if (skip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i6 + " bytes.");
                    }
                }
                i7 += skip;
            }
            this.f3352f += i7;
        }

        @Override // java.io.InputStream
        public void mark(int i6) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f3352f++;
            return this.f3350b.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f3352f++;
            return this.f3350b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            this.f3352f++;
            int read = this.f3350b.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f3352f += 2;
            return this.f3350b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i6, int i7) {
            this.f3352f += i7;
            this.f3350b.readFully(bArr, i6, i7);
        }

        @Override // java.io.DataInput
        public int readInt() {
            this.f3352f += 4;
            int read = this.f3350b.read();
            int read2 = this.f3350b.read();
            int read3 = this.f3350b.read();
            int read4 = this.f3350b.read();
            if ((read | read2 | read3 | read4) >= 0) {
                ByteOrder byteOrder = this.f3351e;
                if (byteOrder == f3348h) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f3349i) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f3351e);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            this.f3352f += 8;
            int read = this.f3350b.read();
            int read2 = this.f3350b.read();
            int read3 = this.f3350b.read();
            int read4 = this.f3350b.read();
            int read5 = this.f3350b.read();
            int read6 = this.f3350b.read();
            int read7 = this.f3350b.read();
            int read8 = this.f3350b.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                ByteOrder byteOrder = this.f3351e;
                if (byteOrder == f3348h) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f3349i) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                throw new IOException("Invalid byte order: " + this.f3351e);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            this.f3352f += 2;
            int read = this.f3350b.read();
            int read2 = this.f3350b.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f3351e;
                if (byteOrder == f3348h) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f3349i) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f3351e);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f3352f += 2;
            return this.f3350b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f3352f++;
            return this.f3350b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            this.f3352f += 2;
            int read = this.f3350b.read();
            int read2 = this.f3350b.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f3351e;
                if (byteOrder == f3348h) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f3349i) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f3351e);
            }
            throw new EOFException();
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i6) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            this.f3351e = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f3350b = dataInputStream;
            dataInputStream.mark(0);
            this.f3352f = 0;
            this.f3351e = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            int read = this.f3350b.read(bArr, i6, i7);
            this.f3352f += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            this.f3352f += bArr.length;
            this.f3350b.readFully(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f3354a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3355b;

        /* renamed from: c, reason: collision with root package name */
        public final long f3356c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f3357d;

        c(int i6, int i7, byte[] bArr) {
            this(i6, i7, -1L, bArr);
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f3312o0);
            return new c(2, bytes.length, bytes);
        }

        public static c b(long j6, ByteOrder byteOrder) {
            return c(new long[]{j6}, byteOrder);
        }

        public static c c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.W[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j6 : jArr) {
                wrap.putInt((int) j6);
            }
            return new c(4, jArr.length, wrap.array());
        }

        public static c d(e eVar, ByteOrder byteOrder) {
            return e(new e[]{eVar}, byteOrder);
        }

        public static c e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.W[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (e eVar : eVarArr) {
                wrap.putInt((int) eVar.f3362a);
                wrap.putInt((int) eVar.f3363b);
            }
            return new c(5, eVarArr.length, wrap.array());
        }

        public static c f(int i6, ByteOrder byteOrder) {
            return g(new int[]{i6}, byteOrder);
        }

        public static c g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.W[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i6 : iArr) {
                wrap.putShort((short) i6);
            }
            return new c(3, iArr.length, wrap.array());
        }

        public double h(ByteOrder byteOrder) {
            Object k6 = k(byteOrder);
            if (k6 != null) {
                if (k6 instanceof String) {
                    return Double.parseDouble((String) k6);
                }
                if (k6 instanceof long[]) {
                    if (((long[]) k6).length == 1) {
                        return r5[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (k6 instanceof int[]) {
                    if (((int[]) k6).length == 1) {
                        return r5[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (k6 instanceof double[]) {
                    double[] dArr = (double[]) k6;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (k6 instanceof e[]) {
                    e[] eVarArr = (e[]) k6;
                    if (eVarArr.length == 1) {
                        return eVarArr[0].a();
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a double value");
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int i(ByteOrder byteOrder) {
            Object k6 = k(byteOrder);
            if (k6 != null) {
                if (k6 instanceof String) {
                    return Integer.parseInt((String) k6);
                }
                if (k6 instanceof long[]) {
                    long[] jArr = (long[]) k6;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (k6 instanceof int[]) {
                    int[] iArr = (int[]) k6;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a integer value");
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public String j(ByteOrder byteOrder) {
            Object k6 = k(byteOrder);
            if (k6 == null) {
                return null;
            }
            if (k6 instanceof String) {
                return (String) k6;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            if (k6 instanceof long[]) {
                long[] jArr = (long[]) k6;
                while (i6 < jArr.length) {
                    sb.append(jArr[i6]);
                    i6++;
                    if (i6 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (k6 instanceof int[]) {
                int[] iArr = (int[]) k6;
                while (i6 < iArr.length) {
                    sb.append(iArr[i6]);
                    i6++;
                    if (i6 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (k6 instanceof double[]) {
                double[] dArr = (double[]) k6;
                while (i6 < dArr.length) {
                    sb.append(dArr[i6]);
                    i6++;
                    if (i6 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(k6 instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) k6;
            while (i6 < eVarArr.length) {
                sb.append(eVarArr[i6].f3362a);
                sb.append('/');
                sb.append(eVarArr[i6].f3363b);
                i6++;
                if (i6 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:109:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:112:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v20, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v22, types: [long[]] */
        /* JADX WARN: Type inference failed for: r11v24, types: [androidx.exifinterface.media.ExifInterface$e[]] */
        /* JADX WARN: Type inference failed for: r11v26, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v28, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v30, types: [androidx.exifinterface.media.ExifInterface$e[]] */
        /* JADX WARN: Type inference failed for: r11v32, types: [double[]] */
        /* JADX WARN: Type inference failed for: r11v35, types: [double[]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        Object k(ByteOrder byteOrder) {
            b bVar;
            InputStream inputStream;
            byte b7;
            byte b8;
            String str;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f3357d);
                    try {
                        bVar.j(byteOrder);
                        int i6 = 0;
                        switch (this.f3354a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f3357d;
                                if (bArr.length == 1 && (b7 = bArr[0]) >= 0 && b7 <= 1) {
                                    str = new String(new char[]{(char) (b7 + 48)});
                                    break;
                                } else {
                                    String str2 = new String(bArr, ExifInterface.f3312o0);
                                    try {
                                        bVar.close();
                                        return str2;
                                    } catch (IOException e6) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                        return str2;
                                    }
                                }
                                break;
                            case 2:
                            case 7:
                                if (this.f3355b >= ExifInterface.X.length) {
                                    int i7 = 0;
                                    while (true) {
                                        byte[] bArr2 = ExifInterface.X;
                                        if (i7 < bArr2.length) {
                                            if (this.f3357d[i7] == bArr2[i7]) {
                                                i7++;
                                            }
                                        } else {
                                            i6 = bArr2.length;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i6 < this.f3355b && (b8 = this.f3357d[i6]) != 0) {
                                    if (b8 >= 32) {
                                        sb.append((char) b8);
                                    } else {
                                        sb.append('?');
                                    }
                                    i6++;
                                }
                                str = sb.toString();
                                break;
                            case 3:
                                ?? r11 = new int[this.f3355b];
                                while (true) {
                                    str = r11;
                                    if (i6 < this.f3355b) {
                                        r11[i6] = bVar.readUnsignedShort();
                                        i6++;
                                    }
                                }
                                break;
                            case 4:
                                ?? r112 = new long[this.f3355b];
                                while (true) {
                                    str = r112;
                                    if (i6 < this.f3355b) {
                                        r112[i6] = bVar.c();
                                        i6++;
                                    }
                                }
                                break;
                            case 5:
                                ?? r113 = new e[this.f3355b];
                                while (true) {
                                    str = r113;
                                    if (i6 < this.f3355b) {
                                        r113[i6] = new e(bVar.c(), bVar.c());
                                        i6++;
                                    }
                                }
                                break;
                            case 8:
                                ?? r114 = new int[this.f3355b];
                                while (true) {
                                    str = r114;
                                    if (i6 < this.f3355b) {
                                        r114[i6] = bVar.readShort();
                                        i6++;
                                    }
                                }
                                break;
                            case 9:
                                ?? r115 = new int[this.f3355b];
                                while (true) {
                                    str = r115;
                                    if (i6 < this.f3355b) {
                                        r115[i6] = bVar.readInt();
                                        i6++;
                                    }
                                }
                                break;
                            case 10:
                                ?? r116 = new e[this.f3355b];
                                while (true) {
                                    str = r116;
                                    if (i6 < this.f3355b) {
                                        r116[i6] = new e(bVar.readInt(), bVar.readInt());
                                        i6++;
                                    }
                                }
                                break;
                            case 11:
                                ?? r117 = new double[this.f3355b];
                                while (true) {
                                    str = r117;
                                    if (i6 < this.f3355b) {
                                        r117[i6] = bVar.readFloat();
                                        i6++;
                                    }
                                }
                                break;
                            case 12:
                                ?? r118 = new double[this.f3355b];
                                while (true) {
                                    str = r118;
                                    if (i6 < this.f3355b) {
                                        r118[i6] = bVar.readDouble();
                                        i6++;
                                    }
                                }
                                break;
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                    return null;
                                }
                        }
                        try {
                            bVar.close();
                            return str;
                        } catch (IOException e8) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                            return str;
                        }
                    } catch (IOException e9) {
                        e = e9;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e10) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e11) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                        }
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + ExifInterface.V[this.f3354a] + ", data length:" + this.f3357d.length + ")";
        }

        c(int i6, int i7, long j6, byte[] bArr) {
            this.f3354a = i6;
            this.f3355b = i7;
            this.f3356c = j6;
            this.f3357d = bArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final long f3362a;

        /* renamed from: b, reason: collision with root package name */
        public final long f3363b;

        e(long j6, long j7) {
            if (j7 == 0) {
                this.f3362a = 0L;
                this.f3363b = 1L;
            } else {
                this.f3362a = j6;
                this.f3363b = j7;
            }
        }

        public double a() {
            return this.f3362a / this.f3363b;
        }

        public String toString() {
            return this.f3362a + "/" + this.f3363b;
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        Y = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        Z = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f3298a0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f3299b0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f3300c0 = dVarArr5;
        f3301d0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f3302e0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f3303f0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f3304g0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f3305h0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f3306i0 = dVarArr10;
        f3307j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f3308k0 = new HashMap[dVarArr10.length];
        f3309l0 = new HashMap[dVarArr10.length];
        f3310m0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f3311n0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f3312o0 = forName;
        f3313p0 = "Exif\u0000\u0000".getBytes(forName);
        f3314q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        T = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            d[][] dVarArr11 = f3306i0;
            if (i6 < dVarArr11.length) {
                f3308k0[i6] = new HashMap();
                f3309l0[i6] = new HashMap();
                for (d dVar : dVarArr11[i6]) {
                    f3308k0[i6].put(Integer.valueOf(dVar.f3358a), dVar);
                    f3309l0[i6].put(dVar.f3359b, dVar);
                }
                i6++;
            } else {
                HashMap hashMap = f3311n0;
                d[] dVarArr12 = f3307j0;
                hashMap.put(Integer.valueOf(dVarArr12[0].f3358a), 5);
                hashMap.put(Integer.valueOf(dVarArr12[1].f3358a), 1);
                hashMap.put(Integer.valueOf(dVarArr12[2].f3358a), 2);
                hashMap.put(Integer.valueOf(dVarArr12[3].f3358a), 3);
                hashMap.put(Integer.valueOf(dVarArr12[4].f3358a), 7);
                hashMap.put(Integer.valueOf(dVarArr12[5].f3358a), 8);
                f3315r0 = Pattern.compile(".*[1-9].*");
                f3316s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f3317t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f3319u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    public ExifInterface(InputStream inputStream) {
        this(inputStream, 0);
    }

    private boolean A(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = K;
            if (i6 < bArr2.length) {
                if (bArr[i6] != bArr2[i6]) {
                    return false;
                }
                i6++;
            } else {
                int i7 = 0;
                while (true) {
                    byte[] bArr3 = L;
                    if (i7 < bArr3.length) {
                        if (bArr[K.length + i7 + 4] != bArr3[i7]) {
                            return false;
                        }
                        i7++;
                    } else {
                        return true;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:8:0x001e, B:10:0x0022, B:11:0x0030, B:13:0x0038, B:15:0x0041, B:16:0x0061, B:23:0x0045, B:25:0x004b, B:28:0x0052, B:31:0x005a, B:32:0x005e, B:33:0x006b, B:35:0x0075, B:38:0x007d, B:41:0x0085, B:44:0x008d, B:53:0x009b, B:55:0x009f), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void B(InputStream inputStream) {
        boolean z6;
        if (inputStream != null) {
            for (int i6 = 0; i6 < f3306i0.length; i6++) {
                try {
                    try {
                        this.f3330f[i6] = new HashMap();
                    } catch (Throwable th) {
                        a();
                        if (f3318u) {
                            D();
                        }
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                    z6 = f3318u;
                    if (z6) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (!z6) {
                        D();
                        return;
                    }
                    return;
                } catch (UnsupportedOperationException e7) {
                    e = e7;
                    z6 = f3318u;
                    if (z6) {
                    }
                    a();
                    if (!z6) {
                    }
                }
            }
            if (!this.f3329e) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                this.f3328d = g(bufferedInputStream);
                inputStream = bufferedInputStream;
            }
            if (K(this.f3328d)) {
                f fVar = new f(inputStream);
                if (this.f3329e) {
                    m(fVar);
                } else {
                    int i7 = this.f3328d;
                    if (i7 == 12) {
                        e(fVar);
                    } else if (i7 == 7) {
                        h(fVar);
                    } else if (i7 == 10) {
                        l(fVar);
                    } else {
                        k(fVar);
                    }
                }
                fVar.y(this.f3340p);
                J(fVar);
            } else {
                b bVar = new b(inputStream);
                int i8 = this.f3328d;
                if (i8 == 4) {
                    f(bVar, 0, 0);
                } else if (i8 == 13) {
                    i(bVar);
                } else if (i8 == 9) {
                    j(bVar);
                } else if (i8 == 14) {
                    n(bVar);
                }
            }
            a();
            if (f3318u) {
                D();
                return;
            }
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    private void C(b bVar) {
        ByteOrder E2 = E(bVar);
        this.f3332h = E2;
        bVar.j(E2);
        int readUnsignedShort = bVar.readUnsignedShort();
        int i6 = this.f3328d;
        if (i6 != 7 && i6 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = bVar.readInt();
        if (readInt >= 8) {
            int i7 = readInt - 8;
            if (i7 > 0) {
                bVar.m(i7);
                return;
            }
            return;
        }
        throw new IOException("Invalid first Ifd offset: " + readInt);
    }

    private void D() {
        for (int i6 = 0; i6 < this.f3330f.length; i6++) {
            this.f3330f[i6].size();
            for (Map.Entry entry : this.f3330f[i6].entrySet()) {
                c cVar = (c) entry.getValue();
                cVar.toString();
                cVar.j(this.f3332h);
            }
        }
    }

    private ByteOrder E(b bVar) {
        short readShort = bVar.readShort();
        if (readShort != 18761) {
            if (readShort == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void F(byte[] bArr, int i6) {
        f fVar = new f(bArr);
        C(fVar);
        G(fVar, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void G(f fVar, int i6) {
        int i7;
        int i8;
        boolean z6;
        long j6;
        boolean z7;
        short s6;
        short s7;
        boolean z8;
        int i9;
        int readUnsignedShort;
        long j7;
        String str;
        int i10 = i6;
        this.f3331g.add(Integer.valueOf(fVar.f3352f));
        short readShort = fVar.readShort();
        if (readShort > 0) {
            short s8 = 0;
            while (s8 < readShort) {
                int readUnsignedShort2 = fVar.readUnsignedShort();
                int readUnsignedShort3 = fVar.readUnsignedShort();
                int readInt = fVar.readInt();
                long b7 = fVar.b() + 4;
                d dVar = (d) f3308k0[i10].get(Integer.valueOf(readUnsignedShort2));
                boolean z9 = f3318u;
                if (z9) {
                    Integer valueOf = Integer.valueOf(i10);
                    Integer valueOf2 = Integer.valueOf(readUnsignedShort2);
                    i7 = 2;
                    if (dVar != null) {
                        str = dVar.f3359b;
                    } else {
                        str = null;
                    }
                    String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", valueOf, valueOf2, str, Integer.valueOf(readUnsignedShort3), Integer.valueOf(readInt));
                } else {
                    i7 = 2;
                }
                if (dVar == null || readUnsignedShort3 <= 0) {
                    i8 = 4;
                } else {
                    i8 = 4;
                    if (readUnsignedShort3 < W.length) {
                        if (!dVar.a(readUnsignedShort3)) {
                            if (z9) {
                                String str2 = V[readUnsignedShort3];
                            }
                        } else {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = dVar.f3360c;
                            }
                            z6 = z9;
                            j6 = readInt * r9[readUnsignedShort3];
                            if (j6 >= 0 && j6 <= 2147483647L) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                fVar.y(b7);
                                s6 = readShort;
                                s7 = s8;
                            } else {
                                if (j6 > 4) {
                                    int readInt2 = fVar.readInt();
                                    s6 = readShort;
                                    s7 = s8;
                                    if (this.f3328d == 7) {
                                        if ("MakerNote".equals(dVar.f3359b)) {
                                            this.f3341q = readInt2;
                                        } else if (i10 == 6 && "ThumbnailImage".equals(dVar.f3359b)) {
                                            this.f3342r = readInt2;
                                            this.f3343s = readInt;
                                            c f6 = c.f(6, this.f3332h);
                                            z8 = z6;
                                            i9 = readUnsignedShort2;
                                            c b8 = c.b(this.f3342r, this.f3332h);
                                            c b9 = c.b(this.f3343s, this.f3332h);
                                            this.f3330f[i8].put("Compression", f6);
                                            this.f3330f[i8].put("JPEGInterchangeFormat", b8);
                                            this.f3330f[i8].put("JPEGInterchangeFormatLength", b9);
                                            fVar.y(readInt2);
                                        }
                                    }
                                    z8 = z6;
                                    i9 = readUnsignedShort2;
                                    fVar.y(readInt2);
                                } else {
                                    s6 = readShort;
                                    s7 = s8;
                                    z8 = z6;
                                    i9 = readUnsignedShort2;
                                }
                                Integer num = (Integer) f3311n0.get(Integer.valueOf(i9));
                                if (num != null) {
                                    if (readUnsignedShort3 != 3) {
                                        if (readUnsignedShort3 != i8) {
                                            if (readUnsignedShort3 != 8) {
                                                if (readUnsignedShort3 != 9 && readUnsignedShort3 != 13) {
                                                    j7 = -1;
                                                } else {
                                                    readUnsignedShort = fVar.readInt();
                                                }
                                            } else {
                                                readUnsignedShort = fVar.readShort();
                                            }
                                        } else {
                                            j7 = fVar.c();
                                        }
                                        if (z8) {
                                            Long valueOf3 = Long.valueOf(j7);
                                            String str3 = dVar.f3359b;
                                            Object[] objArr = new Object[i7];
                                            objArr[0] = valueOf3;
                                            objArr[1] = str3;
                                            String.format("Offset: %d, tagName: %s", objArr);
                                        }
                                        if (j7 > 0 && !this.f3331g.contains(Integer.valueOf((int) j7))) {
                                            fVar.y(j7);
                                            G(fVar, num.intValue());
                                        }
                                        fVar.y(b7);
                                    } else {
                                        readUnsignedShort = fVar.readUnsignedShort();
                                    }
                                    j7 = readUnsignedShort;
                                    if (z8) {
                                    }
                                    if (j7 > 0) {
                                        fVar.y(j7);
                                        G(fVar, num.intValue());
                                    }
                                    fVar.y(b7);
                                } else {
                                    int b10 = fVar.b() + this.f3340p;
                                    byte[] bArr = new byte[(int) j6];
                                    fVar.readFully(bArr);
                                    c cVar = new c(readUnsignedShort3, readInt, b10, bArr);
                                    this.f3330f[i6].put(dVar.f3359b, cVar);
                                    if ("DNGVersion".equals(dVar.f3359b)) {
                                        this.f3328d = 3;
                                    }
                                    if ((("Make".equals(dVar.f3359b) || "Model".equals(dVar.f3359b)) && cVar.j(this.f3332h).contains("PENTAX")) || ("Compression".equals(dVar.f3359b) && cVar.i(this.f3332h) == 65535)) {
                                        this.f3328d = 8;
                                    }
                                    if (fVar.b() != b7) {
                                        fVar.y(b7);
                                    }
                                }
                            }
                            s8 = (short) (s7 + 1);
                            i10 = i6;
                            readShort = s6;
                        }
                    }
                }
                z6 = z9;
                z7 = false;
                j6 = 0;
                if (z7) {
                }
                s8 = (short) (s7 + 1);
                i10 = i6;
                readShort = s6;
            }
            int readInt3 = fVar.readInt();
            if (f3318u) {
                String.format("nextIfdOffset: %d", Integer.valueOf(readInt3));
            }
            long j8 = readInt3;
            if (j8 > 0 && !this.f3331g.contains(Integer.valueOf(readInt3))) {
                fVar.y(j8);
                if (this.f3330f[4].isEmpty()) {
                    G(fVar, 4);
                } else if (this.f3330f[5].isEmpty()) {
                    G(fVar, 5);
                }
            }
        }
    }

    private void H(int i6, String str, String str2) {
        if (!this.f3330f[i6].isEmpty() && this.f3330f[i6].get(str) != null) {
            HashMap hashMap = this.f3330f[i6];
            hashMap.put(str2, hashMap.get(str));
            this.f3330f[i6].remove(str);
        }
    }

    private void I(f fVar, int i6) {
        c cVar = (c) this.f3330f[i6].get("ImageLength");
        c cVar2 = (c) this.f3330f[i6].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = (c) this.f3330f[i6].get("JPEGInterchangeFormat");
            c cVar4 = (c) this.f3330f[i6].get("JPEGInterchangeFormatLength");
            if (cVar3 != null && cVar4 != null) {
                int i7 = cVar3.i(this.f3332h);
                int i8 = cVar3.i(this.f3332h);
                fVar.y(i7);
                byte[] bArr = new byte[i8];
                fVar.read(bArr);
                f(new b(bArr), i7, i6);
            }
        }
    }

    private void J(b bVar) {
        HashMap hashMap = this.f3330f[4];
        c cVar = (c) hashMap.get("Compression");
        if (cVar != null) {
            int i6 = cVar.i(this.f3332h);
            this.f3339o = i6;
            if (i6 != 1) {
                if (i6 != 6) {
                    if (i6 != 7) {
                        return;
                    }
                } else {
                    o(bVar, hashMap);
                    return;
                }
            }
            if (y(hashMap)) {
                p(bVar, hashMap);
                return;
            }
            return;
        }
        this.f3339o = 6;
        o(bVar, hashMap);
    }

    private static boolean K(int i6) {
        if (i6 != 4 && i6 != 9 && i6 != 13 && i6 != 14) {
            return true;
        }
        return false;
    }

    private void L(int i6, int i7) {
        if (!this.f3330f[i6].isEmpty() && !this.f3330f[i7].isEmpty()) {
            c cVar = (c) this.f3330f[i6].get("ImageLength");
            c cVar2 = (c) this.f3330f[i6].get("ImageWidth");
            c cVar3 = (c) this.f3330f[i7].get("ImageLength");
            c cVar4 = (c) this.f3330f[i7].get("ImageWidth");
            if (cVar != null && cVar2 != null && cVar3 != null && cVar4 != null) {
                int i8 = cVar.i(this.f3332h);
                int i9 = cVar2.i(this.f3332h);
                int i10 = cVar3.i(this.f3332h);
                int i11 = cVar4.i(this.f3332h);
                if (i8 < i10 && i9 < i11) {
                    HashMap[] hashMapArr = this.f3330f;
                    HashMap hashMap = hashMapArr[i6];
                    hashMapArr[i6] = hashMapArr[i7];
                    hashMapArr[i7] = hashMap;
                }
            }
        }
    }

    private void M(f fVar, int i6) {
        c f6;
        c f7;
        c cVar = (c) this.f3330f[i6].get("DefaultCropSize");
        c cVar2 = (c) this.f3330f[i6].get("SensorTopBorder");
        c cVar3 = (c) this.f3330f[i6].get("SensorLeftBorder");
        c cVar4 = (c) this.f3330f[i6].get("SensorBottomBorder");
        c cVar5 = (c) this.f3330f[i6].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f3354a == 5) {
                e[] eVarArr = (e[]) cVar.k(this.f3332h);
                if (eVarArr != null && eVarArr.length == 2) {
                    f6 = c.d(eVarArr[0], this.f3332h);
                    f7 = c.d(eVarArr[1], this.f3332h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
            } else {
                int[] iArr = (int[]) cVar.k(this.f3332h);
                if (iArr != null && iArr.length == 2) {
                    f6 = c.f(iArr[0], this.f3332h);
                    f7 = c.f(iArr[1], this.f3332h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
            }
            this.f3330f[i6].put("ImageWidth", f6);
            this.f3330f[i6].put("ImageLength", f7);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int i7 = cVar2.i(this.f3332h);
            int i8 = cVar4.i(this.f3332h);
            int i9 = cVar5.i(this.f3332h);
            int i10 = cVar3.i(this.f3332h);
            if (i8 > i7 && i9 > i10) {
                c f8 = c.f(i8 - i7, this.f3332h);
                c f9 = c.f(i9 - i10, this.f3332h);
                this.f3330f[i6].put("ImageLength", f8);
                this.f3330f[i6].put("ImageWidth", f9);
                return;
            }
            return;
        }
        I(fVar, i6);
    }

    private void N() {
        L(0, 5);
        L(0, 4);
        L(5, 4);
        c cVar = (c) this.f3330f[1].get("PixelXDimension");
        c cVar2 = (c) this.f3330f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f3330f[0].put("ImageWidth", cVar);
            this.f3330f[0].put("ImageLength", cVar2);
        }
        if (this.f3330f[4].isEmpty() && z(this.f3330f[5])) {
            HashMap[] hashMapArr = this.f3330f;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        z(this.f3330f[4]);
        H(0, "ThumbnailOrientation", "Orientation");
        H(0, "ThumbnailImageLength", "ImageLength");
        H(0, "ThumbnailImageWidth", "ImageWidth");
        H(5, "ThumbnailOrientation", "Orientation");
        H(5, "ThumbnailImageLength", "ImageLength");
        H(5, "ThumbnailImageWidth", "ImageWidth");
        H(4, "Orientation", "ThumbnailOrientation");
        H(4, "ImageLength", "ThumbnailImageLength");
        H(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void a() {
        String b7 = b("DateTimeOriginal");
        if (b7 != null && b("DateTime") == null) {
            this.f3330f[0].put("DateTime", c.a(b7));
        }
        if (b("ImageWidth") == null) {
            this.f3330f[0].put("ImageWidth", c.b(0L, this.f3332h));
        }
        if (b("ImageLength") == null) {
            this.f3330f[0].put("ImageLength", c.b(0L, this.f3332h));
        }
        if (b("Orientation") == null) {
            this.f3330f[0].put("Orientation", c.b(0L, this.f3332h));
        }
        if (b("LightSource") == null) {
            this.f3330f[1].put("LightSource", c.b(0L, this.f3332h));
        }
    }

    private c d(String str) {
        if (str != null) {
            if ("ISOSpeedRatings".equals(str)) {
                str = "PhotographicSensitivity";
            }
            for (int i6 = 0; i6 < f3306i0.length; i6++) {
                c cVar = (c) this.f3330f[i6].get(str);
                if (cVar != null) {
                    return cVar;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    private void e(f fVar) {
        String str;
        String str2;
        String str3;
        int i6;
        if (Build.VERSION.SDK_INT >= 28) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    a.b.a(mediaMetadataRetriever, new a(fVar));
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                    if ("yes".equals(extractMetadata3)) {
                        str = mediaMetadataRetriever.extractMetadata(29);
                        str2 = mediaMetadataRetriever.extractMetadata(30);
                        str3 = mediaMetadataRetriever.extractMetadata(31);
                    } else if ("yes".equals(extractMetadata4)) {
                        str = mediaMetadataRetriever.extractMetadata(18);
                        str2 = mediaMetadataRetriever.extractMetadata(19);
                        str3 = mediaMetadataRetriever.extractMetadata(24);
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    if (str != null) {
                        this.f3330f[0].put("ImageWidth", c.f(Integer.parseInt(str), this.f3332h));
                    }
                    if (str2 != null) {
                        this.f3330f[0].put("ImageLength", c.f(Integer.parseInt(str2), this.f3332h));
                    }
                    if (str3 != null) {
                        int parseInt = Integer.parseInt(str3);
                        if (parseInt != 90) {
                            if (parseInt != 180) {
                                if (parseInt != 270) {
                                    i6 = 1;
                                } else {
                                    i6 = 8;
                                }
                            } else {
                                i6 = 3;
                            }
                        } else {
                            i6 = 6;
                        }
                        this.f3330f[0].put("Orientation", c.f(i6, this.f3332h));
                    }
                    if (extractMetadata != null && extractMetadata2 != null) {
                        int parseInt2 = Integer.parseInt(extractMetadata);
                        int parseInt3 = Integer.parseInt(extractMetadata2);
                        if (parseInt3 > 6) {
                            fVar.y(parseInt2);
                            byte[] bArr = new byte[6];
                            if (fVar.read(bArr) == 6) {
                                int i7 = parseInt2 + 6;
                                int i8 = parseInt3 - 6;
                                if (Arrays.equals(bArr, f3313p0)) {
                                    byte[] bArr2 = new byte[i8];
                                    if (fVar.read(bArr2) == i8) {
                                        this.f3340p = i7;
                                        F(bArr2, 0);
                                    } else {
                                        throw new IOException("Can't read exif");
                                    }
                                } else {
                                    throw new IOException("Invalid identifier");
                                }
                            } else {
                                throw new IOException("Can't read identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    mediaMetadataRetriever.release();
                    return;
                } catch (RuntimeException unused) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
                }
            } catch (Throwable th) {
                mediaMetadataRetriever.release();
                throw th;
            }
        }
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0066. Please report as an issue. */
    private void f(b bVar, int i6, int i7) {
        String str;
        String str2;
        if (f3318u) {
            Objects.toString(bVar);
        }
        bVar.j(ByteOrder.BIG_ENDIAN);
        byte readByte = bVar.readByte();
        if (readByte == -1) {
            if (bVar.readByte() == -40) {
                int i8 = 2;
                while (true) {
                    byte readByte2 = bVar.readByte();
                    if (readByte2 == -1) {
                        byte readByte3 = bVar.readByte();
                        boolean z6 = f3318u;
                        if (z6) {
                            Integer.toHexString(readByte3 & 255);
                        }
                        if (readByte3 != -39 && readByte3 != -38) {
                            int readUnsignedShort = bVar.readUnsignedShort();
                            int i9 = readUnsignedShort - 2;
                            int i10 = i8 + 4;
                            if (z6) {
                                Integer.toHexString(readByte3 & 255);
                            }
                            if (i9 >= 0) {
                                if (readByte3 != -31) {
                                    if (readByte3 != -2) {
                                        switch (readByte3) {
                                            case -64:
                                            case -63:
                                            case -62:
                                            case -61:
                                                break;
                                            default:
                                                switch (readByte3) {
                                                    case -59:
                                                    case -58:
                                                    case -57:
                                                        break;
                                                    default:
                                                        switch (readByte3) {
                                                            case -55:
                                                            case -54:
                                                            case -53:
                                                                break;
                                                            default:
                                                                switch (readByte3) {
                                                                }
                                                        }
                                                }
                                        }
                                        bVar.m(1);
                                        HashMap hashMap = this.f3330f[i7];
                                        if (i7 != 4) {
                                            str = "ImageLength";
                                        } else {
                                            str = "ThumbnailImageLength";
                                        }
                                        hashMap.put(str, c.b(bVar.readUnsignedShort(), this.f3332h));
                                        HashMap hashMap2 = this.f3330f[i7];
                                        if (i7 != 4) {
                                            str2 = "ImageWidth";
                                        } else {
                                            str2 = "ThumbnailImageWidth";
                                        }
                                        hashMap2.put(str2, c.b(bVar.readUnsignedShort(), this.f3332h));
                                        i9 = readUnsignedShort - 7;
                                    } else {
                                        byte[] bArr = new byte[i9];
                                        if (bVar.read(bArr) == i9) {
                                            if (b("UserComment") == null) {
                                                this.f3330f[1].put("UserComment", c.a(new String(bArr, f3312o0)));
                                            }
                                            i9 = 0;
                                        } else {
                                            throw new IOException("Invalid exif");
                                        }
                                    }
                                } else {
                                    byte[] bArr2 = new byte[i9];
                                    bVar.readFully(bArr2);
                                    int i11 = i10 + i9;
                                    byte[] bArr3 = f3313p0;
                                    if (androidx.exifinterface.media.a.c(bArr2, bArr3)) {
                                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i9);
                                        this.f3340p = i6 + i10 + bArr3.length;
                                        F(copyOfRange, i7);
                                        J(new b(copyOfRange));
                                    } else {
                                        byte[] bArr4 = f3314q0;
                                        if (androidx.exifinterface.media.a.c(bArr2, bArr4)) {
                                            int length = i10 + bArr4.length;
                                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i9);
                                            if (b("Xmp") == null) {
                                                this.f3330f[0].put("Xmp", new c(1, copyOfRange2.length, length, copyOfRange2));
                                                this.f3344t = true;
                                            }
                                        }
                                    }
                                    i10 = i11;
                                    i9 = 0;
                                }
                                if (i9 >= 0) {
                                    bVar.m(i9);
                                    i8 = i10 + i9;
                                } else {
                                    throw new IOException("Invalid length");
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
                    }
                }
                bVar.j(this.f3332h);
                return;
            }
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
    }

    private int g(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (s(bArr)) {
            return 4;
        }
        if (v(bArr)) {
            return 9;
        }
        if (r(bArr)) {
            return 12;
        }
        if (t(bArr)) {
            return 7;
        }
        if (w(bArr)) {
            return 10;
        }
        if (u(bArr)) {
            return 13;
        }
        if (A(bArr)) {
            return 14;
        }
        return 0;
    }

    private void h(f fVar) {
        int i6;
        int i7;
        k(fVar);
        c cVar = (c) this.f3330f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f3357d);
            fVar2.j(this.f3332h);
            byte[] bArr = E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.y(0L);
            byte[] bArr3 = F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.y(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.y(12L);
            }
            G(fVar2, 6);
            c cVar2 = (c) this.f3330f[7].get("PreviewImageStart");
            c cVar3 = (c) this.f3330f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f3330f[5].put("JPEGInterchangeFormat", cVar2);
                this.f3330f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.f3330f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f3332h);
                if (iArr != null && iArr.length == 4) {
                    int i8 = iArr[2];
                    int i9 = iArr[0];
                    if (i8 > i9 && (i6 = iArr[3]) > (i7 = iArr[1])) {
                        int i10 = (i8 - i9) + 1;
                        int i11 = (i6 - i7) + 1;
                        if (i10 < i11) {
                            int i12 = i10 + i11;
                            i11 = i12 - i11;
                            i10 = i12 - i11;
                        }
                        c f6 = c.f(i10, this.f3332h);
                        c f7 = c.f(i11, this.f3332h);
                        this.f3330f[0].put("ImageWidth", f6);
                        this.f3330f[0].put("ImageLength", f7);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    private void i(b bVar) {
        if (f3318u) {
            Objects.toString(bVar);
        }
        bVar.j(ByteOrder.BIG_ENDIAN);
        byte[] bArr = G;
        bVar.m(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int i6 = length + 8;
                    if (i6 == 16 && !Arrays.equals(bArr2, I)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (Arrays.equals(bArr2, J)) {
                        return;
                    }
                    if (Arrays.equals(bArr2, H)) {
                        byte[] bArr3 = new byte[readInt];
                        if (bVar.read(bArr3) == readInt) {
                            int readInt2 = bVar.readInt();
                            CRC32 crc32 = new CRC32();
                            crc32.update(bArr2);
                            crc32.update(bArr3);
                            if (((int) crc32.getValue()) == readInt2) {
                                this.f3340p = i6;
                                F(bArr3, 0);
                                N();
                                J(new b(bArr3));
                                return;
                            }
                            throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(bArr2));
                    }
                    int i7 = readInt + 4;
                    bVar.m(i7);
                    length = i6 + i7;
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void j(b bVar) {
        if (f3318u) {
            Objects.toString(bVar);
        }
        bVar.m(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i7 = ByteBuffer.wrap(bArr2).getInt();
        int i8 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i7];
        bVar.m(i6 - bVar.b());
        bVar.read(bArr4);
        f(new b(bArr4), i6, 5);
        bVar.m(i8 - bVar.b());
        bVar.j(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        for (int i9 = 0; i9 < readInt; i9++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f3301d0.f3358a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c f6 = c.f(readShort, this.f3332h);
                c f7 = c.f(readShort2, this.f3332h);
                this.f3330f[0].put("ImageLength", f6);
                this.f3330f[0].put("ImageWidth", f7);
                return;
            }
            bVar.m(readUnsignedShort2);
        }
    }

    private void k(f fVar) {
        c cVar;
        C(fVar);
        G(fVar, 0);
        M(fVar, 0);
        M(fVar, 5);
        M(fVar, 4);
        N();
        if (this.f3328d == 8 && (cVar = (c) this.f3330f[1].get("MakerNote")) != null) {
            f fVar2 = new f(cVar.f3357d);
            fVar2.j(this.f3332h);
            fVar2.m(6);
            G(fVar2, 9);
            c cVar2 = (c) this.f3330f[9].get("ColorSpace");
            if (cVar2 != null) {
                this.f3330f[1].put("ColorSpace", cVar2);
            }
        }
    }

    private void l(f fVar) {
        if (f3318u) {
            Objects.toString(fVar);
        }
        k(fVar);
        c cVar = (c) this.f3330f[0].get("JpgFromRaw");
        if (cVar != null) {
            f(new b(cVar.f3357d), (int) cVar.f3356c, 5);
        }
        c cVar2 = (c) this.f3330f[0].get("ISO");
        c cVar3 = (c) this.f3330f[1].get("PhotographicSensitivity");
        if (cVar2 != null && cVar3 == null) {
            this.f3330f[1].put("PhotographicSensitivity", cVar2);
        }
    }

    private void m(f fVar) {
        byte[] bArr = f3313p0;
        fVar.m(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.f3340p = bArr.length;
        F(bArr2, 0);
    }

    private void n(b bVar) {
        if (f3318u) {
            Objects.toString(bVar);
        }
        bVar.j(ByteOrder.LITTLE_ENDIAN);
        bVar.m(K.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = L;
        bVar.m(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int readInt2 = bVar.readInt();
                    int i6 = length + 8;
                    if (Arrays.equals(M, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (bVar.read(bArr3) == readInt2) {
                            this.f3340p = i6;
                            F(bArr3, 0);
                            J(new b(bArr3));
                            return;
                        } else {
                            throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(bArr2));
                        }
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i6 + readInt2;
                    if (length == readInt) {
                        return;
                    }
                    if (length <= readInt) {
                        bVar.m(readInt2);
                    } else {
                        throw new IOException("Encountered WebP file with invalid chunk size");
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private void o(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar != null && cVar2 != null) {
            int i6 = cVar.i(this.f3332h);
            int i7 = cVar2.i(this.f3332h);
            if (this.f3328d == 7) {
                i6 += this.f3341q;
            }
            if (i6 > 0 && i7 > 0) {
                this.f3333i = true;
                if (this.f3325a == null && this.f3327c == null && this.f3326b == null) {
                    byte[] bArr = new byte[i7];
                    bVar.skip(i6);
                    bVar.read(bArr);
                    this.f3338n = bArr;
                }
                this.f3336l = i6;
                this.f3337m = i7;
            }
        }
    }

    private void p(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("StripOffsets");
        c cVar2 = (c) hashMap.get("StripByteCounts");
        if (cVar != null && cVar2 != null) {
            long[] b7 = androidx.exifinterface.media.a.b(cVar.k(this.f3332h));
            long[] b8 = androidx.exifinterface.media.a.b(cVar2.k(this.f3332h));
            if (b7 != null && b7.length != 0) {
                if (b8 != null && b8.length != 0) {
                    if (b7.length != b8.length) {
                        Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                        return;
                    }
                    long j6 = 0;
                    for (long j7 : b8) {
                        j6 += j7;
                    }
                    int i6 = (int) j6;
                    byte[] bArr = new byte[i6];
                    this.f3335k = true;
                    this.f3334j = true;
                    this.f3333i = true;
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < b7.length; i9++) {
                        int i10 = (int) b7[i9];
                        int i11 = (int) b8[i9];
                        if (i9 < b7.length - 1 && i10 + i11 != b7[i9 + 1]) {
                            this.f3335k = false;
                        }
                        int i12 = i10 - i7;
                        if (i12 < 0) {
                            return;
                        }
                        long j8 = i12;
                        if (bVar.skip(j8) != j8) {
                            return;
                        }
                        int i13 = i7 + i12;
                        byte[] bArr2 = new byte[i11];
                        if (bVar.read(bArr2) != i11) {
                            return;
                        }
                        i7 = i13 + i11;
                        System.arraycopy(bArr2, 0, bArr, i8, i11);
                        i8 += i11;
                    }
                    this.f3338n = bArr;
                    if (this.f3335k) {
                        this.f3336l = (int) b7[0];
                        this.f3337m = i6;
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
        }
    }

    private static boolean q(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f3313p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i6 = 0;
        while (true) {
            byte[] bArr3 = f3313p0;
            if (i6 < bArr3.length) {
                if (bArr2[i6] != bArr3[i6]) {
                    return false;
                }
                i6++;
            } else {
                return true;
            }
        }
    }

    private boolean r(byte[] bArr) {
        b bVar;
        long readInt;
        byte[] bArr2;
        long j6;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
            try {
                readInt = bVar.readInt();
                bArr2 = new byte[4];
                bVar.read(bArr2);
            } catch (Exception unused) {
                bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (!Arrays.equals(bArr2, B)) {
            bVar.close();
            return false;
        }
        if (readInt == 1) {
            readInt = bVar.readLong();
            j6 = 16;
            if (readInt < 16) {
                bVar.close();
                return false;
            }
        } else {
            j6 = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j7 = readInt - j6;
        if (j7 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z6 = false;
        boolean z7 = false;
        for (long j8 = 0; j8 < j7 / 4; j8++) {
            if (bVar.read(bArr3) != 4) {
                bVar.close();
                return false;
            }
            if (j8 != 1) {
                if (Arrays.equals(bArr3, C)) {
                    z6 = true;
                } else if (Arrays.equals(bArr3, D)) {
                    z7 = true;
                }
                if (z6 && z7) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    private static boolean s(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i6 < bArr2.length) {
                if (bArr[i6] != bArr2[i6]) {
                    return false;
                }
                i6++;
            } else {
                return true;
            }
        }
    }

    private boolean t(byte[] bArr) {
        boolean z6 = false;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder E2 = E(bVar2);
                this.f3332h = E2;
                bVar2.j(E2);
                short readShort = bVar2.readShort();
                if (readShort == 20306 || readShort == 21330) {
                    z6 = true;
                }
                bVar2.close();
                return z6;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean u(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = G;
            if (i6 < bArr2.length) {
                if (bArr[i6] != bArr2[i6]) {
                    return false;
                }
                i6++;
            } else {
                return true;
            }
        }
    }

    private boolean v(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i6 = 0; i6 < bytes.length; i6++) {
            if (bArr[i6] != bytes[i6]) {
                return false;
            }
        }
        return true;
    }

    private boolean w(byte[] bArr) {
        boolean z6 = false;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder E2 = E(bVar2);
                this.f3332h = E2;
                bVar2.j(E2);
                if (bVar2.readShort() == 85) {
                    z6 = true;
                }
                bVar2.close();
                return z6;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean x(FileDescriptor fileDescriptor) {
        try {
            a.C0037a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean y(HashMap hashMap) {
        c cVar;
        c cVar2 = (c) hashMap.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.k(this.f3332h);
            int[] iArr2 = f3322x;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f3328d == 3 && (cVar = (c) hashMap.get("PhotometricInterpretation")) != null) {
                int i6 = cVar.i(this.f3332h);
                if ((i6 == 1 && Arrays.equals(iArr, f3324z)) || (i6 == 6 && Arrays.equals(iArr, iArr2))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private boolean z(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar != null && cVar2 != null) {
            int i6 = cVar.i(this.f3332h);
            int i7 = cVar2.i(this.f3332h);
            if (i6 <= 512 && i7 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String b(String str) {
        if (str != null) {
            c d6 = d(str);
            if (d6 != null) {
                if (!f3310m0.contains(str)) {
                    return d6.j(this.f3332h);
                }
                if (str.equals("GPSTimeStamp")) {
                    int i6 = d6.f3354a;
                    if (i6 != 5 && i6 != 10) {
                        Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + d6.f3354a);
                        return null;
                    }
                    e[] eVarArr = (e[]) d6.k(this.f3332h);
                    if (eVarArr != null && eVarArr.length == 3) {
                        e eVar = eVarArr[0];
                        Integer valueOf = Integer.valueOf((int) (((float) eVar.f3362a) / ((float) eVar.f3363b)));
                        e eVar2 = eVarArr[1];
                        Integer valueOf2 = Integer.valueOf((int) (((float) eVar2.f3362a) / ((float) eVar2.f3363b)));
                        e eVar3 = eVarArr[2];
                        return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) eVar3.f3362a) / ((float) eVar3.f3363b))));
                    }
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                try {
                    return Double.toString(d6.h(this.f3332h));
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public int c(String str, int i6) {
        if (str != null) {
            c d6 = d(str);
            if (d6 != null) {
                try {
                    return d6.i(this.f3332h);
                } catch (NumberFormatException unused) {
                    return i6;
                }
            }
            return i6;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f extends b {
        f(byte[] bArr) {
            super(bArr);
            this.f3350b.mark(Integer.MAX_VALUE);
        }

        public void y(long j6) {
            int i6 = this.f3352f;
            if (i6 > j6) {
                this.f3352f = 0;
                this.f3350b.reset();
            } else {
                j6 -= i6;
            }
            m((int) j6);
        }

        f(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f3350b.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    public ExifInterface(InputStream inputStream, int i6) {
        d[][] dVarArr = f3306i0;
        this.f3330f = new HashMap[dVarArr.length];
        this.f3331g = new HashSet(dVarArr.length);
        this.f3332h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f3325a = null;
            if (i6 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f3313p0.length);
                if (!q(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f3329e = true;
                this.f3327c = null;
                this.f3326b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f3327c = (AssetManager.AssetInputStream) inputStream;
                this.f3326b = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (x(fileInputStream.getFD())) {
                        this.f3327c = null;
                        this.f3326b = fileInputStream.getFD();
                    }
                }
                this.f3327c = null;
                this.f3326b = null;
            }
            B(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f3358a;

        /* renamed from: b, reason: collision with root package name */
        public final String f3359b;

        /* renamed from: c, reason: collision with root package name */
        public final int f3360c;

        /* renamed from: d, reason: collision with root package name */
        public final int f3361d;

        d(String str, int i6, int i7) {
            this.f3359b = str;
            this.f3358a = i6;
            this.f3360c = i7;
            this.f3361d = -1;
        }

        boolean a(int i6) {
            int i7;
            int i8 = this.f3360c;
            if (i8 == 7 || i6 == 7 || i8 == i6 || (i7 = this.f3361d) == i6) {
                return true;
            }
            if ((i8 == 4 || i7 == 4) && i6 == 3) {
                return true;
            }
            if ((i8 == 9 || i7 == 9) && i6 == 8) {
                return true;
            }
            if ((i8 == 12 || i7 == 12) && i6 == 11) {
                return true;
            }
            return false;
        }

        d(String str, int i6, int i7, int i8) {
            this.f3359b = str;
            this.f3358a = i6;
            this.f3360c = i7;
            this.f3361d = i8;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends MediaDataSource {

        /* renamed from: b, reason: collision with root package name */
        long f3345b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f3346e;

        a(f fVar) {
            this.f3346e = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j6, byte[] bArr, int i6, int i7) {
            if (i7 == 0) {
                return 0;
            }
            if (j6 < 0) {
                return -1;
            }
            try {
                long j7 = this.f3345b;
                if (j7 != j6) {
                    if (j7 >= 0 && j6 >= j7 + this.f3346e.available()) {
                        return -1;
                    }
                    this.f3346e.y(j6);
                    this.f3345b = j6;
                }
                if (i7 > this.f3346e.available()) {
                    i7 = this.f3346e.available();
                }
                int read = this.f3346e.read(bArr, i6, i7);
                if (read >= 0) {
                    this.f3345b += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f3345b = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
