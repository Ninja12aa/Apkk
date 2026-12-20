package X0;

import E.z;
import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.mlkit.common.MlKitException;
import com.medallia.digital.mobilesdk.C2606t1;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final e f9269W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final e[][] f9270X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final e[] f9271Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final HashMap<Integer, e>[] f9272Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final HashMap<String, e>[] f9273a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Set<String> f9274b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f9275c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Charset f9276d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final byte[] f9277e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final byte[] f9278f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Pattern f9279g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Pattern f9280h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Pattern f9281i0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileDescriptor f9288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AssetManager.AssetInputStream f9289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<String, d>[] f9292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f9293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteOrder f9294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f9300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9302p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9303q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9304r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f9306t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9307u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f9282v = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final List<Integer> f9283w = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final List<Integer> f9284x = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f9285y = {8, 8, 8};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f9286z = {8};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f9247A = {-1, -40, -1};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f9248B = {102, 116, 121, 112};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f9249C = {109, 105, 102, 49};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final byte[] f9250D = {104, 101, 105, 99};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f9251E = {97, 118, 105, 102};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f9252F = {97, 118, 105, 115};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final byte[] f9253G = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f9254H = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final byte[] f9255I = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final byte[] f9256J = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final byte[] f9257K = {82, 73, 70, 70};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final byte[] f9258L = {87, 69, 66, 80};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f9259M = {69, 88, 73, 70};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f9260N = {-99, 1, 42};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f9261O = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f9262P = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final byte[] f9263Q = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final byte[] f9264R = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final byte[] f9265S = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String[] f9266T = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int[] f9267U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final byte[] f9268V = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: X0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    public class C0125a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f9308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f9309b;

        public C0125a(a aVar, g gVar) {
            this.f9309b = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // android.media.MediaDataSource
        public final long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f9308a;
                g gVar = this.f9309b;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) gVar.f9310a.available())) {
                        return -1;
                    }
                    gVar.b(j10);
                    this.f9308a = j10;
                }
                if (i11 > gVar.f9310a.available()) {
                    i11 = gVar.f9310a.available();
                }
                int i12 = gVar.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f9308a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f9308a = -1L;
            return -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f9310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteOrder f9312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f9313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f9314e;

        public b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f9310a = dataInputStream;
            dataInputStream.mark(0);
            this.f9311b = 0;
            this.f9312c = byteOrder;
            this.f9314e = inputStream instanceof b ? ((b) inputStream).f9314e : -1;
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f9314e = bArr.length;
        }

        public final void a(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                DataInputStream dataInputStream = this.f9310a;
                int i12 = i10 - i11;
                int iSkip = (int) dataInputStream.skip(i12);
                if (iSkip <= 0) {
                    if (this.f9313d == null) {
                        this.f9313d = new byte[Segment.SIZE];
                    }
                    iSkip = dataInputStream.read(this.f9313d, 0, Math.min(Segment.SIZE, i12));
                    if (iSkip == -1) {
                        throw new EOFException(i.h("Reached EOF while skipping ", i10, " bytes."));
                    }
                }
                i11 += iSkip;
            }
            this.f9311b += i11;
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.f9310a.available();
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public final int read() {
            this.f9311b++;
            return this.f9310a.read();
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) {
            int i12 = this.f9310a.read(bArr, i10, i11);
            this.f9311b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.f9311b++;
            return this.f9310a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.f9311b++;
            int i10 = this.f9310a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.f9311b += 2;
            return this.f9310a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.f9311b += bArr.length;
            this.f9310a.readFully(bArr);
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f9311b += i11;
            this.f9310a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.f9311b += 4;
            DataInputStream dataInputStream = this.f9310a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f9312c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f9312c);
        }

        @Override // java.io.DataInput
        public final String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            this.f9311b += 8;
            DataInputStream dataInputStream = this.f9310a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            int i15 = dataInputStream.read();
            int i16 = dataInputStream.read();
            int i17 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f9312c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f9312c);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            this.f9311b += 2;
            DataInputStream dataInputStream = this.f9310a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f9312c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f9312c);
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.f9311b += 2;
            return this.f9310a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.f9311b++;
            return this.f9310a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.f9311b += 2;
            DataInputStream dataInputStream = this.f9310a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f9312c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f9312c);
        }

        @Override // java.io.InputStream
        public final void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataOutputStream f9315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteOrder f9316b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f9315a = new DataOutputStream(outputStream);
            this.f9316b = byteOrder;
        }

        public final void a(int i10) throws IOException {
            this.f9315a.write(i10);
        }

        public final void b(int i10) throws IOException {
            ByteOrder byteOrder = this.f9316b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            DataOutputStream dataOutputStream = this.f9315a;
            if (byteOrder == byteOrder2) {
                dataOutputStream.write(i10 & C2606t1.f25309c);
                dataOutputStream.write((i10 >>> 8) & C2606t1.f25309c);
                dataOutputStream.write((i10 >>> 16) & C2606t1.f25309c);
                dataOutputStream.write((i10 >>> 24) & C2606t1.f25309c);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                dataOutputStream.write((i10 >>> 24) & C2606t1.f25309c);
                dataOutputStream.write((i10 >>> 16) & C2606t1.f25309c);
                dataOutputStream.write((i10 >>> 8) & C2606t1.f25309c);
                dataOutputStream.write(i10 & C2606t1.f25309c);
            }
        }

        public final void c(short s10) throws IOException {
            ByteOrder byteOrder = this.f9316b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            DataOutputStream dataOutputStream = this.f9315a;
            if (byteOrder == byteOrder2) {
                dataOutputStream.write(s10 & 255);
                dataOutputStream.write((s10 >>> 8) & C2606t1.f25309c);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                dataOutputStream.write((s10 >>> 8) & C2606t1.f25309c);
                dataOutputStream.write(s10 & 255);
            }
        }

        public final void e(long j10) throws IOException {
            if (j10 > KeyboardMap.kValueMask) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            b((int) j10);
        }

        public final void j(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            c((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f9315a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) {
            this.f9315a.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f9320d;

        public d(int i10, int i11, long j10, byte[] bArr) {
            this.f9317a = i10;
            this.f9318b = i11;
            this.f9319c = j10;
            this.f9320d = bArr;
        }

        public d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f9276d0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(String str) {
            byte[] bytes = str.concat("\u0000").getBytes(a.f9276d0);
            return new d(2, bytes.length, bytes);
        }

        public static d c(long j10, ByteOrder byteOrder) {
            return d(new long[]{j10}, byteOrder);
        }

        public static d d(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f9267U[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d e(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f9267U[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f9325a);
                byteBufferWrap.putInt((int) fVar.f9326b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d f(int i10, ByteOrder byteOrder) {
            return g(new int[]{i10}, byteOrder);
        }

        public static d g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f9267U[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public final double h(ByteOrder byteOrder) {
            Object objK = k(byteOrder);
            if (objK == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objK instanceof String) {
                return Double.parseDouble((String) objK);
            }
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objK instanceof int[]) {
                int[] iArr = (int[]) objK;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objK instanceof double[]) {
                double[] dArr = (double[]) objK;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objK instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objK;
            if (fVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            f fVar = fVarArr[0];
            return fVar.f9325a / fVar.f9326b;
        }

        public final int i(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objK instanceof String) {
                return Integer.parseInt((String) objK);
            }
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objK instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objK;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String j(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                return null;
            }
            if (objK instanceof String) {
                return (String) objK;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objK instanceof int[]) {
                int[] iArr = (int[]) objK;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objK instanceof double[]) {
                double[] dArr = (double[]) objK;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objK instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objK;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].f9325a);
                sb2.append('/');
                sb2.append(fVarArr[i10].f9326b);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:153:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:186:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x0038: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:18:0x0037 */
        /* JADX WARN: Type inference failed for: r3v10, types: [X0.a$f[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v11, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v12, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v5, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r3v7, types: [X0.a$f[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v8, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v9, types: [int[], java.io.Serializable] */
        public final Serializable k(ByteOrder byteOrder) throws Throwable {
            Throwable th;
            b bVar;
            InputStream inputStream;
            byte b10;
            int length = 0;
            byte[] bArr = this.f9320d;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(bArr);
                    try {
                        bVar.f9312c = byteOrder;
                        int i10 = this.f9317a;
                        int i11 = this.f9318b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.f9276d0);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i11 >= a.f9268V.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = a.f9268V;
                                        if (i12 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (bArr[i12] == bArr2[i12]) {
                                            i12++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (length < i11) {
                                        byte b11 = bArr[length];
                                        if (b11 == 0) {
                                            String string = sb2.toString();
                                            bVar.close();
                                            return string;
                                        }
                                        if (b11 >= 32) {
                                            sb2.append((char) b11);
                                        } else {
                                            sb2.append('?');
                                        }
                                        length++;
                                    }
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                String string2 = sb2.toString();
                                return string2;
                            case 3:
                                ?? r10 = new int[i11];
                                while (length < i11) {
                                    r10[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return r10;
                            case 4:
                                ?? r11 = new long[i11];
                                while (length < i11) {
                                    r11[length] = ((long) bVar.readInt()) & KeyboardMap.kValueMask;
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return r11;
                            case 5:
                                ?? r12 = new f[i11];
                                while (length < i11) {
                                    r12[length] = new f(((long) bVar.readInt()) & KeyboardMap.kValueMask, ((long) bVar.readInt()) & KeyboardMap.kValueMask, null);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return r12;
                            case 8:
                                ?? r13 = new int[i11];
                                while (length < i11) {
                                    r13[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return r13;
                            case 9:
                                ?? r14 = new int[i11];
                                while (length < i11) {
                                    r14[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                }
                                return r14;
                            case 10:
                                ?? r15 = new f[i11];
                                while (length < i11) {
                                    r15[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                }
                                return r15;
                            case 11:
                                ?? r16 = new double[i11];
                                while (length < i11) {
                                    r16[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                }
                                return r16;
                            case 12:
                                ?? r17 = new double[i11];
                                while (length < i11) {
                                    r17[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                }
                                return r17;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e21) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                                }
                                return null;
                        }
                    } catch (IOException e22) {
                        e = e22;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e23) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        throw th;
                    }
                    try {
                        inputStream2.close();
                        throw th;
                    } catch (IOException e24) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        throw th;
                    }
                }
            } catch (IOException e25) {
                e = e25;
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                    throw th;
                }
                inputStream2.close();
                throw th;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(a.f9266T[this.f9317a]);
            sb2.append(", data length:");
            return h.g(sb2, this.f9320d.length, ")");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f9324d;

        public e(String str, int i10, int i11) {
            this.f9322b = str;
            this.f9321a = i10;
            this.f9323c = i11;
            this.f9324d = -1;
        }

        public e(String str, int i10, int i11, int i12) {
            this.f9322b = str;
            this.f9321a = i10;
            this.f9323c = i11;
            this.f9324d = i12;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9326b;

        private f(long j10, long j11) {
            if (j11 == 0) {
                this.f9325a = 0L;
                this.f9326b = 1L;
            } else {
                this.f9325a = j10;
                this.f9326b = j11;
            }
        }

        public /* synthetic */ f(long j10, long j11, C0125a c0125a) {
            this(j10, j11);
        }

        public static f a(double d10) {
            long j10;
            long j11;
            long j12 = 1;
            if (d10 >= 9.223372036854776E18d || d10 <= -9.223372036854776E18d) {
                return new f(d10 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d10);
            long j13 = 0;
            long j14 = 1;
            double d11 = dAbs;
            long j15 = 0;
            while (true) {
                double d12 = d11 % 1.0d;
                long j16 = (long) (d11 - d12);
                j10 = j15 + (j16 * j12);
                j11 = (j16 * j13) + j14;
                d11 = 1.0d / d12;
                long j17 = j12;
                if (Math.abs(dAbs - (j10 / j11)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j14 = j13;
                j12 = j10;
                j15 = j17;
                j13 = j11;
            }
            if (d10 < 0.0d) {
                j10 = -j10;
            }
            return new f(j10, j11);
        }

        public final String toString() {
            return this.f9325a + W0.f24417c + this.f9326b;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class g extends b {
        public g(InputStream inputStream) {
            super(inputStream);
            if (!inputStream.markSupported()) {
                throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            }
            this.f9310a.mark(Integer.MAX_VALUE);
        }

        public g(byte[] bArr) {
            super(bArr);
            this.f9310a.mark(Integer.MAX_VALUE);
        }

        public final void b(long j10) throws IOException {
            int i10 = this.f9311b;
            if (i10 > j10) {
                this.f9311b = 0;
                this.f9310a.reset();
            } else {
                j10 -= (long) i10;
            }
            a((int) j10);
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", C2606t1.f25309c, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", C2606t1.f25309c, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f9269W = new e("StripOffsets", 273, 3);
        f9270X = new e[][]{eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)}, new e[]{new e("AspectFrame", 4371, 3)}, new e[]{new e("ColorSpace", 55, 3)}};
        f9271Y = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f9272Z = new HashMap[10];
        f9273a0 = new HashMap[10];
        f9274b0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f9275c0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f9276d0 = charsetForName;
        f9277e0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f9278f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr6 = f9270X;
            if (i10 >= eVarArr6.length) {
                HashMap<Integer, Integer> map = f9275c0;
                e[] eVarArr7 = f9271Y;
                map.put(Integer.valueOf(eVarArr7[0].f9321a), 5);
                map.put(Integer.valueOf(eVarArr7[1].f9321a), 1);
                map.put(Integer.valueOf(eVarArr7[2].f9321a), 2);
                map.put(Integer.valueOf(eVarArr7[3].f9321a), 3);
                map.put(Integer.valueOf(eVarArr7[4].f9321a), 7);
                map.put(Integer.valueOf(eVarArr7[5].f9321a), 8);
                Pattern.compile(".*[1-9].*");
                f9279g0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f9280h0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f9281i0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f9272Z[i10] = new HashMap<>();
            f9273a0[i10] = new HashMap<>();
            for (e eVar : eVarArr6[i10]) {
                f9272Z[i10].put(Integer.valueOf(eVar.f9321a), eVar);
                f9273a0[i10].put(eVar.f9322b, eVar);
            }
            i10++;
        }
    }

    public a(File file) throws Throwable {
        e[][] eVarArr = f9270X;
        this.f9292f = new HashMap[eVarArr.length];
        this.f9293g = new HashSet(eVarArr.length);
        this.f9294h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        s(file.getAbsolutePath());
    }

    public a(FileDescriptor fileDescriptor) throws Throwable {
        boolean z10;
        FileInputStream fileInputStream;
        Throwable th;
        e[][] eVarArr = f9270X;
        this.f9292f = new HashMap[eVarArr.length];
        this.f9293g = new HashSet(eVarArr.length);
        this.f9294h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor == null) {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
        this.f9289c = null;
        this.f9287a = null;
        if (t(fileDescriptor)) {
            this.f9288b = fileDescriptor;
            try {
                fileDescriptor = Os.dup(fileDescriptor);
                z10 = true;
            } catch (Exception e10) {
                throw new IOException("Failed to duplicate file descriptor", e10);
            }
        } else {
            this.f9288b = null;
            z10 = false;
        }
        try {
            fileInputStream = new FileInputStream(fileDescriptor);
            try {
                v(fileInputStream);
                X0.b.b(fileInputStream);
                if (z10) {
                    X0.b.a(fileDescriptor);
                }
            } catch (Throwable th2) {
                th = th2;
                X0.b.b(fileInputStream);
                if (z10) {
                    X0.b.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public a(InputStream inputStream, int i10) {
        e[][] eVarArr = f9270X;
        this.f9292f = new HashMap[eVarArr.length];
        this.f9293g = new HashSet(eVarArr.length);
        this.f9294h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f9287a = null;
        boolean z10 = i10 == 1;
        this.f9291e = z10;
        if (z10) {
            this.f9289c = null;
            this.f9288b = null;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f9289c = (AssetManager.AssetInputStream) inputStream;
            this.f9288b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (t(fileInputStream.getFD())) {
                this.f9289c = null;
                this.f9288b = fileInputStream.getFD();
            } else {
                this.f9289c = null;
                this.f9288b = null;
            }
        } else {
            this.f9289c = null;
            this.f9288b = null;
        }
        v(inputStream);
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f9270X;
        this.f9292f = new HashMap[eVarArr.length];
        this.f9293g = new HashSet(eVarArr.length);
        this.f9294h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        s(str);
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split(W0.f24417c, -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split(W0.f24417c, -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split(W0.f24417c, -1);
            double d12 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d11 / 60.0d) + d10;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static Pair<Integer, Integer> q(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairQ = q(strArrSplit[0]);
            if (((Integer) pairQ.first).intValue() == 2) {
                return pairQ;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairQ2 = q(strArrSplit[i10]);
                int iIntValue = (((Integer) pairQ2.first).equals(pairQ.first) || ((Integer) pairQ2.second).equals(pairQ.first)) ? ((Integer) pairQ.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairQ.second).intValue() == -1 || !(((Integer) pairQ2.first).equals(pairQ.second) || ((Integer) pairQ2.second).equals(pairQ.second))) ? -1 : ((Integer) pairQ.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairQ = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairQ = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairQ;
        }
        if (!str.contains(W0.f24417c)) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                        return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split(W0.f24417c, -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    public static boolean t(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f9282v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    public static ByteOrder y(b bVar) throws IOException {
        short s10 = bVar.readShort();
        boolean z10 = f9282v;
        if (s10 == 18761) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:109:0x0216  */
    /* JADX WARN: Code duplicated, block: B:110:0x0222  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:115:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x024f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0286  */
    /* JADX WARN: Code duplicated, block: B:129:0x028e  */
    /* JADX WARN: Code duplicated, block: B:132:0x02af  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:148:0x0322  */
    /* JADX WARN: Code duplicated, block: B:172:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0147  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0178  */
    /* JADX WARN: Code duplicated, block: B:83:0x017a  */
    /* JADX WARN: Code duplicated, block: B:84:0x017f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fc  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x028e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0127, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0153, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01d9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void A(g gVar, int i10) throws IOException {
        HashMap<String, d>[] mapArr;
        String str;
        long j10;
        boolean z10;
        int i11;
        Integer num;
        HashSet hashSet;
        long j11;
        String str2;
        String str3;
        int i12;
        int unsignedShort;
        long j12;
        int i13;
        String strJ;
        int i14;
        Integer numValueOf = Integer.valueOf(gVar.f9311b);
        HashSet hashSet2 = this.f9293g;
        hashSet2.add(numValueOf);
        short s10 = gVar.readShort();
        boolean z11 = f9282v;
        String str4 = "ExifInterface";
        if (z11) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (true) {
            mapArr = this.f9292f;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i15 = gVar.readInt();
            long j13 = ((long) gVar.f9311b) + 4;
            e eVar = f9272Z[i10].get(Integer.valueOf(unsignedShort2));
            if (z11) {
                Log.d(str4, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar != null ? eVar.f9322b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i15)));
            }
            if (eVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f9267U;
                    if (unsignedShort3 < iArr.length) {
                        int i16 = eVar.f9323c;
                        if (i16 == 7 || unsignedShort3 == 7 || i16 == unsignedShort3 || (i11 = eVar.f9324d) == unsignedShort3 || (((i16 == 4 || i11 == 4) && unsignedShort3 == 3) || (((i16 == 9 || i11 == 9) && unsignedShort3 == 8) || ((i16 == 12 || i11 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i16;
                            }
                            j10 = ((long) iArr[unsignedShort3]) * ((long) i15);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z11) {
                                    Log.d(str4, "Skip the tag entry since the number of components is invalid: " + i15);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z11) {
                            StringBuilder sb2 = new StringBuilder("Skip the tag entry since data format (");
                            sb2.append(f9266T[unsignedShort3]);
                            sb2.append(") is unexpected for tag: ");
                            p246p8.a.l(eVar.f9322b, str4, sb2);
                        }
                    } else if (z11) {
                        Log.d(str4, "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                } else if (z11) {
                    Log.d(str4, "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                if (z10) {
                    if (j10 > 4) {
                        i14 = gVar.readInt();
                        if (z11) {
                            Log.d(str4, "seek to data offset: " + i14);
                        }
                        if (this.f9290d != 7) {
                            if ("MakerNote".equals(eVar.f9322b)) {
                                this.f9303q = i14;
                            } else if (i10 != 6 && "ThumbnailImage".equals(eVar.f9322b)) {
                                this.f9304r = i14;
                                this.f9305s = i15;
                                d dVarF = d.f(6, this.f9294h);
                                d dVarC = d.c(this.f9304r, this.f9294h);
                                d dVarC2 = d.c(this.f9305s, this.f9294h);
                                mapArr[4].put("Compression", dVarF);
                                mapArr[4].put("JPEGInterchangeFormat", dVarC);
                                mapArr[4].put("JPEGInterchangeFormatLength", dVarC2);
                            }
                        }
                        gVar.b(i14);
                    } else {
                        j13 = j13;
                        unsignedShort3 = unsignedShort3;
                        i15 = i15;
                    }
                    num = f9275c0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d(str4, "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        i12 = unsignedShort3;
                        if (i12 != 3) {
                            if (i12 != 4) {
                                j12 = ((long) gVar.readInt()) & KeyboardMap.kValueMask;
                            } else if (i12 == 8) {
                                unsignedShort = gVar.readShort();
                            } else if (i12 != 9 || i12 == 13) {
                                unsignedShort = gVar.readInt();
                            } else {
                                j12 = -1;
                            }
                            if (z11) {
                                Log.d(str4, String.format("Offset: %d, tagName: %s", Long.valueOf(j12), eVar.f9322b));
                            }
                            i13 = gVar.f9314e;
                            if (j12 > 0 || (i13 != -1 && j12 >= i13)) {
                                hashSet = hashSet2;
                                if (z11) {
                                    strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strJ = strJ + " (total length: " + i13 + ")";
                                    }
                                    Log.d(str4, strJ);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (!hashSet.contains(Integer.valueOf((int) j12))) {
                                    gVar.b(j12);
                                    A(gVar, num.intValue());
                                } else if (z11) {
                                    StringBuilder sb3 = new StringBuilder("Skip jump into the IFD since it has already been read: IfdType ");
                                    sb3.append(num);
                                    sb3.append(" (at ");
                                    sb3.append(j12);
                                    p246p8.a.l(")", str4, sb3);
                                }
                            }
                            gVar.b(j13);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        j12 = unsignedShort;
                        if (z11) {
                            Log.d(str4, String.format("Offset: %d, tagName: %s", Long.valueOf(j12), eVar.f9322b));
                        }
                        i13 = gVar.f9314e;
                        if (j12 > 0) {
                            hashSet = hashSet2;
                            if (z11) {
                                strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d(str4, strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z11) {
                                strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d(str4, strJ);
                            }
                        }
                        gVar.b(j13);
                    } else {
                        hashSet = hashSet2;
                        j11 = j13;
                        int i17 = gVar.f9311b + this.f9302p;
                        byte[] bArr = new byte[(int) j10];
                        gVar.readFully(bArr);
                        z11 = z11;
                        str2 = str4;
                        d dVar = new d(unsignedShort3, i15, i17, bArr);
                        mapArr[i10].put(eVar.f9322b, dVar);
                        str3 = eVar.f9322b;
                        if ("DNGVersion".equals(str3)) {
                            this.f9290d = 3;
                        }
                        if (((!"Make".equals(str3) || "Model".equals(str3)) && dVar.j(this.f9294h).contains("PENTAX")) || ("Compression".equals(str3) && dVar.i(this.f9294h) == 65535)) {
                            this.f9290d = 8;
                        }
                        if (gVar.f9311b != j11) {
                            gVar.b(j11);
                        }
                    }
                    s11 = (short) (s11 + 1);
                    z11 = z11;
                    hashSet2 = hashSet;
                    s10 = s10;
                    str4 = str2;
                } else {
                    gVar.b(j13);
                    hashSet = hashSet2;
                }
                str2 = str4;
                s11 = (short) (s11 + 1);
                z11 = z11;
                hashSet2 = hashSet;
                s10 = s10;
                str4 = str2;
            } else if (z11) {
                Log.d(str4, "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j10 = 0;
            z10 = false;
            if (z10) {
                gVar.b(j13);
                hashSet = hashSet2;
            } else {
                if (j10 > 4) {
                    i14 = gVar.readInt();
                    if (z11) {
                        Log.d(str4, "seek to data offset: " + i14);
                    }
                    if (this.f9290d != 7) {
                        if ("MakerNote".equals(eVar.f9322b)) {
                            this.f9303q = i14;
                        } else if (i10 != 6) {
                        }
                    }
                    gVar.b(i14);
                } else {
                    j13 = j13;
                    unsignedShort3 = unsignedShort3;
                    i15 = i15;
                }
                num = f9275c0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d(str4, "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    i12 = unsignedShort3;
                    if (i12 != 3) {
                        if (i12 != 4) {
                            j12 = ((long) gVar.readInt()) & KeyboardMap.kValueMask;
                        } else if (i12 == 8) {
                            if (i12 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11) {
                            Log.d(str4, String.format("Offset: %d, tagName: %s", Long.valueOf(j12), eVar.f9322b));
                        }
                        i13 = gVar.f9314e;
                        if (j12 > 0) {
                            hashSet = hashSet2;
                            if (z11) {
                                strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d(str4, strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z11) {
                                strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d(str4, strJ);
                            }
                        }
                        gVar.b(j13);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    j12 = unsignedShort;
                    if (z11) {
                        Log.d(str4, String.format("Offset: %d, tagName: %s", Long.valueOf(j12), eVar.f9322b));
                    }
                    i13 = gVar.f9314e;
                    if (j12 > 0) {
                        hashSet = hashSet2;
                        if (z11) {
                            strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strJ = strJ + " (total length: " + i13 + ")";
                            }
                            Log.d(str4, strJ);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z11) {
                            strJ = z.j(j12, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strJ = strJ + " (total length: " + i13 + ")";
                            }
                            Log.d(str4, strJ);
                        }
                    }
                    gVar.b(j13);
                } else {
                    hashSet = hashSet2;
                    j11 = j13;
                    int i18 = gVar.f9311b + this.f9302p;
                    byte[] bArr2 = new byte[(int) j10];
                    gVar.readFully(bArr2);
                    z11 = z11;
                    str2 = str4;
                    d dVar2 = new d(unsignedShort3, i15, i18, bArr2);
                    mapArr[i10].put(eVar.f9322b, dVar2);
                    str3 = eVar.f9322b;
                    if ("DNGVersion".equals(str3)) {
                        this.f9290d = 3;
                    }
                    if (!"Make".equals(str3)) {
                    }
                    this.f9290d = 8;
                    if (gVar.f9311b != j11) {
                        gVar.b(j11);
                    }
                }
                s11 = (short) (s11 + 1);
                z11 = z11;
                hashSet2 = hashSet;
                s10 = s10;
                str4 = str2;
            }
            str2 = str4;
            s11 = (short) (s11 + 1);
            z11 = z11;
            hashSet2 = hashSet;
            s10 = s10;
            str4 = str2;
        }
        HashSet hashSet3 = hashSet2;
        String str5 = str4;
        boolean z12 = z11;
        int i19 = gVar.readInt();
        if (z12) {
            str = str5;
            Log.d(str, String.format("nextIfdOffset: %d", Integer.valueOf(i19)));
        } else {
            str = str5;
        }
        long j14 = i19;
        if (j14 <= 0) {
            if (z12) {
                Log.d(str, "Stop reading file since a wrong offset may cause an infinite loop: " + i19);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i19))) {
            if (z12) {
                Log.d(str, "Stop reading file since re-reading an IFD may cause an infinite loop: " + i19);
                return;
            }
            return;
        }
        gVar.b(j14);
        if (mapArr[4].isEmpty()) {
            A(gVar, 4);
        } else if (mapArr[5].isEmpty()) {
            A(gVar, 5);
        }
    }

    public final void B(String str) {
        for (int i10 = 0; i10 < f9270X.length; i10++) {
            this.f9292f[i10].remove(str);
        }
    }

    public final void C(int i10, String str, String str2) {
        HashMap<String, d>[] mapArr = this.f9292f;
        if (mapArr[i10].isEmpty() || mapArr[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = mapArr[i10];
        map.put(str2, map.get(str));
        mapArr[i10].remove(str);
    }

    public final void D(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte b10;
        byte[] bArr;
        if (f9282v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        c cVar = new c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        cVar.a(-1);
        cVar.a(-31);
        this.f9302p = L(cVar);
        d dVar = this.f9306t;
        byte[] bArr2 = f9278f0;
        if (dVar != null) {
            cVar.write(-1);
            cVar.a(-31);
            cVar.j(bArr2.length + 2 + this.f9306t.f9320d.length);
            cVar.write(bArr2);
            cVar.write(this.f9306t.f9320d);
            this.f9307u = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            do {
                b10 = bVar.readByte();
            } while (b10 == -1);
            if (b10 == -39 || b10 == -38) {
                cVar.a(-1);
                cVar.a(b10);
                X0.b.e(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.a(-1);
                cVar.a(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.j(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr3, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                int length2 = bArr2.length;
                byte[] bArr4 = f9277e0;
                if (length >= length2) {
                    bArr = new byte[bArr2.length];
                } else {
                    bArr = length >= bArr4.length ? new byte[bArr4.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (X0.b.f(bArr, bArr4) || X0.b.f(bArr, bArr2)) {
                        bVar.a(length - bArr.length);
                    }
                }
                cVar.a(-1);
                cVar.a(b10);
                cVar.j(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i12 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i12 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i12);
                    length -= i12;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0088 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0041 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0075 -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void E(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = X0.a.f9282v
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            X0.a$b r0 = new X0.a$b
            r0.<init>(r9)
            X0.a$c r9 = new X0.a$c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = X0.a.f9255I
            int r10 = r10.length
            X0.b.d(r0, r9, r10)
            X0.a$d r10 = r8.f9306t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.f9307u
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            X0.b.e(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            X0.b.d(r0, r9, r3)
            int r3 = r8.f9302p
            if (r3 != 0) goto L6a
            r8.M(r9)
            r1 = r2
        L6a:
            X0.a$d r3 = r8.f9306t
            if (r3 == 0) goto L41
            boolean r3 = r8.f9307u
            if (r3 != 0) goto L41
            r8.N(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.M(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = X0.a.f9256J
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            X0.a$d r10 = r8.f9306t
            if (r10 == 0) goto La9
            r8.N(r9)
        La9:
            r0.a(r6)
            goto L75
        Lad:
            r9.b(r3)
            r9.b(r4)
            r9.write(r7)
            X0.b.d(r0, r9, r6)
            goto L41
        Lba:
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            X0.b.d(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.a.E(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0271 A[Catch: all -> 0x0237, Exception -> 0x023c, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x023c, all -> 0x0237, blocks: (B:112:0x0271, B:98:0x022d, B:107:0x0248), top: B:147:0x0056 }] */
    public final void F(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        c cVar;
        int i10;
        int i11;
        boolean z10;
        int i12;
        ByteArrayOutputStream byteArrayOutputStream2;
        int iL;
        int i13;
        byte[] bArr;
        boolean z11;
        c cVar2;
        if (f9282v) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(bufferedInputStream, byteOrder);
        c cVar3 = new c(bufferedOutputStream, byteOrder);
        byte[] bArr2 = f9257K;
        X0.b.d(bVar, cVar3, bArr2.length);
        int i14 = bVar.readInt();
        byte[] bArr3 = f9258L;
        bVar.a(bArr3.length);
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    c cVar4 = new c(byteArrayOutputStream4, byteOrder);
                    int i15 = this.f9302p;
                    try {
                        try {
                            try {
                                if (i15 == 0) {
                                    byte[] bArr4 = new byte[4];
                                    bVar.readFully(bArr4);
                                    byte[] bArr5 = f9261O;
                                    boolean zEquals = Arrays.equals(bArr4, bArr5);
                                    byte[] bArr6 = f9263Q;
                                    byte[] bArr7 = f9262P;
                                    if (!zEquals) {
                                        if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                            int i16 = bVar.readInt();
                                            int i17 = i16 % 2 == 1 ? i16 + 1 : i16;
                                            byte[] bArr8 = new byte[3];
                                            boolean zEquals2 = Arrays.equals(bArr4, bArr6);
                                            byte[] bArr9 = f9260N;
                                            if (zEquals2) {
                                                bVar.readFully(bArr8);
                                                byte[] bArr10 = new byte[3];
                                                bVar.readFully(bArr10);
                                                if (!Arrays.equals(bArr9, bArr10)) {
                                                    throw new IOException("Error checking VP8 signature");
                                                }
                                                i11 = bVar.readInt();
                                                cVar = cVar3;
                                                i17 -= 10;
                                                i12 = (i11 >> 16) & 16383;
                                                i10 = i11 & 16383;
                                                z10 = false;
                                            } else {
                                                cVar = cVar3;
                                                if (!Arrays.equals(bArr4, bArr7)) {
                                                    i10 = 0;
                                                    i11 = 0;
                                                    z10 = false;
                                                    i12 = 0;
                                                } else {
                                                    if (bVar.readByte() != 47) {
                                                        throw new IOException("Error checking VP8L signature");
                                                    }
                                                    i11 = bVar.readInt();
                                                    z10 = true;
                                                    i10 = (i11 & 16383) + 1;
                                                    i12 = ((i11 & 268419072) >>> 14) + 1;
                                                    if ((i11 & 268435456) == 0) {
                                                        z10 = false;
                                                    }
                                                    i17 -= 5;
                                                }
                                            }
                                            cVar4.write(bArr5);
                                            cVar4.b(10);
                                            byte[] bArr11 = new byte[10];
                                            if (z10) {
                                                bArr11[0] = (byte) (bArr11[0] | 16);
                                            }
                                            bArr11[0] = (byte) (bArr11[0] | 8);
                                            int i18 = i10 - 1;
                                            byteArrayOutputStream2 = byteArrayOutputStream4;
                                            int i19 = i12 - 1;
                                            try {
                                                bArr11[4] = (byte) i18;
                                                bArr11[5] = (byte) (i18 >> 8);
                                                bArr11[6] = (byte) (i18 >> 16);
                                                bArr11[7] = (byte) i19;
                                                bArr11[8] = (byte) (i19 >> 8);
                                                bArr11[9] = (byte) (i19 >> 16);
                                                cVar4.write(bArr11);
                                                cVar4.write(bArr4);
                                                cVar4.b(i16);
                                                if (Arrays.equals(bArr4, bArr6)) {
                                                    cVar4.write(bArr8);
                                                    cVar4.write(bArr9);
                                                    cVar4.b(i11);
                                                } else if (Arrays.equals(bArr4, bArr7)) {
                                                    cVar4.write(47);
                                                    cVar4.b(i11);
                                                }
                                                X0.b.d(bVar, cVar4, i17);
                                                iL = L(cVar4);
                                                i13 = 8;
                                            } catch (Exception e10) {
                                                e = e10;
                                                byteArrayOutputStream = byteArrayOutputStream2;
                                            } catch (Throwable th) {
                                                th = th;
                                                byteArrayOutputStream = byteArrayOutputStream2;
                                                byteArrayOutputStream3 = byteArrayOutputStream;
                                                X0.b.b(byteArrayOutputStream3);
                                                throw th;
                                            }
                                        } else {
                                            cVar = cVar3;
                                            bArr3 = bArr3;
                                            byteArrayOutputStream2 = byteArrayOutputStream4;
                                            i13 = 8;
                                            iL = -1;
                                        }
                                        X0.b.d(bVar, cVar4, (i14 + i13) - bVar.f9311b);
                                        byte[] bArr12 = bArr3;
                                        cVar2 = cVar;
                                        cVar2.b(byteArrayOutputStream2.size() + bArr12.length);
                                        cVar2.write(bArr12);
                                        if (iL != -1) {
                                            this.f9302p = cVar2.f9315a.size() + iL;
                                        }
                                        byteArrayOutputStream = byteArrayOutputStream2;
                                        byteArrayOutputStream.writeTo(cVar2);
                                        X0.b.e(bVar, cVar2);
                                        X0.b.b(byteArrayOutputStream);
                                        return;
                                    }
                                    int i20 = bVar.readInt();
                                    byte[] bArr13 = new byte[i20 % 2 == 1 ? i20 + 1 : i20];
                                    bVar.readFully(bArr13);
                                    byte b10 = (byte) (bArr13[0] | 8);
                                    bArr13[0] = b10;
                                    boolean z12 = ((b10 >> 1) & 1) == 1;
                                    cVar4.write(bArr5);
                                    cVar4.b(i20);
                                    cVar4.write(bArr13);
                                    if (z12) {
                                        byte[] bArr14 = f9264R;
                                        do {
                                            bArr = new byte[4];
                                            bVar.readFully(bArr);
                                            int i21 = bVar.readInt();
                                            cVar4.write(bArr);
                                            cVar4.b(i21);
                                            if (i21 % 2 == 1) {
                                                i21++;
                                            }
                                            X0.b.d(bVar, cVar4, i21);
                                        } while (!Arrays.equals(bArr, bArr14));
                                        while (true) {
                                            byte[] bArr15 = new byte[4];
                                            try {
                                                bVar.readFully(bArr15);
                                                z11 = !Arrays.equals(bArr15, f9265S);
                                            } catch (EOFException unused) {
                                                z11 = true;
                                            }
                                            if (z11) {
                                                break;
                                            }
                                            int i22 = bVar.readInt();
                                            cVar4.write(bArr15);
                                            cVar4.b(i22);
                                            if (i22 % 2 == 1) {
                                                i22++;
                                            }
                                            X0.b.d(bVar, cVar4, i22);
                                        }
                                        iL = L(cVar4);
                                    } else {
                                        while (true) {
                                            byte[] bArr16 = new byte[4];
                                            bVar.readFully(bArr16);
                                            int i23 = bVar.readInt();
                                            cVar4.write(bArr16);
                                            cVar4.b(i23);
                                            if (i23 % 2 == 1) {
                                                i23++;
                                            }
                                            X0.b.d(bVar, cVar4, i23);
                                            if (Arrays.equals(bArr16, bArr6) || (bArr7 != null && Arrays.equals(bArr16, bArr7))) {
                                                break;
                                            }
                                        }
                                        iL = L(cVar4);
                                    }
                                    byteArrayOutputStream3 = byteArrayOutputStream;
                                    throw new IOException("Failed to save WebP file", e);
                                }
                                X0.b.d(bVar, cVar4, (i15 - ((bArr2.length + 4) + bArr3.length)) - 8);
                                bVar.a(4);
                                int i24 = bVar.readInt();
                                if (i24 % 2 != 0) {
                                    i24++;
                                }
                                bVar.a(i24);
                                iL = L(cVar4);
                                byteArrayOutputStream.writeTo(cVar2);
                                X0.b.e(bVar, cVar2);
                                X0.b.b(byteArrayOutputStream);
                                return;
                            } catch (Exception e11) {
                                e = e11;
                            } catch (Throwable th2) {
                                th = th2;
                                byteArrayOutputStream3 = byteArrayOutputStream;
                                X0.b.b(byteArrayOutputStream3);
                                throw th;
                            }
                            cVar = cVar3;
                            bArr3 = bArr3;
                            byteArrayOutputStream2 = byteArrayOutputStream4;
                            i13 = 8;
                            X0.b.d(bVar, cVar4, (i14 + i13) - bVar.f9311b);
                            byte[] bArr17 = bArr3;
                            cVar2 = cVar;
                            cVar2.b(byteArrayOutputStream2.size() + bArr17.length);
                            cVar2.write(bArr17);
                            if (iL != -1) {
                                this.f9302p = cVar2.f9315a.size() + iL;
                            }
                            byteArrayOutputStream = byteArrayOutputStream2;
                        } catch (Exception e12) {
                            e = e12;
                            byteArrayOutputStream3 = byteArrayOutputStream2;
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream3 = byteArrayOutputStream2;
                            X0.b.b(byteArrayOutputStream3);
                            throw th;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        byteArrayOutputStream3 = byteArrayOutputStream4;
                    } catch (Throwable th4) {
                        th = th4;
                        byteArrayOutputStream3 = byteArrayOutputStream4;
                        X0.b.b(byteArrayOutputStream3);
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                    byteArrayOutputStream = byteArrayOutputStream4;
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = byteArrayOutputStream4;
                }
            } catch (Exception e15) {
                e = e15;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x025c  */
    /* JADX WARN: Code duplicated, block: B:118:0x026e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0279 A[LOOP:1: B:119:0x0276->B:121:0x0279, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0297 A[LOOP:2: B:123:0x0295->B:124:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c3 A[LOOP:3: B:127:0x02c0->B:129:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x030d A[LOOP:4: B:131:0x030b->B:132:0x030d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x032c  */
    /* JADX WARN: Code duplicated, block: B:137:0x033d A[LOOP:5: B:135:0x033a->B:137:0x033d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x035d A[LOOP:6: B:139:0x035b->B:140:0x035d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x0375  */
    /* JADX WARN: Code duplicated, block: B:145:0x0388 A[LOOP:7: B:143:0x0385->B:145:0x0388, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d9 A[LOOP:8: B:148:0x03d6->B:150:0x03d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0405 A[LOOP:9: B:153:0x0402->B:155:0x0405, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x041c  */
    /* JADX WARN: Code duplicated, block: B:158:0x042e  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x025c, please report this as an issue */
    public final void G(String str, String str2) {
        String str3;
        e eVar;
        int[] iArr;
        boolean z10;
        String str4;
        HashMap<String, d>[] mapArr;
        int i10;
        boolean z11;
        String[] strArrSplit;
        int[] iArr2;
        int i11;
        String[] strArrSplit2;
        long[] jArr;
        int i12;
        int i13;
        String[] strArrSplit3;
        f[] fVarArr;
        int i14;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i15;
        ByteBuffer byteBufferWrap;
        int i16;
        String[] strArrSplit5;
        int length2;
        f[] fVarArr2;
        int i17;
        ByteBuffer byteBufferWrap2;
        int i18;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i19;
        ByteBuffer byteBufferWrap3;
        int i20;
        String strReplaceAll = str2;
        boolean zEquals = "ISOSpeedRatings".equals(str);
        boolean z12 = f9282v;
        String str5 = "ExifInterface";
        if (zEquals) {
            if (z12) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str3 = "PhotographicSensitivity";
        } else {
            str3 = str;
        }
        int i21 = 2;
        int i22 = 1;
        if (strReplaceAll != null) {
            if (f9274b0.contains(str3) && !strReplaceAll.contains(W0.f24417c)) {
                try {
                    strReplaceAll = f.a(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f9279g0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = f9280h0.matcher(strReplaceAll).find();
                boolean zFind2 = f9281i0.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        boolean zEquals2 = "Xmp".equals(str3);
        int i23 = 12;
        int i24 = 4;
        HashMap<String, d>[] mapArr2 = this.f9292f;
        boolean z13 = false;
        if (zEquals2) {
            boolean z14 = mapArr2[0].containsKey("Xmp") || mapArr2[5].containsKey("Xmp");
            int i25 = this.f9290d;
            char c10 = i25 != 4 ? (i25 == 9 || i25 == 15 || i25 == 12 || i25 == 13) ? (char) 2 : (char) 1 : (char) 3;
            if ((c10 == 2 && (this.f9306t != null || !z14)) || (c10 == 3 && !z14)) {
                this.f9306t = strReplaceAll != null ? d.a(strReplaceAll) : null;
                return;
            }
        }
        int i26 = 0;
        while (i26 < f9270X.length) {
            if ((i26 == i24 && !this.f9295i) || (eVar = f9273a0[i26].get(str3)) == null) {
                z10 = z12;
                i10 = i22;
                mapArr = mapArr2;
                z11 = z13;
                str4 = str5;
            } else if (strReplaceAll != null) {
                Pair<Integer, Integer> pairQ = q(strReplaceAll);
                int iIntValue = ((Integer) pairQ.first).intValue();
                int i27 = -1;
                int i28 = eVar.f9323c;
                if (i28 != iIntValue && i28 != ((Integer) pairQ.second).intValue()) {
                    int i29 = eVar.f9324d;
                    if (i29 == -1 || !(i29 == ((Integer) pairQ.first).intValue() || i29 == ((Integer) pairQ.second).intValue())) {
                        if (i28 != i22 && i28 != 7 && i28 != i21) {
                            if (z12) {
                                StringBuilder sbQ = C1443e.q("Given tag (", str3, ") value didn't match with one of expected formats: ");
                                String[] strArr = f9266T;
                                sbQ.append(strArr[i28]);
                                sbQ.append(i29 == -1 ? "" : ", " + strArr[i29]);
                                sbQ.append(" (guess: ");
                                sbQ.append(strArr[((Integer) pairQ.first).intValue()]);
                                sbQ.append(((Integer) pairQ.second).intValue() != -1 ? ", " + strArr[((Integer) pairQ.second).intValue()] : "");
                                sbQ.append(")");
                                Log.d(str5, sbQ.toString());
                            } else {
                                z10 = z12;
                                str4 = str5;
                                i10 = i22;
                                mapArr = mapArr2;
                            }
                            z11 = false;
                        }
                        z10 = z12;
                        str4 = str5;
                        mapArr = mapArr2;
                        i10 = 1;
                        z11 = false;
                    } else {
                        i28 = i29;
                    }
                    iArr = f9267U;
                    switch (i28) {
                        case 1:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.b(strReplaceAll));
                            break;
                        case 3:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            strArrSplit = strReplaceAll.split(",", -1);
                            iArr2 = new int[strArrSplit.length];
                            for (i11 = 0; i11 < strArrSplit.length; i11++) {
                                iArr2[i11] = Integer.parseInt(strArrSplit[i11]);
                            }
                            mapArr[i26].put(str3, d.g(iArr2, this.f9294h));
                            break;
                        case 4:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            strArrSplit2 = strReplaceAll.split(",", -1);
                            jArr = new long[strArrSplit2.length];
                            for (i12 = 0; i12 < strArrSplit2.length; i12++) {
                                jArr[i12] = Long.parseLong(strArrSplit2[i12]);
                            }
                            mapArr[i26].put(str3, d.d(jArr, this.f9294h));
                            break;
                        case 5:
                            z10 = z12;
                            str4 = str5;
                            i13 = -1;
                            mapArr = mapArr2;
                            strArrSplit3 = strReplaceAll.split(",", -1);
                            fVarArr = new f[strArrSplit3.length];
                            i14 = 0;
                            while (i14 < strArrSplit3.length) {
                                String[] strArrSplit7 = strArrSplit3[i14].split(W0.f24417c, i13);
                                fVarArr[i14] = new f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]), null);
                                i14++;
                                i13 = -1;
                            }
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.e(fVarArr, this.f9294h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (z12) {
                                Log.d(str5, "Data format isn't one of expected formats: " + i28);
                            }
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            break;
                        case 9:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            strArrSplit4 = strReplaceAll.split(",", -1);
                            length = strArrSplit4.length;
                            iArr3 = new int[length];
                            for (i15 = 0; i15 < strArrSplit4.length; i15++) {
                                iArr3[i15] = Integer.parseInt(strArrSplit4[i15]);
                            }
                            HashMap<String, d> map = mapArr[i26];
                            ByteOrder byteOrder = this.f9294h;
                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                            byteBufferWrap.order(byteOrder);
                            for (i16 = 0; i16 < length; i16++) {
                                byteBufferWrap.putInt(iArr3[i16]);
                            }
                            map.put(str3, new d(9, length, byteBufferWrap.array()));
                            i10 = 1;
                            z11 = false;
                            break;
                        case 10:
                            z10 = z12;
                            str4 = str5;
                            strArrSplit5 = strReplaceAll.split(",", -1);
                            length2 = strArrSplit5.length;
                            fVarArr2 = new f[length2];
                            i17 = 0;
                            while (i17 < strArrSplit5.length) {
                                String[] strArrSplit8 = strArrSplit5[i17].split(W0.f24417c, i27);
                                fVarArr2[i17] = new f((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[1]), null);
                                i17++;
                                mapArr2 = mapArr2;
                                i27 = -1;
                            }
                            mapArr = mapArr2;
                            HashMap<String, d> map2 = mapArr[i26];
                            ByteOrder byteOrder2 = this.f9294h;
                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                            byteBufferWrap2.order(byteOrder2);
                            for (i18 = 0; i18 < length2; i18++) {
                                f fVar = fVarArr2[i18];
                                byteBufferWrap2.putInt((int) fVar.f9325a);
                                byteBufferWrap2.putInt((int) fVar.f9326b);
                            }
                            map2.put(str3, new d(10, length2, byteBufferWrap2.array()));
                            i10 = 1;
                            z11 = false;
                            break;
                        case 12:
                            strArrSplit6 = strReplaceAll.split(",", -1);
                            length3 = strArrSplit6.length;
                            dArr = new double[length3];
                            for (i19 = 0; i19 < strArrSplit6.length; i19++) {
                                dArr[i19] = Double.parseDouble(strArrSplit6[i19]);
                            }
                            HashMap<String, d> map3 = mapArr2[i26];
                            ByteOrder byteOrder3 = this.f9294h;
                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[i23] * length3]);
                            byteBufferWrap3.order(byteOrder3);
                            i20 = 0;
                            while (i20 < length3) {
                                byteBufferWrap3.putDouble(dArr[i20]);
                                i20++;
                                str5 = str5;
                                z12 = z12;
                            }
                            z10 = z12;
                            str4 = str5;
                            map3.put(str3, new d(i23, length3, byteBufferWrap3.array()));
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            break;
                    }
                } else {
                    iArr = f9267U;
                    switch (i28) {
                        case 1:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.b(strReplaceAll));
                            break;
                        case 3:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            strArrSplit = strReplaceAll.split(",", -1);
                            iArr2 = new int[strArrSplit.length];
                            while (i11 < strArrSplit.length) {
                                iArr2[i11] = Integer.parseInt(strArrSplit[i11]);
                            }
                            mapArr[i26].put(str3, d.g(iArr2, this.f9294h));
                            break;
                        case 4:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            strArrSplit2 = strReplaceAll.split(",", -1);
                            jArr = new long[strArrSplit2.length];
                            while (i12 < strArrSplit2.length) {
                                jArr[i12] = Long.parseLong(strArrSplit2[i12]);
                            }
                            mapArr[i26].put(str3, d.d(jArr, this.f9294h));
                            break;
                        case 5:
                            z10 = z12;
                            str4 = str5;
                            i13 = -1;
                            mapArr = mapArr2;
                            strArrSplit3 = strReplaceAll.split(",", -1);
                            fVarArr = new f[strArrSplit3.length];
                            i14 = 0;
                            while (i14 < strArrSplit3.length) {
                                String[] strArrSplit9 = strArrSplit3[i14].split(W0.f24417c, i13);
                                fVarArr[i14] = new f((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]), null);
                                i14++;
                                i13 = -1;
                            }
                            i10 = 1;
                            z11 = false;
                            mapArr[i26].put(str3, d.e(fVarArr, this.f9294h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (z12) {
                                Log.d(str5, "Data format isn't one of expected formats: " + i28);
                            }
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            break;
                        case 9:
                            z10 = z12;
                            str4 = str5;
                            mapArr = mapArr2;
                            strArrSplit4 = strReplaceAll.split(",", -1);
                            length = strArrSplit4.length;
                            iArr3 = new int[length];
                            while (i15 < strArrSplit4.length) {
                                iArr3[i15] = Integer.parseInt(strArrSplit4[i15]);
                            }
                            HashMap<String, d> map4 = mapArr[i26];
                            ByteOrder byteOrder4 = this.f9294h;
                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                            byteBufferWrap.order(byteOrder4);
                            while (i16 < length) {
                                byteBufferWrap.putInt(iArr3[i16]);
                            }
                            map4.put(str3, new d(9, length, byteBufferWrap.array()));
                            i10 = 1;
                            z11 = false;
                            break;
                        case 10:
                            z10 = z12;
                            str4 = str5;
                            strArrSplit5 = strReplaceAll.split(",", -1);
                            length2 = strArrSplit5.length;
                            fVarArr2 = new f[length2];
                            i17 = 0;
                            while (i17 < strArrSplit5.length) {
                                String[] strArrSplit10 = strArrSplit5[i17].split(W0.f24417c, i27);
                                fVarArr2[i17] = new f((long) Double.parseDouble(strArrSplit10[0]), (long) Double.parseDouble(strArrSplit10[1]), null);
                                i17++;
                                mapArr2 = mapArr2;
                                i27 = -1;
                            }
                            mapArr = mapArr2;
                            HashMap<String, d> map5 = mapArr[i26];
                            ByteOrder byteOrder5 = this.f9294h;
                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                            byteBufferWrap2.order(byteOrder5);
                            while (i18 < length2) {
                                f fVar2 = fVarArr2[i18];
                                byteBufferWrap2.putInt((int) fVar2.f9325a);
                                byteBufferWrap2.putInt((int) fVar2.f9326b);
                            }
                            map5.put(str3, new d(10, length2, byteBufferWrap2.array()));
                            i10 = 1;
                            z11 = false;
                            break;
                        case 12:
                            strArrSplit6 = strReplaceAll.split(",", -1);
                            length3 = strArrSplit6.length;
                            dArr = new double[length3];
                            while (i19 < strArrSplit6.length) {
                                dArr[i19] = Double.parseDouble(strArrSplit6[i19]);
                            }
                            HashMap<String, d> map6 = mapArr2[i26];
                            ByteOrder byteOrder6 = this.f9294h;
                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[i23] * length3]);
                            byteBufferWrap3.order(byteOrder6);
                            i20 = 0;
                            while (i20 < length3) {
                                byteBufferWrap3.putDouble(dArr[i20]);
                                i20++;
                                str5 = str5;
                                z12 = z12;
                            }
                            z10 = z12;
                            str4 = str5;
                            map6.put(str3, new d(i23, length3, byteBufferWrap3.array()));
                            mapArr = mapArr2;
                            i10 = 1;
                            z11 = false;
                            break;
                    }
                }
            } else {
                mapArr2[i26].remove(str3);
                z10 = z12;
                i10 = i22;
                mapArr = mapArr2;
                z11 = z13;
                str4 = str5;
            }
            i26++;
            i22 = i10;
            str5 = str4;
            z13 = z11;
            z12 = z10;
            mapArr2 = mapArr;
            i21 = 2;
            i23 = 12;
            i24 = 4;
        }
    }

    public final void H(b bVar) throws Throwable {
        String str;
        d dVar;
        int i10;
        HashMap<String, d> map = this.f9292f[4];
        d dVar2 = map.get("Compression");
        if (dVar2 == null) {
            this.f9301o = 6;
            r(bVar, map);
            return;
        }
        int i11 = dVar2.i(this.f9294h);
        this.f9301o = i11;
        int i12 = 1;
        if (i11 != 1) {
            if (i11 == 6) {
                r(bVar, map);
                return;
            } else if (i11 != 7) {
                return;
            }
        }
        d dVar3 = map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (dVar3 != null) {
            int[] iArr = (int[]) dVar3.k(this.f9294h);
            int[] iArr2 = f9285y;
            if (Arrays.equals(iArr2, iArr) || (this.f9290d == 3 && (dVar = map.get("PhotometricInterpretation")) != null && (((i10 = dVar.i(this.f9294h)) == 1 && Arrays.equals(iArr, f9286z)) || (i10 == 6 && Arrays.equals(iArr, iArr2))))) {
                d dVar4 = map.get("StripOffsets");
                d dVar5 = map.get("StripByteCounts");
                if (dVar4 == null || dVar5 == null) {
                    return;
                }
                long[] jArrC = X0.b.c(dVar4.k(this.f9294h));
                long[] jArrC2 = X0.b.c(dVar5.k(this.f9294h));
                if (jArrC == null || jArrC.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrC2 == null || jArrC2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrC.length != jArrC2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j10 = 0;
                for (long j11 : jArrC2) {
                    j10 += j11;
                }
                int i13 = (int) j10;
                byte[] bArr = new byte[i13];
                this.f9297k = true;
                this.f9296j = true;
                this.f9295i = true;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i14 < jArrC.length) {
                    int i17 = (int) jArrC[i14];
                    int i18 = (int) jArrC2[i14];
                    if (i14 < jArrC.length - i12) {
                        str = str2;
                        if (i17 + i18 != jArrC[i14 + 1]) {
                            this.f9297k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i19 = i17 - i15;
                    if (i19 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i19);
                        int i20 = i15 + i19;
                        byte[] bArr2 = new byte[i18];
                        try {
                            bVar.readFully(bArr2);
                            i15 = i20 + i18;
                            System.arraycopy(bArr2, 0, bArr, i16, i18);
                            i16 += i18;
                            i14++;
                            str2 = str3;
                            i12 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i18 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i19 + " bytes.");
                        return;
                    }
                }
                this.f9300n = bArr;
                if (this.f9297k) {
                    this.f9298l = (int) jArrC[0];
                    this.f9299m = i13;
                    return;
                }
                return;
            }
        }
        if (f9282v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void I(int i10, int i11) throws Throwable {
        HashMap<String, d>[] mapArr = this.f9292f;
        boolean zIsEmpty = mapArr[i10].isEmpty();
        boolean z10 = f9282v;
        if (zIsEmpty || mapArr[i11].isEmpty()) {
            if (z10) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = mapArr[i10].get("ImageLength");
        d dVar2 = mapArr[i10].get("ImageWidth");
        d dVar3 = mapArr[i11].get("ImageLength");
        d dVar4 = mapArr[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (z10) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (z10) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i12 = dVar.i(this.f9294h);
        int i13 = dVar2.i(this.f9294h);
        int i14 = dVar3.i(this.f9294h);
        int i15 = dVar4.i(this.f9294h);
        if (i12 >= i14 || i13 >= i15) {
            return;
        }
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    public final void J(g gVar, int i10) throws Throwable {
        d dVarF;
        d dVarF2;
        HashMap<String, d>[] mapArr = this.f9292f;
        d dVar = mapArr[i10].get("DefaultCropSize");
        d dVar2 = mapArr[i10].get("SensorTopBorder");
        d dVar3 = mapArr[i10].get("SensorLeftBorder");
        d dVar4 = mapArr[i10].get("SensorBottomBorder");
        d dVar5 = mapArr[i10].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f9317a == 5) {
                f[] fVarArr = (f[]) dVar.k(this.f9294h);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                } else {
                    dVarF = d.e(new f[]{fVarArr[0]}, this.f9294h);
                    dVarF2 = d.e(new f[]{fVarArr[1]}, this.f9294h);
                }
            } else {
                int[] iArr = (int[]) dVar.k(this.f9294h);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVarF = d.f(iArr[0], this.f9294h);
                dVarF2 = d.f(iArr[1], this.f9294h);
            }
            mapArr[i10].put("ImageWidth", dVarF);
            mapArr[i10].put("ImageLength", dVarF2);
            return;
        }
        if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int i11 = dVar2.i(this.f9294h);
            int i12 = dVar4.i(this.f9294h);
            int i13 = dVar5.i(this.f9294h);
            int i14 = dVar3.i(this.f9294h);
            if (i12 <= i11 || i13 <= i14) {
                return;
            }
            d dVarF3 = d.f(i12 - i11, this.f9294h);
            d dVarF4 = d.f(i13 - i14, this.f9294h);
            mapArr[i10].put("ImageLength", dVarF3);
            mapArr[i10].put("ImageWidth", dVarF4);
            return;
        }
        d dVar6 = mapArr[i10].get("ImageLength");
        d dVar7 = mapArr[i10].get("ImageWidth");
        if (dVar6 == null || dVar7 == null) {
            d dVar8 = mapArr[i10].get("JPEGInterchangeFormat");
            d dVar9 = mapArr[i10].get("JPEGInterchangeFormatLength");
            if (dVar8 == null || dVar9 == null) {
                return;
            }
            int i15 = dVar8.i(this.f9294h);
            int i16 = dVar8.i(this.f9294h);
            gVar.b(i15);
            byte[] bArr = new byte[i16];
            gVar.readFully(bArr);
            g(new b(bArr), i15, i10);
        }
    }

    public final void K() throws Throwable {
        I(0, 5);
        I(0, 4);
        I(5, 4);
        HashMap<String, d>[] mapArr = this.f9292f;
        d dVar = mapArr[1].get("PixelXDimension");
        d dVar2 = mapArr[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            mapArr[0].put("ImageWidth", dVar);
            mapArr[0].put("ImageLength", dVar2);
        }
        if (mapArr[4].isEmpty() && u(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!u(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        C(0, "ThumbnailOrientation", "Orientation");
        C(0, "ThumbnailImageLength", "ImageLength");
        C(0, "ThumbnailImageWidth", "ImageWidth");
        C(5, "ThumbnailOrientation", "Orientation");
        C(5, "ThumbnailImageLength", "ImageLength");
        C(5, "ThumbnailImageWidth", "ImageWidth");
        C(4, "Orientation", "ThumbnailOrientation");
        C(4, "ImageLength", "ThumbnailImageLength");
        C(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final int L(c cVar) throws IOException {
        HashMap<String, d>[] mapArr;
        int[] iArr;
        int i10;
        e[][] eVarArr = f9270X;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        e[] eVarArr2 = f9271Y;
        for (e eVar : eVarArr2) {
            B(eVar.f9322b);
        }
        if (this.f9295i) {
            if (this.f9296j) {
                B("StripOffsets");
                B("StripByteCounts");
            } else {
                B("JPEGInterchangeFormat");
                B("JPEGInterchangeFormatLength");
            }
        }
        int i11 = 0;
        while (true) {
            int length = eVarArr.length;
            mapArr = this.f9292f;
            if (i11 >= length) {
                break;
            }
            Iterator<Map.Entry<String, d>> it = mapArr[i11].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
            i11++;
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].f9322b, d.c(0L, this.f9294h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].f9322b, d.c(0L, this.f9294h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].f9322b, d.c(0L, this.f9294h));
        }
        int i12 = 4;
        if (this.f9295i) {
            if (this.f9296j) {
                mapArr[4].put("StripOffsets", d.f(0, this.f9294h));
                mapArr[4].put("StripByteCounts", d.f(this.f9299m, this.f9294h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.c(0L, this.f9294h));
                mapArr[4].put("JPEGInterchangeFormatLength", d.c(this.f9299m, this.f9294h));
            }
        }
        int i13 = 0;
        while (true) {
            int length2 = eVarArr.length;
            iArr = f9267U;
            if (i13 >= length2) {
                break;
            }
            Iterator<Map.Entry<String, d>> it2 = mapArr[i13].entrySet().iterator();
            int i14 = 0;
            while (it2.hasNext()) {
                d value = it2.next().getValue();
                value.getClass();
                int i15 = iArr[value.f9317a] * value.f9318b;
                if (i15 > 4) {
                    i14 += i15;
                }
            }
            iArr3[i13] = iArr3[i13] + i14;
            i13++;
        }
        int size = 8;
        for (int i16 = 0; i16 < eVarArr.length; i16++) {
            if (!mapArr[i16].isEmpty()) {
                iArr2[i16] = size;
                size = (mapArr[i16].size() * 12) + 6 + iArr3[i16] + size;
            }
        }
        if (this.f9295i) {
            if (this.f9296j) {
                mapArr[4].put("StripOffsets", d.f(size, this.f9294h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.c(size, this.f9294h));
            }
            this.f9298l = size;
            size += this.f9299m;
        }
        if (this.f9290d == 4) {
            size += 8;
        }
        if (f9282v) {
            for (int i17 = 0; i17 < eVarArr.length; i17++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i17), Integer.valueOf(iArr2[i17]), Integer.valueOf(mapArr[i17].size()), Integer.valueOf(iArr3[i17]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].f9322b, d.c(iArr2[1], this.f9294h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].f9322b, d.c(iArr2[2], this.f9294h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].f9322b, d.c(iArr2[3], this.f9294h));
        }
        int i18 = this.f9290d;
        if (i18 == 4) {
            if (size > 65535) {
                throw new IllegalStateException(i.h("Size of exif data (", size, " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            cVar.j(size);
            cVar.write(f9277e0);
        } else if (i18 == 13) {
            cVar.b(size);
            cVar.b(1700284774);
        } else if (i18 == 14) {
            cVar.write(f9259M);
            cVar.b(size);
        }
        int size2 = cVar.f9315a.size();
        cVar.c(this.f9294h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.f9316b = this.f9294h;
        cVar.j(42);
        cVar.e(8L);
        int i19 = 0;
        while (i19 < eVarArr.length) {
            if (mapArr[i19].isEmpty()) {
                i10 = i12;
            } else {
                cVar.j(mapArr[i19].size());
                int size3 = (mapArr[i19].size() * 12) + iArr2[i19] + 2 + i12;
                for (Map.Entry<String, d> entry : mapArr[i19].entrySet()) {
                    int i20 = f9273a0[i19].get(entry.getKey()).f9321a;
                    d value2 = entry.getValue();
                    value2.getClass();
                    int i21 = value2.f9317a;
                    int i22 = iArr[i21];
                    int i23 = value2.f9318b;
                    int i24 = i22 * i23;
                    cVar.j(i20);
                    cVar.j(i21);
                    cVar.b(i23);
                    if (i24 > 4) {
                        cVar.e(size3);
                        size3 += i24;
                    } else {
                        cVar.write(value2.f9320d);
                        if (i24 < 4) {
                            while (i24 < 4) {
                                cVar.a(0);
                                i24++;
                            }
                        }
                    }
                    i12 = 4;
                }
                int i25 = i12;
                if (i19 != 0 || mapArr[i25].isEmpty()) {
                    cVar.e(0L);
                } else {
                    cVar.e(iArr2[i25]);
                }
                Iterator<Map.Entry<String, d>> it3 = mapArr[i19].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().f9320d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
                i10 = 4;
            }
            i19++;
            i12 = i10;
        }
        if (this.f9295i) {
            cVar.write(o());
        }
        if (this.f9290d == 14 && size % 2 == 1) {
            cVar.a(0);
        }
        cVar.f9316b = ByteOrder.BIG_ENDIAN;
        return size2;
    }

    public final void M(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f9302p = cVar.f9315a.size() + L(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.b((int) crc32.getValue());
    }

    public final void N(c cVar) throws IOException {
        cVar.b(this.f9306t.f9320d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.b(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = f9256J;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f9306t.f9320d);
        crc32.update(this.f9306t.f9320d);
        cVar.b((int) crc32.getValue());
        this.f9307u = true;
    }

    public final void a() {
        String strC = c("DateTimeOriginal");
        HashMap<String, d>[] mapArr = this.f9292f;
        if (strC != null && c("DateTime") == null) {
            mapArr[0].put("DateTime", d.b(strC));
        }
        if (c("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", d.c(0L, this.f9294h));
        }
        if (c("ImageLength") == null) {
            mapArr[0].put("ImageLength", d.c(0L, this.f9294h));
        }
        if (c("Orientation") == null) {
            mapArr[0].put("Orientation", d.c(0L, this.f9294h));
        }
        if (c("LightSource") == null) {
            mapArr[1].put("LightSource", d.c(0L, this.f9294h));
        }
    }

    public final String c(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarE = e(str);
        if (dVarE == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f9274b0.contains(str)) {
                return dVarE.j(this.f9294h);
            }
            try {
                return Double.toString(dVarE.h(this.f9294h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i10 = dVarE.f9317a;
        if (i10 != 5 && i10 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i10);
            return null;
        }
        f[] fVarArr = (f[]) dVarE.k(this.f9294h);
        if (fVarArr == null || fVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f9325a / fVar.f9326b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f9325a / fVar2.f9326b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f9325a / fVar3.f9326b)));
    }

    public final int d(int i10, String str) {
        d dVarE = e(str);
        if (dVarE == null) {
            return i10;
        }
        try {
            return dVarE.i(this.f9294h);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public final d e(String str) {
        d dVar;
        int i10;
        d dVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f9282v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i10 = this.f9290d) != 4 && ((i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) && (dVar2 = this.f9306t) != null)) {
            return dVar2;
        }
        for (int i11 = 0; i11 < f9270X.length; i11++) {
            d dVar3 = this.f9292f[i11].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f9306t) == null) {
            return null;
        }
        return dVar;
    }

    public final void f(g gVar, int i10) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i10 == 15 && i12 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new C0125a(this, gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap<String, d>[] mapArr = this.f9292f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", d.f(Integer.parseInt(strExtractMetadata), this.f9294h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", d.f(Integer.parseInt(strExtractMetadata3), this.f9294h));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    if (i13 == 90) {
                        i11 = 6;
                    } else if (i13 != 180) {
                        i11 = i13 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    mapArr[0].put("Orientation", d.f(i11, this.f9294h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.b(i14);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, f9277e0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    gVar.readFully(bArr2);
                    this.f9302p = i16;
                    z(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i18;
                    gVar.b(j10);
                    byte[] bArr3 = new byte[i19];
                    gVar.readFully(bArr3);
                    this.f9306t = new d(1, i19, j10, bArr3);
                    this.f9307u = true;
                }
                if (f9282v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e10) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151 A[LOOP:0: B:10:0x0033->B:56:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a7. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void g(X0.a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.a.g(X0.a$b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0155  */
    /* JADX WARN: Code duplicated, block: B:121:0x015d A[LOOP:2: B:116:0x0150->B:121:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x0166  */
    /* JADX WARN: Code duplicated, block: B:129:0x016c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0174 A[LOOP:3: B:127:0x0167->B:132:0x0174, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x017d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0187 A[LOOP:4: B:134:0x0178->B:139:0x0187, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0190 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0172 A[EDGE_INSN: B:176:0x0172->B:131:0x0172 BREAK  A[LOOP:3: B:127:0x0167->B:132:0x0174], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0172 A[EDGE_INSN: B:178:0x0172->B:131:0x0172 BREAK  A[LOOP:3: B:127:0x0167->B:132:0x0174], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x012d  */
    /* JADX WARN: Code duplicated, block: B:98:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    public final int h(BufferedInputStream bufferedInputStream) throws Throwable {
        ?? r10;
        b bVar;
        int i10;
        b bVar2;
        b bVar3;
        boolean z10;
        b bVar4;
        b bVar5;
        boolean z11;
        int i11;
        byte[] bArr;
        boolean z12;
        int i12;
        byte[] bArr2;
        int i13;
        byte[] bArr3;
        boolean z13;
        b bVar6;
        short s10;
        long j10;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i14 = 0;
        while (true) {
            byte[] bArr5 = f9247A;
            if (i14 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i14] != bArr5[i14]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i15 = 0; i15 < bytes.length; i15++) {
                    byte b10 = bArr4[i15];
                    ?? r11 = bytes[i15];
                    try {
                        if (b10 != r11) {
                            try {
                                bVar = new b(bArr4);
                                try {
                                    long j11 = bVar.readInt();
                                    byte[] bArr6 = new byte[4];
                                    bVar.readFully(bArr6);
                                    if (Arrays.equals(bArr6, f9248B)) {
                                        if (j11 == 1) {
                                            j11 = bVar.readLong();
                                            j10 = 16;
                                            if (j11 < 16) {
                                            }
                                        } else {
                                            j10 = 8;
                                        }
                                        long j12 = 5000;
                                        if (j11 > j12) {
                                            j11 = j12;
                                        }
                                        long j13 = j11 - j10;
                                        if (j13 >= 8) {
                                            byte[] bArr7 = new byte[4];
                                            long j14 = 0;
                                            boolean z14 = false;
                                            boolean z15 = false;
                                            boolean z16 = false;
                                            while (true) {
                                                if (j14 < j13 / 4) {
                                                    try {
                                                        bVar.readFully(bArr7);
                                                        if (j14 != 1) {
                                                            if (Arrays.equals(bArr7, f9249C)) {
                                                                z14 = true;
                                                            } else if (Arrays.equals(bArr7, f9250D)) {
                                                                z15 = true;
                                                            } else if (Arrays.equals(bArr7, f9251E) || Arrays.equals(bArr7, f9252F)) {
                                                                z16 = true;
                                                            }
                                                            if (z14) {
                                                                if (z15) {
                                                                    bVar.close();
                                                                    i10 = 12;
                                                                } else if (z16) {
                                                                    bVar.close();
                                                                    i10 = 15;
                                                                }
                                                                if (i10 != 0) {
                                                                    return i10;
                                                                }
                                                                try {
                                                                    bVar3 = new b(bArr4);
                                                                    try {
                                                                        ByteOrder byteOrderY = y(bVar3);
                                                                        this.f9294h = byteOrderY;
                                                                        bVar3.f9312c = byteOrderY;
                                                                        s10 = bVar3.readShort();
                                                                        if (s10 != 20306 || s10 == 21330) {
                                                                            z10 = true;
                                                                        } else {
                                                                            z10 = false;
                                                                        }
                                                                        bVar3.close();
                                                                    } catch (Exception unused) {
                                                                        if (bVar3 != null) {
                                                                            bVar3.close();
                                                                        }
                                                                        z10 = false;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        bVar2 = bVar3;
                                                                        if (bVar2 != null) {
                                                                            bVar2.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (Exception unused2) {
                                                                    bVar3 = null;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    bVar2 = null;
                                                                }
                                                                if (z10) {
                                                                    return 7;
                                                                }
                                                                try {
                                                                    bVar6 = new b(bArr4);
                                                                    try {
                                                                        ByteOrder byteOrderY2 = y(bVar6);
                                                                        this.f9294h = byteOrderY2;
                                                                        bVar6.f9312c = byteOrderY2;
                                                                        if (bVar6.readShort() == 85) {
                                                                            z11 = true;
                                                                        } else {
                                                                            z11 = false;
                                                                        }
                                                                        bVar6.close();
                                                                    } catch (Exception unused3) {
                                                                        bVar5 = bVar6;
                                                                        if (bVar5 != null) {
                                                                            bVar5.close();
                                                                        }
                                                                        z11 = false;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        bVar4 = bVar6;
                                                                        if (bVar4 != null) {
                                                                            bVar4.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (Exception unused4) {
                                                                    bVar5 = null;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    bVar4 = null;
                                                                }
                                                                if (z11) {
                                                                    return 10;
                                                                }
                                                                i11 = 0;
                                                                while (true) {
                                                                    bArr = f9255I;
                                                                    if (i11 >= bArr.length) {
                                                                        z12 = true;
                                                                        break;
                                                                    }
                                                                    if (bArr4[i11] != bArr[i11]) {
                                                                        z12 = false;
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                }
                                                                if (z12) {
                                                                    return 13;
                                                                }
                                                                i12 = 0;
                                                                while (true) {
                                                                    bArr2 = f9257K;
                                                                    if (i12 >= bArr2.length) {
                                                                        i13 = 0;
                                                                        while (true) {
                                                                            bArr3 = f9258L;
                                                                            if (i13 >= bArr3.length) {
                                                                                z13 = true;
                                                                                break;
                                                                            }
                                                                            if (bArr4[bArr2.length + i13 + 4] != bArr3[i13]) {
                                                                                break;
                                                                            }
                                                                            i13++;
                                                                        }
                                                                        if (z13) {
                                                                            return 14;
                                                                        }
                                                                        return 0;
                                                                    }
                                                                    if (bArr4[i12] != bArr2[i12]) {
                                                                        break;
                                                                    }
                                                                    i12++;
                                                                }
                                                                z13 = false;
                                                                if (z13) {
                                                                    return 14;
                                                                }
                                                                return 0;
                                                            }
                                                            continue;
                                                        }
                                                        j14++;
                                                    } catch (EOFException unused5) {
                                                        bVar.close();
                                                        i10 = 0;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    if (f9282v) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                    if (bVar != null) {
                                    }
                                    i10 = 0;
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    bVar3 = new b(bArr4);
                                    ByteOrder byteOrderY3 = y(bVar3);
                                    this.f9294h = byteOrderY3;
                                    bVar3.f9312c = byteOrderY3;
                                    s10 = bVar3.readShort();
                                    if (s10 != 20306) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    bVar3.close();
                                    if (z10) {
                                        return 7;
                                    }
                                    bVar6 = new b(bArr4);
                                    ByteOrder byteOrderY4 = y(bVar6);
                                    this.f9294h = byteOrderY4;
                                    bVar6.f9312c = byteOrderY4;
                                    if (bVar6.readShort() == 85) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    bVar6.close();
                                    if (z11) {
                                        return 10;
                                    }
                                    i11 = 0;
                                    while (true) {
                                        bArr = f9255I;
                                        if (i11 >= bArr.length) {
                                            z12 = true;
                                            break;
                                        }
                                        if (bArr4[i11] != bArr[i11]) {
                                            z12 = false;
                                            break;
                                        }
                                        i11++;
                                    }
                                    if (z12) {
                                        return 13;
                                    }
                                    i12 = 0;
                                    while (true) {
                                        bArr2 = f9257K;
                                        if (i12 >= bArr2.length) {
                                            i13 = 0;
                                            while (true) {
                                                bArr3 = f9258L;
                                                if (i13 >= bArr3.length) {
                                                    z13 = true;
                                                    break;
                                                }
                                                if (bArr4[bArr2.length + i13 + 4] != bArr3[i13]) {
                                                    break;
                                                    break;
                                                }
                                                i13++;
                                            }
                                            if (z13) {
                                                return 14;
                                            }
                                            return 0;
                                        }
                                        if (bArr4[i12] != bArr2[i12]) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    }
                                    z13 = false;
                                    if (z13) {
                                        return 14;
                                    }
                                    return 0;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                bVar = null;
                            } catch (Throwable th5) {
                                th = th5;
                                r10 = 0;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                throw th;
                            }
                            bVar.close();
                            i10 = 0;
                            if (i10 != 0) {
                                return i10;
                            }
                            bVar3 = new b(bArr4);
                            ByteOrder byteOrderY5 = y(bVar3);
                            this.f9294h = byteOrderY5;
                            bVar3.f9312c = byteOrderY5;
                            s10 = bVar3.readShort();
                            if (s10 != 20306) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            bVar3.close();
                            if (z10) {
                                return 7;
                            }
                            bVar6 = new b(bArr4);
                            ByteOrder byteOrderY6 = y(bVar6);
                            this.f9294h = byteOrderY6;
                            bVar6.f9312c = byteOrderY6;
                            if (bVar6.readShort() == 85) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            bVar6.close();
                            if (z11) {
                                return 10;
                            }
                            i11 = 0;
                            while (true) {
                                bArr = f9255I;
                                if (i11 >= bArr.length) {
                                    z12 = true;
                                    break;
                                }
                                if (bArr4[i11] != bArr[i11]) {
                                    z12 = false;
                                    break;
                                }
                                i11++;
                            }
                            if (z12) {
                                return 13;
                            }
                            i12 = 0;
                            while (true) {
                                bArr2 = f9257K;
                                if (i12 >= bArr2.length) {
                                    i13 = 0;
                                    while (true) {
                                        bArr3 = f9258L;
                                        if (i13 >= bArr3.length) {
                                            z13 = true;
                                            break;
                                        }
                                        if (bArr4[bArr2.length + i13 + 4] != bArr3[i13]) {
                                            break;
                                            break;
                                        }
                                        i13++;
                                    }
                                    if (z13) {
                                        return 14;
                                    }
                                    return 0;
                                }
                                if (bArr4[i12] != bArr2[i12]) {
                                    break;
                                    break;
                                }
                                i12++;
                            }
                            z13 = false;
                            if (z13) {
                                return 14;
                            }
                            return 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r10 = r11;
                    }
                }
                return 9;
            }
            i14++;
        }
    }

    public final void i(g gVar) throws Throwable {
        int i10;
        int i11;
        l(gVar);
        HashMap<String, d>[] mapArr = this.f9292f;
        d dVar = mapArr[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f9320d);
            gVar2.f9312c = this.f9294h;
            byte[] bArr = f9253G;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.b(0L);
            byte[] bArr3 = f9254H;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.b(12L);
            }
            A(gVar2, 6);
            d dVar2 = mapArr[7].get("PreviewImageStart");
            d dVar3 = mapArr[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", dVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = mapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.k(this.f9294h);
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
                d dVarF = d.f(i14, this.f9294h);
                d dVarF2 = d.f(i15, this.f9294h);
                mapArr[0].put("ImageWidth", dVarF);
                mapArr[0].put("ImageLength", dVarF2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
    public final void j(b bVar) throws Throwable {
        if (f9282v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f9312c = ByteOrder.BIG_ENDIAN;
        int i10 = bVar.f9311b;
        bVar.a(f9255I.length);
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (z10 && z11) {
                break;
            }
            try {
                int i12 = bVar.readInt();
                int i13 = bVar.readInt();
                int i14 = bVar.f9311b;
                int i15 = i14 + i12 + 4;
                int i16 = i14 - i10;
                if (i16 == 16 && i13 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i13 == 1229278788) {
                    break;
                }
                if (i13 == 1700284774 && !z10) {
                    this.f9302p = i16;
                    byte[] bArr = new byte[i12];
                    bVar.readFully(bArr);
                    int i17 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i13 >>> 24);
                    crc32.update(i13 >>> 16);
                    crc32.update(i13 >>> 8);
                    crc32.update(i13);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i17) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i17 + ", calculated CRC value: " + crc32.getValue());
                    }
                    z(i11, bArr);
                    K();
                    H(new b(bArr));
                    z10 = true;
                } else if (i13 != 1767135348 || z11) {
                    z10 = z10;
                } else {
                    byte[] bArr2 = f9256J;
                    if (i12 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i18 = bVar.f9311b - i10;
                            int i19 = i12 - length;
                            byte[] bArr4 = new byte[i19];
                            bVar.readFully(bArr4);
                            this.f9306t = new d(1, i19, i18, bArr4);
                            z10 = z10;
                            z11 = true;
                        } else {
                            z10 = z10;
                        }
                    } else {
                        z10 = z10;
                    }
                }
                bVar.a(i15 - bVar.f9311b);
                i11 = 0;
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt PNG file.", e10);
            }
        }
        this.f9307u = z11;
    }

    public final void k(b bVar) throws Throwable {
        boolean z10 = f9282v;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.a(i10 - bVar.f9311b);
        bVar.readFully(bArr4);
        g(new b(bArr4), i10, 5);
        bVar.a(i12 - bVar.f9311b);
        bVar.f9312c = ByteOrder.BIG_ENDIAN;
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f9269W.f9321a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarF = d.f(s10, this.f9294h);
                d dVarF2 = d.f(s11, this.f9294h);
                HashMap<String, d>[] mapArr = this.f9292f;
                mapArr[0].put("ImageLength", dVarF);
                mapArr[0].put("ImageWidth", dVarF2);
                if (z10) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void l(g gVar) throws Throwable {
        w(gVar);
        A(gVar, 0);
        J(gVar, 0);
        J(gVar, 5);
        J(gVar, 4);
        K();
        if (this.f9290d == 8) {
            HashMap<String, d>[] mapArr = this.f9292f;
            d dVar = mapArr[1].get("MakerNote");
            if (dVar != null) {
                g gVar2 = new g(dVar.f9320d);
                gVar2.f9312c = this.f9294h;
                gVar2.a(6);
                A(gVar2, 9);
                d dVar2 = mapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    mapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void m(g gVar) throws Throwable {
        if (f9282v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        l(gVar);
        HashMap<String, d>[] mapArr = this.f9292f;
        d dVar = mapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            g(new b(dVar.f9320d), (int) dVar.f9319c, 5);
        }
        d dVar2 = mapArr[0].get("ISO");
        d dVar3 = mapArr[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", dVar2);
    }

    public final boolean n(g gVar) throws IOException {
        byte[] bArr = f9277e0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i10 = 0;
        while (true) {
            if (i10 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i11 = gVar.f9310a.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
            if (i11 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i10);
                this.f9302p = bArr.length;
                z(0, bArrCopyOf2);
                return true;
            }
            i10 += i11;
            gVar.f9311b += i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    public final byte[] o() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (!this.f9295i) {
            return null;
        }
        byte[] bArr = this.f9300n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f9289c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        X0.b.b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e11) {
                    e10 = e11;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    X0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    X0.b.b(inputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    throw th;
                }
            } else if (this.f9287a != null) {
                fileInputStream = new FileInputStream(this.f9287a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f9288b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception e12) {
                    e10 = e12;
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    X0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = fileDescriptorDup;
                    X0.b.b(inputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                try {
                    b bVar = new b(fileInputStream);
                    bVar.a(this.f9298l + this.f9302p);
                    byte[] bArr2 = new byte[this.f9299m];
                    bVar.readFully(bArr2);
                    this.f9300n = bArr2;
                    X0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e13) {
                    e10 = e13;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    X0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        X0.b.a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                X0.b.b(inputStream);
                if (fileDescriptor != null) {
                    X0.b.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e14) {
            fileInputStream = null;
            e10 = e14;
            fileDescriptor = null;
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
        }
    }

    public final void p(b bVar) throws Throwable {
        if (f9282v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f9312c = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f9257K.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f9258L;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f9259M, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i11];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f9277e0;
                    if (X0.b.f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i11);
                    }
                    this.f9302p = i12;
                    z(0, bArrCopyOfRange);
                    H(new b(bArrCopyOfRange));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i11);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    public final void r(b bVar, HashMap<String, d> map) throws Throwable {
        d dVar = map.get("JPEGInterchangeFormat");
        d dVar2 = map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int i10 = dVar.i(this.f9294h);
        int i11 = dVar2.i(this.f9294h);
        if (this.f9290d == 7) {
            i10 += this.f9303q;
        }
        if (i10 > 0 && i11 > 0) {
            this.f9295i = true;
            if (this.f9287a == null && this.f9289c == null && this.f9288b == null) {
                byte[] bArr = new byte[i11];
                bVar.a(i10);
                bVar.readFully(bArr);
                this.f9300n = bArr;
            }
            this.f9298l = i10;
            this.f9299m = i11;
        }
        if (f9282v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i10 + ", length: " + i11);
        }
    }

    public final void s(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f9289c = null;
        this.f9287a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (t(fileInputStream2.getFD())) {
                    this.f9288b = fileInputStream2.getFD();
                } else {
                    this.f9288b = null;
                }
                v(fileInputStream2);
                X0.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                X0.b.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean u(HashMap<String, d> map) {
        d dVar = map.get("ImageLength");
        d dVar2 = map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.i(this.f9294h) <= 512 && dVar2.i(this.f9294h) <= 512;
    }

    public final void v(InputStream inputStream) {
        boolean z10 = f9282v;
        for (int i10 = 0; i10 < f9270X.length; i10++) {
            try {
                try {
                    this.f9292f[i10] = new HashMap<>();
                } catch (Throwable th) {
                    a();
                    if (z10) {
                        x();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e10) {
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e10);
                }
                a();
                if (!z10) {
                    return;
                }
            }
        }
        boolean z11 = this.f9291e;
        if (!z11) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f9290d = h(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i11 = this.f9290d;
        if (i11 == 4 || i11 == 9 || i11 == 13 || i11 == 14) {
            b bVar = new b(inputStream);
            int i12 = this.f9290d;
            if (i12 == 4) {
                g(bVar, 0, 0);
            } else if (i12 == 13) {
                j(bVar);
            } else if (i12 == 9) {
                k(bVar);
            } else if (i12 == 14) {
                p(bVar);
            }
        } else {
            g gVar = new g(inputStream);
            if (!z11) {
                int i13 = this.f9290d;
                if (i13 == 12 || i13 == 15) {
                    f(gVar, i13);
                } else if (i13 == 7) {
                    i(gVar);
                } else if (i13 == 10) {
                    m(gVar);
                } else {
                    l(gVar);
                }
            } else if (!n(gVar)) {
                a();
                if (z10) {
                    x();
                    return;
                }
                return;
            }
            gVar.b(this.f9302p);
            H(gVar);
        }
        a();
        if (!z10) {
            return;
        }
        x();
    }

    public final void w(g gVar) throws IOException {
        ByteOrder byteOrderY = y(gVar);
        this.f9294h = byteOrderY;
        gVar.f9312c = byteOrderY;
        int unsignedShort = gVar.readUnsignedShort();
        int i10 = this.f9290d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = gVar.readInt();
        if (i11 < 8) {
            throw new IOException(Dc.a.k(i11, "Invalid first Ifd offset: "));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            gVar.a(i12);
        }
    }

    public final void x() {
        int i10 = 0;
        while (true) {
            HashMap<String, d>[] mapArr = this.f9292f;
            if (i10 >= mapArr.length) {
                return;
            }
            StringBuilder sbK = z.k(i10, "The size of tag group[", "]: ");
            sbK.append(mapArr[i10].size());
            Log.d("ExifInterface", sbK.toString());
            for (Map.Entry<String, d> entry : mapArr[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.j(this.f9294h) + "'");
            }
            i10++;
        }
    }

    public final void z(int i10, byte[] bArr) throws IOException {
        g gVar = new g(bArr);
        w(gVar);
        A(gVar, i10);
    }
}
