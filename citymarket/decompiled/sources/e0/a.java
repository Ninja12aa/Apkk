package e0;

import android.content.res.AssetManager;
import android.util.Log;
import android.util.Pair;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import com.medallia.digital.mobilesdk.o2;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class a {
    private static final d[] D;
    private static final d[] E;
    private static final d[] F;
    private static final d[] G;
    private static final d[] H;
    private static final d I;
    private static final d[] J;
    private static final d[] K;
    private static final d[] L;
    private static final d[] M;
    static final d[][] N;
    private static final d[] O;
    private static final d P;
    private static final d Q;
    private static final HashMap[] R;
    private static final HashMap[] S;
    private static final HashSet T;
    private static final HashMap U;
    static final Charset V;
    static final byte[] W;
    private static final Pattern X;
    private static final Pattern Y;

    /* renamed from: z, reason: collision with root package name */
    private static SimpleDateFormat f26513z;

    /* renamed from: a, reason: collision with root package name */
    private final String f26514a;

    /* renamed from: b, reason: collision with root package name */
    private final AssetManager.AssetInputStream f26515b;

    /* renamed from: c, reason: collision with root package name */
    private int f26516c;

    /* renamed from: d, reason: collision with root package name */
    private final HashMap[] f26517d;

    /* renamed from: e, reason: collision with root package name */
    private Set f26518e;

    /* renamed from: f, reason: collision with root package name */
    private ByteOrder f26519f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f26520g;

    /* renamed from: h, reason: collision with root package name */
    private int f26521h;

    /* renamed from: i, reason: collision with root package name */
    private int f26522i;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f26523j;

    /* renamed from: k, reason: collision with root package name */
    private int f26524k;

    /* renamed from: l, reason: collision with root package name */
    private int f26525l;

    /* renamed from: m, reason: collision with root package name */
    private int f26526m;

    /* renamed from: n, reason: collision with root package name */
    private int f26527n;

    /* renamed from: o, reason: collision with root package name */
    private int f26528o;

    /* renamed from: p, reason: collision with root package name */
    private int f26529p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f26530q;

    /* renamed from: r, reason: collision with root package name */
    private static final List f26505r = Arrays.asList(1, 6, 3, 8);

    /* renamed from: s, reason: collision with root package name */
    private static final List f26506s = Arrays.asList(2, 7, 4, 5);

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f26507t = {8, 8, 8};

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f26508u = {4};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f26509v = {8};

    /* renamed from: w, reason: collision with root package name */
    static final byte[] f26510w = {-1, -40, -1};

    /* renamed from: x, reason: collision with root package name */
    private static final byte[] f26511x = {79, 76, 89, 77, 80, 0};

    /* renamed from: y, reason: collision with root package name */
    private static final byte[] f26512y = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    static final String[] A = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    static final int[] B = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] C = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: e0.a$a, reason: collision with other inner class name */
    private static class C0195a extends InputStream implements DataInput {

        /* renamed from: e, reason: collision with root package name */
        private static final ByteOrder f26531e = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: f, reason: collision with root package name */
        private static final ByteOrder f26532f = ByteOrder.BIG_ENDIAN;

        /* renamed from: a, reason: collision with root package name */
        private DataInputStream f26533a;

        /* renamed from: b, reason: collision with root package name */
        private ByteOrder f26534b;

        /* renamed from: c, reason: collision with root package name */
        final int f26535c;

        /* renamed from: d, reason: collision with root package name */
        int f26536d;

        public C0195a(InputStream inputStream) {
            this.f26534b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f26533a = dataInputStream;
            int available = dataInputStream.available();
            this.f26535c = available;
            this.f26536d = 0;
            this.f26533a.mark(available);
        }

        public int a() {
            return this.f26536d;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f26533a.available();
        }

        public long b() {
            return readInt() & 4294967295L;
        }

        public void c(long j10) {
            int i10 = this.f26536d;
            if (i10 > j10) {
                this.f26536d = 0;
                this.f26533a.reset();
                this.f26533a.mark(this.f26535c);
            } else {
                j10 -= i10;
            }
            int i11 = (int) j10;
            if (skipBytes(i11) != i11) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        public void d(ByteOrder byteOrder) {
            this.f26534b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f26536d++;
            return this.f26533a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f26536d++;
            return this.f26533a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i10 = this.f26536d + 1;
            this.f26536d = i10;
            if (i10 > this.f26535c) {
                throw new EOFException();
            }
            int read = this.f26533a.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f26536d += 2;
            return this.f26533a.readChar();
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
        public void readFully(byte[] bArr) {
            int length = this.f26536d + bArr.length;
            this.f26536d = length;
            if (length > this.f26535c) {
                throw new EOFException();
            }
            if (this.f26533a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i10 = this.f26536d + 4;
            this.f26536d = i10;
            if (i10 > this.f26535c) {
                throw new EOFException();
            }
            int read = this.f26533a.read();
            int read2 = this.f26533a.read();
            int read3 = this.f26533a.read();
            int read4 = this.f26533a.read();
            if ((read | read2 | read3 | read4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f26534b;
            if (byteOrder == f26531e) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f26532f) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f26534b);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            int i10 = this.f26536d + 8;
            this.f26536d = i10;
            if (i10 > this.f26535c) {
                throw new EOFException();
            }
            int read = this.f26533a.read();
            int read2 = this.f26533a.read();
            int read3 = this.f26533a.read();
            int read4 = this.f26533a.read();
            int read5 = this.f26533a.read();
            int read6 = this.f26533a.read();
            int read7 = this.f26533a.read();
            int read8 = this.f26533a.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f26534b;
            if (byteOrder == f26531e) {
                return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f26532f) {
                return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
            }
            throw new IOException("Invalid byte order: " + this.f26534b);
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i10 = this.f26536d + 2;
            this.f26536d = i10;
            if (i10 > this.f26535c) {
                throw new EOFException();
            }
            int read = this.f26533a.read();
            int read2 = this.f26533a.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f26534b;
            if (byteOrder == f26531e) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == f26532f) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f26534b);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f26536d += 2;
            return this.f26533a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f26536d++;
            return this.f26533a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i10 = this.f26536d + 2;
            this.f26536d = i10;
            if (i10 > this.f26535c) {
                throw new EOFException();
            }
            int read = this.f26533a.read();
            int read2 = this.f26533a.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f26534b;
            if (byteOrder == f26531e) {
                return (read2 << 8) + read;
            }
            if (byteOrder == f26532f) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f26534b);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            int min = Math.min(i10, this.f26535c - this.f26536d);
            int i11 = 0;
            while (i11 < min) {
                i11 += this.f26533a.skipBytes(min - i11);
            }
            this.f26536d += i11;
            return i11;
        }

        public C0195a(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int read = this.f26533a.read(bArr, i10, i11);
            this.f26536d += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) {
            int i12 = this.f26536d + i11;
            this.f26536d = i12;
            if (i12 > this.f26535c) {
                throw new EOFException();
            }
            if (this.f26533a.read(bArr, i10, i11) != i11) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }
    }

    private static class b extends FilterOutputStream {

        /* renamed from: a, reason: collision with root package name */
        private final OutputStream f26537a;

        /* renamed from: b, reason: collision with root package name */
        private ByteOrder f26538b;

        public b(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f26537a = outputStream;
            this.f26538b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f26538b = byteOrder;
        }

        public void b(int i10) {
            this.f26537a.write(i10);
        }

        public void c(int i10) {
            OutputStream outputStream;
            ByteOrder byteOrder = this.f26538b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f26537a.write(i10 & j3.f23711c);
                this.f26537a.write((i10 >>> 8) & j3.f23711c);
                this.f26537a.write((i10 >>> 16) & j3.f23711c);
                outputStream = this.f26537a;
                i10 >>>= 24;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.f26537a.write((i10 >>> 24) & j3.f23711c);
                this.f26537a.write((i10 >>> 16) & j3.f23711c);
                this.f26537a.write((i10 >>> 8) & j3.f23711c);
                outputStream = this.f26537a;
            }
            outputStream.write(i10 & j3.f23711c);
        }

        public void d(short s10) {
            OutputStream outputStream;
            int i10;
            ByteOrder byteOrder = this.f26538b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f26537a.write(s10 & 255);
                outputStream = this.f26537a;
                i10 = s10 >>> 8;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.f26537a.write((s10 >>> 8) & j3.f23711c);
                outputStream = this.f26537a;
                i10 = s10;
            }
            outputStream.write(i10 & j3.f23711c);
        }

        public void e(long j10) {
            c((int) j10);
        }

        public void f(int i10) {
            d((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) {
            this.f26537a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            this.f26537a.write(bArr, i10, i11);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f26539a;

        /* renamed from: b, reason: collision with root package name */
        public final int f26540b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f26541c;

        c(int i10, int i11, byte[] bArr) {
            this.f26539a = i10;
            this.f26540b = i11;
            this.f26541c = bArr;
        }

        public static c a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new c(1, 1, new byte[]{(byte) (str.charAt(0) - PolyshapeWriter.KEY_POINT)});
            }
            byte[] bytes = str.getBytes(a.V);
            return new c(1, bytes.length, bytes);
        }

        public static c b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d10 : dArr) {
                wrap.putDouble(d10);
            }
            return new c(12, dArr.length, wrap.array());
        }

        public static c c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i10 : iArr) {
                wrap.putInt(i10);
            }
            return new c(9, iArr.length, wrap.array());
        }

        public static c d(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[10] * eVarArr.length]);
            wrap.order(byteOrder);
            for (e eVar : eVarArr) {
                wrap.putInt((int) eVar.f26546a);
                wrap.putInt((int) eVar.f26547b);
            }
            return new c(10, eVarArr.length, wrap.array());
        }

        public static c e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.V);
            return new c(2, bytes.length, bytes);
        }

        public static c f(long j10, ByteOrder byteOrder) {
            return g(new long[]{j10}, byteOrder);
        }

        public static c g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j10 : jArr) {
                wrap.putInt((int) j10);
            }
            return new c(4, jArr.length, wrap.array());
        }

        public static c h(e eVar, ByteOrder byteOrder) {
            return i(new e[]{eVar}, byteOrder);
        }

        public static c i(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (e eVar : eVarArr) {
                wrap.putInt((int) eVar.f26546a);
                wrap.putInt((int) eVar.f26547b);
            }
            return new c(5, eVarArr.length, wrap.array());
        }

        public static c j(int i10, ByteOrder byteOrder) {
            return k(new int[]{i10}, byteOrder);
        }

        public static c k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.B[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i10 : iArr) {
                wrap.putShort((short) i10);
            }
            return new c(3, iArr.length, wrap.array());
        }

        public double l(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (o10 instanceof String) {
                return Double.parseDouble((String) o10);
            }
            if (o10 instanceof long[]) {
                if (((long[]) o10).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (o10 instanceof int[]) {
                if (((int[]) o10).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (o10 instanceof double[]) {
                double[] dArr = (double[]) o10;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(o10 instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) o10;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (o10 instanceof String) {
                return Integer.parseInt((String) o10);
            }
            if (o10 instanceof long[]) {
                long[] jArr = (long[]) o10;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(o10 instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) o10;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 == null) {
                return null;
            }
            if (o10 instanceof String) {
                return (String) o10;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (o10 instanceof long[]) {
                long[] jArr = (long[]) o10;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (o10 instanceof int[]) {
                int[] iArr = (int[]) o10;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (o10 instanceof double[]) {
                double[] dArr = (double[]) o10;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(o10 instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) o10;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f26546a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f26547b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:167:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        Object o(ByteOrder byteOrder) {
            C0195a c0195a;
            InputStream inputStream;
            byte b10;
            byte b11;
            InputStream inputStream2 = null;
            try {
                try {
                    c0195a = new C0195a(this.f26541c);
                    try {
                        c0195a.d(byteOrder);
                        int i10 = 0;
                        switch (this.f26539a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f26541c;
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.V);
                                    try {
                                        c0195a.close();
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    c0195a.close();
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f26540b >= a.C.length) {
                                    int i11 = 0;
                                    while (true) {
                                        byte[] bArr2 = a.C;
                                        if (i11 >= bArr2.length) {
                                            i10 = bArr2.length;
                                        } else if (this.f26541c[i11] == bArr2[i11]) {
                                            i11++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (i10 < this.f26540b && (b11 = this.f26541c[i10]) != 0) {
                                    if (b11 >= 32) {
                                        sb2.append((char) b11);
                                    } else {
                                        sb2.append('?');
                                    }
                                    i10++;
                                }
                                String sb3 = sb2.toString();
                                try {
                                    c0195a.close();
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return sb3;
                            case 3:
                                int[] iArr = new int[this.f26540b];
                                while (i10 < this.f26540b) {
                                    iArr[i10] = c0195a.readUnsignedShort();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f26540b];
                                while (i10 < this.f26540b) {
                                    jArr[i10] = c0195a.b();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return jArr;
                            case 5:
                                e[] eVarArr = new e[this.f26540b];
                                while (i10 < this.f26540b) {
                                    eVarArr[i10] = new e(c0195a.b(), c0195a.b());
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return eVarArr;
                            case 8:
                                int[] iArr2 = new int[this.f26540b];
                                while (i10 < this.f26540b) {
                                    iArr2[i10] = c0195a.readShort();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f26540b];
                                while (i10 < this.f26540b) {
                                    iArr3[i10] = c0195a.readInt();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                }
                                return iArr3;
                            case 10:
                                e[] eVarArr2 = new e[this.f26540b];
                                while (i10 < this.f26540b) {
                                    eVarArr2[i10] = new e(c0195a.readInt(), c0195a.readInt());
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                }
                                return eVarArr2;
                            case 11:
                                double[] dArr = new double[this.f26540b];
                                while (i10 < this.f26540b) {
                                    dArr[i10] = c0195a.readFloat();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f26540b];
                                while (i10 < this.f26540b) {
                                    dArr2[i10] = c0195a.readDouble();
                                    i10++;
                                }
                                try {
                                    c0195a.close();
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                }
                                return dArr2;
                            default:
                                try {
                                    c0195a.close();
                                } catch (IOException e21) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                                }
                                return null;
                        }
                    } catch (IOException e22) {
                        e = e22;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0195a != null) {
                            try {
                                c0195a.close();
                            } catch (IOException e23) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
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
                        } catch (IOException e24) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        }
                    }
                    throw th;
                }
            } catch (IOException e25) {
                e = e25;
                c0195a = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public int p() {
            return a.B[this.f26539a] * this.f26540b;
        }

        public String toString() {
            return "(" + a.A[this.f26539a] + ", data length:" + this.f26541c.length + ")";
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f26542a;

        /* renamed from: b, reason: collision with root package name */
        public final String f26543b;

        /* renamed from: c, reason: collision with root package name */
        public final int f26544c;

        /* renamed from: d, reason: collision with root package name */
        public final int f26545d;

        d(String str, int i10, int i11) {
            this.f26543b = str;
            this.f26542a = i10;
            this.f26544c = i11;
            this.f26545d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f26544c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f26545d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        d(String str, int i10, int i11, int i12) {
            this.f26543b = str;
            this.f26542a = i10;
            this.f26544c = i11;
            this.f26545d = i12;
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        public final long f26546a;

        /* renamed from: b, reason: collision with root package name */
        public final long f26547b;

        e(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double a() {
            return this.f26546a / this.f26547b;
        }

        public String toString() {
            return this.f26546a + o2.f23978c + this.f26547b;
        }

        e(long j10, long j11) {
            if (j11 == 0) {
                this.f26546a = 0L;
                this.f26547b = 1L;
            } else {
                this.f26546a = j10;
                this.f26547b = j11;
            }
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", j3.f23711c, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpStatusCodes.STATUS_CODE_MOVED_PERMANENTLY, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7)};
        D = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        E = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3)};
        F = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        G = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", j3.f23711c, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpStatusCodes.STATUS_CODE_MOVED_PERMANENTLY, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        H = dVarArr5;
        I = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        J = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        K = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        L = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        M = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        N = dVarArr10;
        O = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        P = new d("JPEGInterchangeFormat", 513, 4);
        Q = new d("JPEGInterchangeFormatLength", 514, 4);
        R = new HashMap[dVarArr10.length];
        S = new HashMap[dVarArr10.length];
        T = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        U = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        V = forName;
        W = "Exif\u0000\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f26513z = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr11 = N;
            if (i10 >= dVarArr11.length) {
                HashMap hashMap = U;
                d[] dVarArr12 = O;
                hashMap.put(Integer.valueOf(dVarArr12[0].f26542a), 5);
                hashMap.put(Integer.valueOf(dVarArr12[1].f26542a), 1);
                hashMap.put(Integer.valueOf(dVarArr12[2].f26542a), 2);
                hashMap.put(Integer.valueOf(dVarArr12[3].f26542a), 3);
                hashMap.put(Integer.valueOf(dVarArr12[4].f26542a), 7);
                hashMap.put(Integer.valueOf(dVarArr12[5].f26542a), 8);
                X = Pattern.compile(".*[1-9].*");
                Y = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            R[i10] = new HashMap();
            S[i10] = new HashMap();
            for (d dVar : dVarArr11[i10]) {
                R[i10].put(Integer.valueOf(dVar.f26542a), dVar);
                S[i10].put(dVar.f26543b, dVar);
            }
            i10++;
        }
    }

    public a(InputStream inputStream) {
        d[][] dVarArr = N;
        this.f26517d = new HashMap[dVarArr.length];
        this.f26518e = new HashSet(dVarArr.length);
        this.f26519f = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null");
        }
        this.f26514a = null;
        this.f26515b = inputStream instanceof AssetManager.AssetInputStream ? (AssetManager.AssetInputStream) inputStream : null;
        y(inputStream);
    }

    private ByteOrder A(C0195a c0195a) {
        short readShort = c0195a.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    private void B(byte[] bArr, int i10) {
        C0195a c0195a = new C0195a(bArr);
        z(c0195a, bArr.length);
        C(c0195a, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void C(C0195a c0195a, int i10) {
        StringBuilder sb2;
        String str;
        short s10;
        String str2;
        long j10;
        boolean z10;
        String str3;
        short s11;
        d dVar;
        int i11;
        int i12;
        int readUnsignedShort;
        long j11;
        String str4;
        long j12;
        this.f26518e.add(Integer.valueOf(c0195a.f26536d));
        if (c0195a.f26536d + 2 > c0195a.f26535c) {
            return;
        }
        short readShort = c0195a.readShort();
        if (c0195a.f26536d + (readShort * 12) > c0195a.f26535c || readShort <= 0) {
            return;
        }
        short s12 = 0;
        while (s12 < readShort) {
            int readUnsignedShort2 = c0195a.readUnsignedShort();
            int readUnsignedShort3 = c0195a.readUnsignedShort();
            int readInt = c0195a.readInt();
            long a10 = c0195a.a() + 4;
            d dVar2 = (d) R[i10].get(Integer.valueOf(readUnsignedShort2));
            if (dVar2 == null) {
                str3 = "Skip the tag entry since tag number is not defined: " + readUnsignedShort2;
            } else {
                if (readUnsignedShort3 > 0) {
                    if (readUnsignedShort3 < B.length) {
                        if (dVar2.a(readUnsignedShort3)) {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = dVar2.f26544c;
                            }
                            str2 = "ExifInterface";
                            s10 = s12;
                            j10 = r6[readUnsignedShort3] * readInt;
                            if (j10 < 0 || j10 > 2147483647L) {
                                Log.w(str2, "Skip the tag entry since the number of components is invalid: " + readInt);
                                z10 = false;
                                if (z10) {
                                    c0195a.c(a10);
                                    s11 = readShort;
                                } else {
                                    if (j10 > 4) {
                                        int readInt2 = c0195a.readInt();
                                        int i13 = this.f26516c;
                                        s11 = readShort;
                                        if (i13 == 7) {
                                            if ("MakerNote".equals(dVar2.f26543b)) {
                                                this.f26526m = readInt2;
                                            } else if (i10 == 6 && "ThumbnailImage".equals(dVar2.f26543b)) {
                                                this.f26527n = readInt2;
                                                this.f26528o = readInt;
                                                c j13 = c.j(6, this.f26519f);
                                                i11 = readUnsignedShort3;
                                                i12 = readInt;
                                                c f10 = c.f(this.f26527n, this.f26519f);
                                                j12 = a10;
                                                c f11 = c.f(this.f26528o, this.f26519f);
                                                this.f26517d[4].put("Compression", j13);
                                                this.f26517d[4].put("JPEGInterchangeFormat", f10);
                                                this.f26517d[4].put("JPEGInterchangeFormatLength", f11);
                                            }
                                            i11 = readUnsignedShort3;
                                            i12 = readInt;
                                            j12 = a10;
                                        } else {
                                            i11 = readUnsignedShort3;
                                            i12 = readInt;
                                            j12 = a10;
                                            if (i13 == 10 && "JpgFromRaw".equals(dVar2.f26543b)) {
                                                this.f26529p = readInt2;
                                            }
                                        }
                                        long j14 = readInt2;
                                        dVar = dVar2;
                                        if (j14 + j10 <= c0195a.f26535c) {
                                            c0195a.c(j14);
                                            a10 = j12;
                                        } else {
                                            Log.w(str2, "Skip the tag entry since data offset is invalid: " + readInt2);
                                            a10 = j12;
                                            c0195a.c(a10);
                                        }
                                    } else {
                                        s11 = readShort;
                                        dVar = dVar2;
                                        i11 = readUnsignedShort3;
                                        i12 = readInt;
                                    }
                                    Integer num = (Integer) U.get(Integer.valueOf(readUnsignedShort2));
                                    int i14 = i11;
                                    if (num != null) {
                                        if (i14 != 3) {
                                            if (i14 == 4) {
                                                j11 = c0195a.b();
                                            } else if (i14 == 8) {
                                                readUnsignedShort = c0195a.readShort();
                                            } else if (i14 == 9 || i14 == 13) {
                                                readUnsignedShort = c0195a.readInt();
                                            } else {
                                                j11 = -1;
                                            }
                                            if (j11 > 0 || j11 >= c0195a.f26535c) {
                                                str4 = "Skip jump into the IFD since its offset is invalid: " + j11;
                                            } else if (this.f26518e.contains(Integer.valueOf((int) j11))) {
                                                str4 = "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j11 + ")";
                                            } else {
                                                c0195a.c(j11);
                                                C(c0195a, num.intValue());
                                            }
                                            Log.w(str2, str4);
                                        } else {
                                            readUnsignedShort = c0195a.readUnsignedShort();
                                        }
                                        j11 = readUnsignedShort;
                                        if (j11 > 0) {
                                        }
                                        str4 = "Skip jump into the IFD since its offset is invalid: " + j11;
                                        Log.w(str2, str4);
                                    } else {
                                        byte[] bArr = new byte[(int) j10];
                                        c0195a.readFully(bArr);
                                        c cVar = new c(i14, i12, bArr);
                                        d dVar3 = dVar;
                                        this.f26517d[i10].put(dVar3.f26543b, cVar);
                                        if ("DNGVersion".equals(dVar3.f26543b)) {
                                            this.f26516c = 3;
                                        }
                                        if ((("Make".equals(dVar3.f26543b) || "Model".equals(dVar3.f26543b)) && cVar.n(this.f26519f).contains("PENTAX")) || ("Compression".equals(dVar3.f26543b) && cVar.m(this.f26519f) == 65535)) {
                                            this.f26516c = 8;
                                        }
                                        if (c0195a.a() == a10) {
                                        }
                                    }
                                    c0195a.c(a10);
                                }
                                s12 = (short) (s10 + 1);
                                readShort = s11;
                            } else {
                                z10 = true;
                                if (z10) {
                                }
                                s12 = (short) (s10 + 1);
                                readShort = s11;
                            }
                        } else {
                            str3 = "Skip the tag entry since data format (" + A[readUnsignedShort3] + ") is unexpected for tag: " + dVar2.f26543b;
                        }
                    }
                }
                s10 = s12;
                str2 = "ExifInterface";
                Log.w(str2, "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                j10 = 0;
                z10 = false;
                if (z10) {
                }
                s12 = (short) (s10 + 1);
                readShort = s11;
            }
            Log.w("ExifInterface", str3);
            s10 = s12;
            str2 = "ExifInterface";
            j10 = 0;
            z10 = false;
            if (z10) {
            }
            s12 = (short) (s10 + 1);
            readShort = s11;
        }
        if (c0195a.a() + 4 <= c0195a.f26535c) {
            int readInt3 = c0195a.readInt();
            long j15 = readInt3;
            if (j15 <= 0 || readInt3 >= c0195a.f26535c) {
                sb2 = new StringBuilder();
                str = "Stop reading file since a wrong offset may cause an infinite loop: ";
            } else {
                if (!this.f26518e.contains(Integer.valueOf(readInt3))) {
                    c0195a.c(j15);
                    int i15 = 4;
                    if (!this.f26517d[4].isEmpty()) {
                        i15 = 5;
                        if (!this.f26517d[5].isEmpty()) {
                            return;
                        }
                    }
                    C(c0195a, i15);
                    return;
                }
                sb2 = new StringBuilder();
                str = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
            }
            sb2.append(str);
            sb2.append(readInt3);
            Log.w("ExifInterface", sb2.toString());
        }
    }

    private void D(String str) {
        for (int i10 = 0; i10 < N.length; i10++) {
            this.f26517d[i10].remove(str);
        }
    }

    private void E(C0195a c0195a, int i10) {
        c cVar;
        c cVar2 = (c) this.f26517d[i10].get("ImageLength");
        c cVar3 = (c) this.f26517d[i10].get("ImageWidth");
        if ((cVar2 == null || cVar3 == null) && (cVar = (c) this.f26517d[i10].get("JPEGInterchangeFormat")) != null) {
            h(c0195a, cVar.m(this.f26519f), i10);
        }
    }

    private void G(InputStream inputStream, OutputStream outputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        b bVar = new b(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        bVar.b(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        bVar.b(-40);
        bVar.b(-1);
        bVar.b(-31);
        M(bVar, 6);
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte readByte = dataInputStream.readByte();
            if (readByte == -39 || readByte == -38) {
                bVar.b(-1);
                bVar.b(readByte);
                d(dataInputStream, bVar);
                return;
            }
            if (readByte != -31) {
                bVar.b(-1);
                bVar.b(readByte);
                int readUnsignedShort = dataInputStream.readUnsignedShort();
                bVar.f(readUnsignedShort);
                int i10 = readUnsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int read = dataInputStream.read(bArr, 0, Math.min(i10, 4096));
                    if (read >= 0) {
                        bVar.write(bArr, 0, read);
                        i10 -= read;
                    }
                }
            } else {
                int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                int i11 = readUnsignedShort2 - 2;
                if (i11 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i11 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, W)) {
                        int i12 = readUnsignedShort2 - 8;
                        if (dataInputStream.skipBytes(i12) != i12) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                bVar.b(-1);
                bVar.b(readByte);
                bVar.f(readUnsignedShort2);
                if (i11 >= 6) {
                    i11 = readUnsignedShort2 - 8;
                    bVar.write(bArr2);
                }
                while (i11 > 0) {
                    int read2 = dataInputStream.read(bArr, 0, Math.min(i11, 4096));
                    if (read2 >= 0) {
                        bVar.write(bArr, 0, read2);
                        i11 -= read2;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void I(C0195a c0195a) {
        HashMap hashMap = this.f26517d[4];
        c cVar = (c) hashMap.get("Compression");
        if (cVar != null) {
            int m10 = cVar.m(this.f26519f);
            this.f26524k = m10;
            if (m10 != 1) {
                if (m10 != 6) {
                    if (m10 != 7) {
                        return;
                    }
                }
            }
            if (w(hashMap)) {
                r(c0195a, hashMap);
                return;
            }
            return;
        }
        this.f26524k = 6;
        q(c0195a, hashMap);
    }

    private void J(int i10, int i11) {
        if (this.f26517d[i10].isEmpty() || this.f26517d[i11].isEmpty()) {
            return;
        }
        c cVar = (c) this.f26517d[i10].get("ImageLength");
        c cVar2 = (c) this.f26517d[i10].get("ImageWidth");
        c cVar3 = (c) this.f26517d[i11].get("ImageLength");
        c cVar4 = (c) this.f26517d[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int m10 = cVar.m(this.f26519f);
        int m11 = cVar2.m(this.f26519f);
        int m12 = cVar3.m(this.f26519f);
        int m13 = cVar4.m(this.f26519f);
        if (m10 >= m12 || m11 >= m13) {
            return;
        }
        HashMap[] hashMapArr = this.f26517d;
        HashMap hashMap = hashMapArr[i10];
        hashMapArr[i10] = hashMapArr[i11];
        hashMapArr[i11] = hashMap;
    }

    private void K(C0195a c0195a, int i10) {
        StringBuilder sb2;
        String arrays;
        c j10;
        c j11;
        c cVar = (c) this.f26517d[i10].get("DefaultCropSize");
        c cVar2 = (c) this.f26517d[i10].get("SensorTopBorder");
        c cVar3 = (c) this.f26517d[i10].get("SensorLeftBorder");
        c cVar4 = (c) this.f26517d[i10].get("SensorBottomBorder");
        c cVar5 = (c) this.f26517d[i10].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                E(c0195a, i10);
                return;
            }
            int m10 = cVar2.m(this.f26519f);
            int m11 = cVar4.m(this.f26519f);
            int m12 = cVar5.m(this.f26519f);
            int m13 = cVar3.m(this.f26519f);
            if (m11 <= m10 || m12 <= m13) {
                return;
            }
            c j12 = c.j(m11 - m10, this.f26519f);
            c j13 = c.j(m12 - m13, this.f26519f);
            this.f26517d[i10].put("ImageLength", j12);
            this.f26517d[i10].put("ImageWidth", j13);
            return;
        }
        if (cVar.f26539a == 5) {
            e[] eVarArr = (e[]) cVar.o(this.f26519f);
            if (eVarArr != null && eVarArr.length == 2) {
                j10 = c.h(eVarArr[0], this.f26519f);
                j11 = c.h(eVarArr[1], this.f26519f);
                this.f26517d[i10].put("ImageWidth", j10);
                this.f26517d[i10].put("ImageLength", j11);
                return;
            }
            sb2 = new StringBuilder();
            sb2.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(eVarArr);
            sb2.append(arrays);
            Log.w("ExifInterface", sb2.toString());
        }
        int[] iArr = (int[]) cVar.o(this.f26519f);
        if (iArr != null && iArr.length == 2) {
            j10 = c.j(iArr[0], this.f26519f);
            j11 = c.j(iArr[1], this.f26519f);
            this.f26517d[i10].put("ImageWidth", j10);
            this.f26517d[i10].put("ImageLength", j11);
            return;
        }
        sb2 = new StringBuilder();
        sb2.append("Invalid crop size values. cropSize=");
        arrays = Arrays.toString(iArr);
        sb2.append(arrays);
        Log.w("ExifInterface", sb2.toString());
    }

    private void L(InputStream inputStream) {
        J(0, 5);
        J(0, 4);
        J(5, 4);
        c cVar = (c) this.f26517d[1].get("PixelXDimension");
        c cVar2 = (c) this.f26517d[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f26517d[0].put("ImageWidth", cVar);
            this.f26517d[0].put("ImageLength", cVar2);
        }
        if (this.f26517d[4].isEmpty() && x(this.f26517d[5])) {
            HashMap[] hashMapArr = this.f26517d;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (x(this.f26517d[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    private int M(b bVar, int i10) {
        d[][] dVarArr = N;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (d dVar : O) {
            D(dVar.f26543b);
        }
        D(P.f26543b);
        D(Q.f26543b);
        for (int i11 = 0; i11 < N.length; i11++) {
            for (Object obj : this.f26517d[i11].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f26517d[i11].remove(entry.getKey());
                }
            }
        }
        if (!this.f26517d[1].isEmpty()) {
            this.f26517d[0].put(O[1].f26543b, c.f(0L, this.f26519f));
        }
        if (!this.f26517d[2].isEmpty()) {
            this.f26517d[0].put(O[2].f26543b, c.f(0L, this.f26519f));
        }
        if (!this.f26517d[3].isEmpty()) {
            this.f26517d[1].put(O[3].f26543b, c.f(0L, this.f26519f));
        }
        if (this.f26520g) {
            this.f26517d[4].put(P.f26543b, c.f(0L, this.f26519f));
            this.f26517d[4].put(Q.f26543b, c.f(this.f26522i, this.f26519f));
        }
        for (int i12 = 0; i12 < N.length; i12++) {
            Iterator it = this.f26517d[i12].entrySet().iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int p10 = ((c) ((Map.Entry) it.next()).getValue()).p();
                if (p10 > 4) {
                    i13 += p10;
                }
            }
            iArr2[i12] = iArr2[i12] + i13;
        }
        int i14 = 8;
        for (int i15 = 0; i15 < N.length; i15++) {
            if (!this.f26517d[i15].isEmpty()) {
                iArr[i15] = i14;
                i14 += (this.f26517d[i15].size() * 12) + 6 + iArr2[i15];
            }
        }
        if (this.f26520g) {
            this.f26517d[4].put(P.f26543b, c.f(i14, this.f26519f));
            this.f26521h = i10 + i14;
            i14 += this.f26522i;
        }
        int i16 = i14 + 8;
        if (!this.f26517d[1].isEmpty()) {
            this.f26517d[0].put(O[1].f26543b, c.f(iArr[1], this.f26519f));
        }
        if (!this.f26517d[2].isEmpty()) {
            this.f26517d[0].put(O[2].f26543b, c.f(iArr[2], this.f26519f));
        }
        if (!this.f26517d[3].isEmpty()) {
            this.f26517d[1].put(O[3].f26543b, c.f(iArr[3], this.f26519f));
        }
        bVar.f(i16);
        bVar.write(W);
        bVar.d(this.f26519f == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.a(this.f26519f);
        bVar.f(42);
        bVar.e(8L);
        for (int i17 = 0; i17 < N.length; i17++) {
            if (!this.f26517d[i17].isEmpty()) {
                bVar.f(this.f26517d[i17].size());
                int size = iArr[i17] + 2 + (this.f26517d[i17].size() * 12) + 4;
                for (Map.Entry entry2 : this.f26517d[i17].entrySet()) {
                    int i18 = ((d) S[i17].get(entry2.getKey())).f26542a;
                    c cVar = (c) entry2.getValue();
                    int p11 = cVar.p();
                    bVar.f(i18);
                    bVar.f(cVar.f26539a);
                    bVar.c(cVar.f26540b);
                    if (p11 > 4) {
                        bVar.e(size);
                        size += p11;
                    } else {
                        bVar.write(cVar.f26541c);
                        if (p11 < 4) {
                            while (p11 < 4) {
                                bVar.b(0);
                                p11++;
                            }
                        }
                    }
                }
                if (i17 != 0 || this.f26517d[4].isEmpty()) {
                    bVar.e(0L);
                } else {
                    bVar.e(iArr[4]);
                }
                Iterator it2 = this.f26517d[i17].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((c) ((Map.Entry) it2.next()).getValue()).f26541c;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f26520g) {
            bVar.write(o());
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
        return i16;
    }

    private void a() {
        String e10 = e("DateTimeOriginal");
        if (e10 != null && e("DateTime") == null) {
            this.f26517d[0].put("DateTime", c.e(e10));
        }
        if (e("ImageWidth") == null) {
            this.f26517d[0].put("ImageWidth", c.f(0L, this.f26519f));
        }
        if (e("ImageLength") == null) {
            this.f26517d[0].put("ImageLength", c.f(0L, this.f26519f));
        }
        if (e("Orientation") == null) {
            this.f26517d[0].put("Orientation", c.f(0L, this.f26519f));
        }
        if (e("LightSource") == null) {
            this.f26517d[1].put("LightSource", c.f(0L, this.f26519f));
        }
    }

    private static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    private static long[] c(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            jArr[i10] = iArr[i10];
        }
        return jArr;
    }

    private static int d(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        int i10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return i10;
            }
            i10 += read;
            outputStream.write(bArr, 0, read);
        }
    }

    private c g(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < N.length; i10++) {
            c cVar = (c) this.f26517d[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0115, code lost:
    
        r10.d(r9.f26519f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x011a, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(C0195a c0195a, int i10, int i11) {
        c0195a.d(ByteOrder.BIG_ENDIAN);
        c0195a.c(i10);
        byte readByte = c0195a.readByte();
        if (readByte != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & UnsignedBytes.MAX_VALUE));
        }
        if (c0195a.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & UnsignedBytes.MAX_VALUE));
        }
        int i12 = i10 + 2;
        while (true) {
            byte readByte2 = c0195a.readByte();
            if (readByte2 != -1) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & UnsignedBytes.MAX_VALUE));
            }
            byte readByte3 = c0195a.readByte();
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c0195a.readUnsignedShort();
                int i13 = readUnsignedShort - 2;
                int i14 = i12 + 4;
                if (i13 < 0) {
                    throw new IOException("Invalid length");
                }
                if (readByte3 != -31) {
                    if (readByte3 != -2) {
                        switch (readByte3) {
                            default:
                                switch (readByte3) {
                                    default:
                                        switch (readByte3) {
                                            default:
                                                switch (readByte3) {
                                                }
                                            case -55:
                                            case -54:
                                            case -53:
                                                if (c0195a.skipBytes(1) != 1) {
                                                    throw new IOException("Invalid SOFx");
                                                }
                                                this.f26517d[i11].put("ImageLength", c.f(c0195a.readUnsignedShort(), this.f26519f));
                                                this.f26517d[i11].put("ImageWidth", c.f(c0195a.readUnsignedShort(), this.f26519f));
                                                i13 = readUnsignedShort - 7;
                                                break;
                                        }
                                    case -59:
                                    case -58:
                                    case -57:
                                        break;
                                }
                            case -64:
                            case -63:
                            case -62:
                            case -61:
                                break;
                        }
                    } else {
                        byte[] bArr = new byte[i13];
                        if (c0195a.read(bArr) != i13) {
                            throw new IOException("Invalid exif");
                        }
                        if (e("UserComment") == null) {
                            this.f26517d[1].put("UserComment", c.e(new String(bArr, V)));
                        }
                        i13 = 0;
                    }
                } else if (i13 >= 6) {
                    byte[] bArr2 = new byte[6];
                    if (c0195a.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    i14 = i12 + 10;
                    int i15 = readUnsignedShort - 8;
                    if (!Arrays.equals(bArr2, W)) {
                        i13 = i15;
                    } else {
                        if (i15 <= 0) {
                            throw new IOException("Invalid exif");
                        }
                        this.f26525l = i14;
                        byte[] bArr3 = new byte[i15];
                        if (c0195a.read(bArr3) != i15) {
                            throw new IOException("Invalid exif");
                        }
                        i14 += i15;
                        B(bArr3, i11);
                        i13 = 0;
                    }
                }
                if (i13 < 0) {
                    throw new IOException("Invalid length");
                }
                if (c0195a.skipBytes(i13) != i13) {
                    throw new IOException("Invalid JPEG segment");
                }
                i12 = i14 + i13;
            }
        }
    }

    private int i(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (s(bArr)) {
            return 4;
        }
        if (u(bArr)) {
            return 9;
        }
        if (t(bArr)) {
            return 7;
        }
        return v(bArr) ? 10 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(C0195a c0195a) {
        c cVar;
        c cVar2;
        c cVar3;
        int i10;
        int i11;
        long j10;
        l(c0195a);
        c cVar4 = (c) this.f26517d[1].get("MakerNote");
        if (cVar4 == null) {
            return;
        }
        C0195a c0195a2 = new C0195a(cVar4.f26541c);
        c0195a2.d(this.f26519f);
        byte[] bArr = f26511x;
        byte[] bArr2 = new byte[bArr.length];
        c0195a2.readFully(bArr2);
        c0195a2.c(0L);
        byte[] bArr3 = f26512y;
        byte[] bArr4 = new byte[bArr3.length];
        c0195a2.readFully(bArr4);
        if (!Arrays.equals(bArr2, bArr)) {
            j10 = Arrays.equals(bArr4, bArr3) ? 12L : 8L;
            C(c0195a2, 6);
            cVar = (c) this.f26517d[7].get("PreviewImageStart");
            cVar2 = (c) this.f26517d[7].get("PreviewImageLength");
            if (cVar != null && cVar2 != null) {
                this.f26517d[5].put("JPEGInterchangeFormat", cVar);
                this.f26517d[5].put("JPEGInterchangeFormatLength", cVar2);
            }
            cVar3 = (c) this.f26517d[8].get("AspectFrame");
            if (cVar3 == null) {
                int[] iArr = (int[]) cVar3.o(this.f26519f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                c j11 = c.j(i14, this.f26519f);
                c j12 = c.j(i15, this.f26519f);
                this.f26517d[0].put("ImageWidth", j11);
                this.f26517d[0].put("ImageLength", j12);
                return;
            }
            return;
        }
        c0195a2.c(j10);
        C(c0195a2, 6);
        cVar = (c) this.f26517d[7].get("PreviewImageStart");
        cVar2 = (c) this.f26517d[7].get("PreviewImageLength");
        if (cVar != null) {
            this.f26517d[5].put("JPEGInterchangeFormat", cVar);
            this.f26517d[5].put("JPEGInterchangeFormatLength", cVar2);
        }
        cVar3 = (c) this.f26517d[8].get("AspectFrame");
        if (cVar3 == null) {
        }
    }

    private void k(C0195a c0195a) {
        c0195a.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c0195a.read(bArr);
        c0195a.skipBytes(4);
        c0195a.read(bArr2);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        h(c0195a, i10, 5);
        c0195a.c(i11);
        c0195a.d(ByteOrder.BIG_ENDIAN);
        int readInt = c0195a.readInt();
        for (int i12 = 0; i12 < readInt; i12++) {
            int readUnsignedShort = c0195a.readUnsignedShort();
            int readUnsignedShort2 = c0195a.readUnsignedShort();
            if (readUnsignedShort == I.f26542a) {
                short readShort = c0195a.readShort();
                short readShort2 = c0195a.readShort();
                c j10 = c.j(readShort, this.f26519f);
                c j11 = c.j(readShort2, this.f26519f);
                this.f26517d[0].put("ImageLength", j10);
                this.f26517d[0].put("ImageWidth", j11);
                return;
            }
            c0195a.skipBytes(readUnsignedShort2);
        }
    }

    private void l(C0195a c0195a) {
        c cVar;
        z(c0195a, c0195a.available());
        C(c0195a, 0);
        K(c0195a, 0);
        K(c0195a, 5);
        K(c0195a, 4);
        L(c0195a);
        if (this.f26516c != 8 || (cVar = (c) this.f26517d[1].get("MakerNote")) == null) {
            return;
        }
        C0195a c0195a2 = new C0195a(cVar.f26541c);
        c0195a2.d(this.f26519f);
        c0195a2.c(6L);
        C(c0195a2, 9);
        c cVar2 = (c) this.f26517d[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f26517d[1].put("ColorSpace", cVar2);
        }
    }

    private void m(C0195a c0195a) {
        l(c0195a);
        if (((c) this.f26517d[0].get("JpgFromRaw")) != null) {
            h(c0195a, this.f26529p, 5);
        }
        c cVar = (c) this.f26517d[0].get("ISO");
        c cVar2 = (c) this.f26517d[1].get("PhotographicSensitivity");
        if (cVar == null || cVar2 != null) {
            return;
        }
        this.f26517d[1].put("PhotographicSensitivity", cVar);
    }

    private static Pair p(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair p10 = p(split[0]);
            if (((Integer) p10.first).intValue() == 2) {
                return p10;
            }
            for (int i10 = 1; i10 < split.length; i10++) {
                Pair p11 = p(split[i10]);
                int intValue = (((Integer) p11.first).equals(p10.first) || ((Integer) p11.second).equals(p10.first)) ? ((Integer) p10.first).intValue() : -1;
                int intValue2 = (((Integer) p10.second).intValue() == -1 || !(((Integer) p11.first).equals(p10.second) || ((Integer) p11.second).equals(p10.second))) ? -1 : ((Integer) p10.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    p10 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    p10 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return p10;
        }
        if (!str.contains(o2.f23978c)) {
            try {
                try {
                    Long valueOf = Long.valueOf(Long.parseLong(str));
                    return (valueOf.longValue() < 0 || valueOf.longValue() > 65535) ? valueOf.longValue() < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] split2 = str.split(o2.f23978c, -1);
        if (split2.length == 2) {
            try {
                long parseDouble = (long) Double.parseDouble(split2[0]);
                long parseDouble2 = (long) Double.parseDouble(split2[1]);
                if (parseDouble >= 0 && parseDouble2 >= 0) {
                    if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    private void q(C0195a c0195a, HashMap hashMap) {
        int i10;
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int m10 = cVar.m(this.f26519f);
        int min = Math.min(cVar2.m(this.f26519f), c0195a.available() - m10);
        int i11 = this.f26516c;
        if (i11 != 4 && i11 != 9 && i11 != 10) {
            if (i11 == 7) {
                i10 = this.f26526m;
            }
            if (m10 > 0 || min <= 0) {
            }
            this.f26520g = true;
            this.f26521h = m10;
            this.f26522i = min;
            if (this.f26514a == null && this.f26515b == null) {
                byte[] bArr = new byte[min];
                c0195a.c(m10);
                c0195a.readFully(bArr);
                this.f26523j = bArr;
                return;
            }
            return;
        }
        i10 = this.f26525l;
        m10 += i10;
        if (m10 > 0) {
        }
    }

    private void r(C0195a c0195a, HashMap hashMap) {
        String str;
        c cVar = (c) hashMap.get("StripOffsets");
        c cVar2 = (c) hashMap.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] c10 = c(cVar.o(this.f26519f));
        long[] c11 = c(cVar2.o(this.f26519f));
        if (c10 == null) {
            str = "stripOffsets should not be null.";
        } else {
            if (c11 != null) {
                long j10 = 0;
                for (long j11 : c11) {
                    j10 += j11;
                }
                int i10 = (int) j10;
                byte[] bArr = new byte[i10];
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < c10.length; i13++) {
                    int i14 = (int) c10[i13];
                    int i15 = (int) c11[i13];
                    int i16 = i14 - i11;
                    if (i16 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                    }
                    c0195a.c(i16);
                    int i17 = i11 + i16;
                    byte[] bArr2 = new byte[i15];
                    c0195a.read(bArr2);
                    i11 = i17 + i15;
                    System.arraycopy(bArr2, 0, bArr, i12, i15);
                    i12 += i15;
                }
                this.f26520g = true;
                this.f26523j = bArr;
                this.f26522i = i10;
                return;
            }
            str = "stripByteCounts should not be null.";
        }
        Log.w("ExifInterface", str);
    }

    private static boolean s(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f26510w;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean t(byte[] bArr) {
        C0195a c0195a = new C0195a(bArr);
        ByteOrder A2 = A(c0195a);
        this.f26519f = A2;
        c0195a.d(A2);
        short readShort = c0195a.readShort();
        c0195a.close();
        return readShort == 20306 || readShort == 21330;
    }

    private boolean u(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean v(byte[] bArr) {
        C0195a c0195a = new C0195a(bArr);
        ByteOrder A2 = A(c0195a);
        this.f26519f = A2;
        c0195a.d(A2);
        short readShort = c0195a.readShort();
        c0195a.close();
        return readShort == 85;
    }

    private boolean w(HashMap hashMap) {
        c cVar;
        c cVar2 = (c) hashMap.get("BitsPerSample");
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.o(this.f26519f);
        int[] iArr2 = f26507t;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f26516c != 3 || (cVar = (c) hashMap.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int m10 = cVar.m(this.f26519f);
        return (m10 == 1 && Arrays.equals(iArr, f26509v)) || (m10 == 6 && Arrays.equals(iArr, iArr2));
    }

    private boolean x(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m(this.f26519f) <= 512 && cVar2.m(this.f26519f) <= 512;
    }

    private void y(InputStream inputStream) {
        for (int i10 = 0; i10 < N.length; i10++) {
            try {
                try {
                    this.f26517d[i10] = new HashMap();
                } catch (IOException unused) {
                    this.f26530q = false;
                }
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.f26516c = i(bufferedInputStream);
        C0195a c0195a = new C0195a(bufferedInputStream);
        switch (this.f26516c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                l(c0195a);
                break;
            case 4:
                h(c0195a, 0, 0);
                break;
            case 7:
                j(c0195a);
                break;
            case 9:
                k(c0195a);
                break;
            case 10:
                m(c0195a);
                break;
        }
        I(c0195a);
        this.f26530q = true;
        a();
    }

    private void z(C0195a c0195a, int i10) {
        ByteOrder A2 = A(c0195a);
        this.f26519f = A2;
        c0195a.d(A2);
        int readUnsignedShort = c0195a.readUnsignedShort();
        int i11 = this.f26516c;
        if (i11 != 7 && i11 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c0195a.readInt();
        if (readInt < 8 || readInt >= i10) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i12 = readInt - 8;
        if (i12 <= 0 || c0195a.skipBytes(i12) == i12) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i12);
    }

    public void F() {
        FileOutputStream fileOutputStream;
        Throwable th;
        FileInputStream fileInputStream;
        if (!this.f26530q || this.f26516c != 4) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG formats.");
        }
        if (this.f26514a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        this.f26523j = n();
        File file = new File(this.f26514a + ".tmp");
        if (!new File(this.f26514a).renameTo(file)) {
            throw new IOException("Could not rename to " + file.getAbsolutePath());
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(this.f26514a);
                try {
                    G(fileInputStream, fileOutputStream);
                    b(fileInputStream);
                    b(fileOutputStream);
                    file.delete();
                    this.f26523j = null;
                } catch (Throwable th2) {
                    th = th2;
                    b(fileInputStream);
                    b(fileOutputStream);
                    file.delete();
                    throw th;
                }
            } catch (Throwable th3) {
                fileOutputStream = null;
                th = th3;
            }
        } catch (Throwable th4) {
            fileOutputStream = null;
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x019e. Please report as an issue. */
    public void H(String str, String str2) {
        d dVar;
        int i10;
        String str3;
        String str4;
        HashMap hashMap;
        c a10;
        HashMap hashMap2;
        c c10;
        StringBuilder sb2;
        String str5 = str2;
        String str6 = "ISOSpeedRatings".equals(str) ? "PhotographicSensitivity" : str;
        int i11 = 2;
        String str7 = "ExifInterface";
        int i12 = 1;
        if (str5 != null && T.contains(str6)) {
            if (str6.equals("GPSTimeStamp")) {
                Matcher matcher = Y.matcher(str5);
                if (!matcher.find()) {
                    sb2 = new StringBuilder();
                    sb2.append("Invalid value for ");
                    sb2.append(str6);
                    sb2.append(" : ");
                    sb2.append(str5);
                    Log.w("ExifInterface", sb2.toString());
                    return;
                }
                str5 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    str5 = new e(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    sb2 = new StringBuilder();
                }
            }
        }
        char c11 = 0;
        int i13 = 0;
        while (i13 < N.length) {
            if ((i13 != 4 || this.f26520g) && (dVar = (d) S[i13].get(str6)) != null) {
                if (str5 == null) {
                    this.f26517d[i13].remove(str6);
                } else {
                    Pair p10 = p(str5);
                    int i14 = -1;
                    if (dVar.f26544c == ((Integer) p10.first).intValue() || dVar.f26544c == ((Integer) p10.second).intValue()) {
                        i10 = dVar.f26544c;
                    } else {
                        int i15 = dVar.f26545d;
                        if (i15 == -1 || !(i15 == ((Integer) p10.first).intValue() || dVar.f26545d == ((Integer) p10.second).intValue())) {
                            int i16 = dVar.f26544c;
                            if (i16 == i12 || i16 == 7 || i16 == i11) {
                                i10 = i16;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Given tag (");
                                sb3.append(str6);
                                sb3.append(") value didn't match with one of expected ");
                                sb3.append("formats: ");
                                String[] strArr = A;
                                sb3.append(strArr[dVar.f26544c]);
                                sb3.append(dVar.f26545d == -1 ? "" : ", " + strArr[dVar.f26545d]);
                                sb3.append(" (guess: ");
                                sb3.append(strArr[((Integer) p10.first).intValue()]);
                                sb3.append(((Integer) p10.second).intValue() != -1 ? ", " + strArr[((Integer) p10.second).intValue()] : "");
                                sb3.append(")");
                                str3 = sb3.toString();
                                Log.w(str7, str3);
                            }
                        } else {
                            i10 = dVar.f26545d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            str4 = str7;
                            hashMap = this.f26517d[i13];
                            a10 = c.a(str5);
                            hashMap.put(str6, a10);
                            break;
                        case 2:
                        case 7:
                            str4 = str7;
                            hashMap = this.f26517d[i13];
                            a10 = c.e(str5);
                            hashMap.put(str6, a10);
                            break;
                        case 3:
                            str4 = str7;
                            String[] split = str5.split(",", -1);
                            int[] iArr = new int[split.length];
                            for (int i17 = 0; i17 < split.length; i17++) {
                                iArr[i17] = Integer.parseInt(split[i17]);
                            }
                            hashMap = this.f26517d[i13];
                            a10 = c.k(iArr, this.f26519f);
                            hashMap.put(str6, a10);
                            break;
                        case 4:
                            str4 = str7;
                            String[] split2 = str5.split(",", -1);
                            long[] jArr = new long[split2.length];
                            for (int i18 = 0; i18 < split2.length; i18++) {
                                jArr[i18] = Long.parseLong(split2[i18]);
                            }
                            hashMap = this.f26517d[i13];
                            a10 = c.g(jArr, this.f26519f);
                            hashMap.put(str6, a10);
                            break;
                        case 5:
                            str4 = str7;
                            String[] split3 = str5.split(",", -1);
                            e[] eVarArr = new e[split3.length];
                            int i19 = 0;
                            while (i19 < split3.length) {
                                String[] split4 = split3[i19].split(o2.f23978c, i14);
                                eVarArr[i19] = new e((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                i19++;
                                i14 = -1;
                            }
                            hashMap = this.f26517d[i13];
                            a10 = c.i(eVarArr, this.f26519f);
                            hashMap.put(str6, a10);
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            str3 = "Data format isn't one of expected formats: " + i10;
                            Log.w(str7, str3);
                            break;
                        case 9:
                            str4 = str7;
                            String[] split5 = str5.split(",", -1);
                            int[] iArr2 = new int[split5.length];
                            for (int i20 = 0; i20 < split5.length; i20++) {
                                iArr2[i20] = Integer.parseInt(split5[i20]);
                            }
                            hashMap2 = this.f26517d[i13];
                            c10 = c.c(iArr2, this.f26519f);
                            hashMap2.put(str6, c10);
                            break;
                        case 10:
                            String[] split6 = str5.split(",", -1);
                            e[] eVarArr2 = new e[split6.length];
                            int i21 = 0;
                            while (i21 < split6.length) {
                                String[] split7 = split6[i21].split(o2.f23978c, -1);
                                eVarArr2[i21] = new e((long) Double.parseDouble(split7[c11]), (long) Double.parseDouble(split7[i12]));
                                i21++;
                                str7 = str7;
                                i12 = 1;
                                c11 = 0;
                            }
                            str4 = str7;
                            hashMap2 = this.f26517d[i13];
                            c10 = c.d(eVarArr2, this.f26519f);
                            hashMap2.put(str6, c10);
                            break;
                        case 12:
                            String[] split8 = str5.split(",", -1);
                            double[] dArr = new double[split8.length];
                            for (int i22 = 0; i22 < split8.length; i22++) {
                                dArr[i22] = Double.parseDouble(split8[i22]);
                            }
                            this.f26517d[i13].put(str6, c.b(dArr, this.f26519f));
                            break;
                    }
                    i13++;
                    str7 = str4;
                    i11 = 2;
                    i12 = 1;
                    c11 = 0;
                }
            }
            str4 = str7;
            i13++;
            str7 = str4;
            i11 = 2;
            i12 = 1;
            c11 = 0;
        }
    }

    public String e(String str) {
        String str2;
        c g10 = g(str);
        if (g10 != null) {
            if (!T.contains(str)) {
                return g10.n(this.f26519f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = g10.f26539a;
                if (i10 == 5 || i10 == 10) {
                    e[] eVarArr = (e[]) g10.o(this.f26519f);
                    if (eVarArr != null && eVarArr.length == 3) {
                        e eVar = eVarArr[0];
                        e eVar2 = eVarArr[1];
                        e eVar3 = eVarArr[2];
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVar.f26546a / eVar.f26547b)), Integer.valueOf((int) (eVar2.f26546a / eVar2.f26547b)), Integer.valueOf((int) (eVar3.f26546a / eVar3.f26547b)));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + g10.f26539a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(g10.l(this.f26519f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int f(String str, int i10) {
        c g10 = g(str);
        if (g10 == null) {
            return i10;
        }
        try {
            return g10.m(this.f26519f);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public byte[] n() {
        int i10 = this.f26524k;
        if (i10 == 6 || i10 == 7) {
            return o();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] o() {
        InputStream inputStream;
        Closeable closeable = null;
        if (!this.f26520g) {
            return null;
        }
        byte[] bArr = this.f26523j;
        try {
            if (bArr != 0) {
                return bArr;
            }
            try {
                inputStream = this.f26515b;
                if (inputStream != null) {
                    try {
                        if (!inputStream.markSupported()) {
                            Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                            b(inputStream);
                            return null;
                        }
                        inputStream.reset();
                    } catch (IOException e10) {
                        e = e10;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                        b(inputStream);
                        return null;
                    }
                } else {
                    inputStream = this.f26514a != null ? new FileInputStream(this.f26514a) : null;
                }
                if (inputStream == null) {
                    throw new FileNotFoundException();
                }
                if (inputStream.skip(this.f26521h) != this.f26521h) {
                    throw new IOException("Corrupted image");
                }
                byte[] bArr2 = new byte[this.f26522i];
                if (inputStream.read(bArr2) != this.f26522i) {
                    throw new IOException("Corrupted image");
                }
                this.f26523j = bArr2;
                b(inputStream);
                return bArr2;
            } catch (IOException e11) {
                e = e11;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
                b(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable = bArr;
        }
    }

    public a(String str) {
        d[][] dVarArr = N;
        this.f26517d = new HashMap[dVarArr.length];
        this.f26518e = new HashSet(dVarArr.length);
        this.f26519f = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new IllegalArgumentException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f26515b = null;
        this.f26514a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                y(fileInputStream2);
                b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
