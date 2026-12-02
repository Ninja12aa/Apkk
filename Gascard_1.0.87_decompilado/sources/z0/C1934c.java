package z0;

import B.AbstractC0025m0;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1934c {

    /* renamed from: a, reason: collision with root package name */
    public final int f14155a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14156b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14157c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f14158d;

    public C1934c(byte[] bArr, int i6, int i7) {
        this(-1L, bArr, i6, i7);
    }

    public static C1934c a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(C1938g.f14179O);
        return new C1934c(bytes, 2, bytes.length);
    }

    public static C1934c b(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1938g.f14170F[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j6 : jArr) {
            wrap.putInt((int) j6);
        }
        return new C1934c(wrap.array(), 4, jArr.length);
    }

    public static C1934c c(C1936e[] c1936eArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1938g.f14170F[5] * c1936eArr.length]);
        wrap.order(byteOrder);
        for (C1936e c1936e : c1936eArr) {
            wrap.putInt((int) c1936e.f14163a);
            wrap.putInt((int) c1936e.f14164b);
        }
        return new C1934c(wrap.array(), 5, c1936eArr.length);
    }

    public static C1934c d(int i6, ByteOrder byteOrder) {
        int[] iArr = {i6};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1938g.f14170F[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i7 : iArr) {
            wrap.putShort((short) i7);
        }
        return new C1934c(wrap.array(), 3, iArr.length);
    }

    public final double e(ByteOrder byteOrder) {
        Object h6 = h(byteOrder);
        if (h6 != null) {
            if (h6 instanceof String) {
                return Double.parseDouble((String) h6);
            }
            if (h6 instanceof long[]) {
                if (((long[]) h6).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h6 instanceof int[]) {
                if (((int[]) h6).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h6 instanceof double[]) {
                double[] dArr = (double[]) h6;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h6 instanceof C1936e[]) {
                C1936e[] c1936eArr = (C1936e[]) h6;
                if (c1936eArr.length == 1) {
                    C1936e c1936e = c1936eArr[0];
                    return c1936e.f14163a / c1936e.f14164b;
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }
        throw new NumberFormatException("NULL can't be converted to a double value");
    }

    public final int f(ByteOrder byteOrder) {
        Object h6 = h(byteOrder);
        if (h6 != null) {
            if (h6 instanceof String) {
                return Integer.parseInt((String) h6);
            }
            if (h6 instanceof long[]) {
                long[] jArr = (long[]) h6;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h6 instanceof int[]) {
                int[] iArr = (int[]) h6;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }
        throw new NumberFormatException("NULL can't be converted to a integer value");
    }

    public final String g(ByteOrder byteOrder) {
        Object h6 = h(byteOrder);
        if (h6 != null) {
            if (h6 instanceof String) {
                return (String) h6;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            if (h6 instanceof long[]) {
                long[] jArr = (long[]) h6;
                while (i6 < jArr.length) {
                    sb.append(jArr[i6]);
                    i6++;
                    if (i6 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (h6 instanceof int[]) {
                int[] iArr = (int[]) h6;
                while (i6 < iArr.length) {
                    sb.append(iArr[i6]);
                    i6++;
                    if (i6 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (h6 instanceof double[]) {
                double[] dArr = (double[]) h6;
                while (i6 < dArr.length) {
                    sb.append(dArr[i6]);
                    i6++;
                    if (i6 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (h6 instanceof C1936e[]) {
                C1936e[] c1936eArr = (C1936e[]) h6;
                while (i6 < c1936eArr.length) {
                    sb.append(c1936eArr[i6].f14163a);
                    sb.append('/');
                    sb.append(c1936eArr[i6].f14164b);
                    i6++;
                    if (i6 != c1936eArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:100:0x0032 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v24, types: [long[]] */
    /* JADX WARN: Type inference failed for: r14v25, types: [z0.e[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v27, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v28, types: [z0.e[]] */
    /* JADX WARN: Type inference failed for: r14v29, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v30, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r14v31, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable h(ByteOrder byteOrder) {
        C1933b c1933b;
        InputStream inputStream;
        ?? str;
        byte b6;
        byte[] bArr = this.f14158d;
        InputStream inputStream2 = null;
        try {
            try {
                c1933b = new C1933b(bArr);
                try {
                    c1933b.f14152M = byteOrder;
                    int i6 = this.f14155a;
                    int i7 = 0;
                    int i8 = this.f14156b;
                    switch (i6) {
                        case 1:
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (bArr.length == 1 && (b6 = bArr[0]) >= 0 && b6 <= 1) {
                                String str2 = new String(new char[]{(char) (b6 + 48)});
                                try {
                                    c1933b.close();
                                    return str2;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                    return str2;
                                }
                            }
                            str = new String(bArr, C1938g.f14179O);
                            break;
                            break;
                        case 2:
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (i8 >= C1938g.f14171G.length) {
                                int i9 = 0;
                                while (true) {
                                    byte[] bArr2 = C1938g.f14171G;
                                    if (i9 < bArr2.length) {
                                        if (bArr[i9] == bArr2[i9]) {
                                            i9++;
                                        }
                                    } else {
                                        i7 = bArr2.length;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (i7 < i8) {
                                byte b7 = bArr[i7];
                                if (b7 != 0) {
                                    if (b7 >= 32) {
                                        sb.append((char) b7);
                                    } else {
                                        sb.append('?');
                                    }
                                    i7++;
                                } else {
                                    str = sb.toString();
                                    break;
                                }
                            }
                            str = sb.toString();
                        case 3:
                            str = new int[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readUnsignedShort();
                                i7++;
                            }
                        case 4:
                            str = new long[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readInt() & 4294967295L;
                                i7++;
                            }
                        case 5:
                            str = new C1936e[i8];
                            while (i7 < i8) {
                                str[i7] = new C1936e(c1933b.readInt() & 4294967295L, c1933b.readInt() & 4294967295L);
                                i7++;
                            }
                        case 8:
                            str = new int[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readShort();
                                i7++;
                            }
                        case 9:
                            str = new int[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readInt();
                                i7++;
                            }
                        case 10:
                            str = new C1936e[i8];
                            while (i7 < i8) {
                                str[i7] = new C1936e(c1933b.readInt(), c1933b.readInt());
                                i7++;
                            }
                        case 11:
                            str = new double[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readFloat();
                                i7++;
                            }
                        case 12:
                            str = new double[i8];
                            while (i7 < i8) {
                                str[i7] = c1933b.readDouble();
                                i7++;
                            }
                        default:
                            try {
                                c1933b.close();
                                return null;
                            } catch (IOException e6) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                return null;
                            }
                    }
                    try {
                        c1933b.close();
                        return str;
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                        return str;
                    }
                } catch (IOException e8) {
                    e = e8;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (c1933b != null) {
                        try {
                            c1933b.close();
                        } catch (IOException e9) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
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
                    } catch (IOException e10) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                    }
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            c1933b = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C1938g.f14169E[this.f14155a]);
        sb.append(", data length:");
        return AbstractC0025m0.n(sb, this.f14158d.length, ")");
    }

    public C1934c(long j, byte[] bArr, int i6, int i7) {
        this.f14155a = i6;
        this.f14156b = i7;
        this.f14157c = j;
        this.f14158d = bArr;
    }
}
