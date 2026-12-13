package j0;

import B2.v;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.apache.tika.fork.ContentHandlerProxy;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: j0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0851d {

    /* renamed from: a, reason: collision with root package name */
    public final int f13309a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13310b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13311c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f13312d;

    public C0851d(byte[] bArr, int i9, int i10) {
        this(-1L, bArr, i9, i10);
    }

    public static C0851d a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new C0851d(new byte[]{(byte) (str.charAt(0) - '0')}, 1, 1);
        }
        byte[] bytes = str.getBytes(C0855h.d0);
        return new C0851d(bytes, 1, bytes.length);
    }

    public static C0851d b(String str) {
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(C0855h.d0);
        return new C0851d(bytes, 2, bytes.length);
    }

    public static C0851d c(long j9, ByteOrder byteOrder) {
        return d(new long[]{j9}, byteOrder);
    }

    public static C0851d d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C0855h.f13338U[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j9 : jArr) {
            wrap.putInt((int) j9);
        }
        return new C0851d(wrap.array(), 4, jArr.length);
    }

    public static C0851d e(C0853f[] c0853fArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C0855h.f13338U[5] * c0853fArr.length]);
        wrap.order(byteOrder);
        for (C0853f c0853f : c0853fArr) {
            wrap.putInt((int) c0853f.f13317a);
            wrap.putInt((int) c0853f.f13318b);
        }
        return new C0851d(wrap.array(), 5, c0853fArr.length);
    }

    public static C0851d f(int i9, ByteOrder byteOrder) {
        return g(new int[]{i9}, byteOrder);
    }

    public static C0851d g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C0855h.f13338U[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i9 : iArr) {
            wrap.putShort((short) i9);
        }
        return new C0851d(wrap.array(), 3, iArr.length);
    }

    public final double h(ByteOrder byteOrder) {
        Object k2 = k(byteOrder);
        if (k2 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (k2 instanceof String) {
            return Double.parseDouble((String) k2);
        }
        if (k2 instanceof long[]) {
            if (((long[]) k2).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (k2 instanceof int[]) {
            if (((int[]) k2).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (k2 instanceof double[]) {
            double[] dArr = (double[]) k2;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(k2 instanceof C0853f[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C0853f[] c0853fArr = (C0853f[]) k2;
        if (c0853fArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C0853f c0853f = c0853fArr[0];
        return c0853f.f13317a / c0853f.f13318b;
    }

    public final int i(ByteOrder byteOrder) {
        Object k2 = k(byteOrder);
        if (k2 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (k2 instanceof String) {
            return Integer.parseInt((String) k2);
        }
        if (k2 instanceof long[]) {
            long[] jArr = (long[]) k2;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(k2 instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) k2;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) {
        Object k2 = k(byteOrder);
        if (k2 == null) {
            return null;
        }
        if (k2 instanceof String) {
            return (String) k2;
        }
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        if (k2 instanceof long[]) {
            long[] jArr = (long[]) k2;
            while (i9 < jArr.length) {
                sb.append(jArr[i9]);
                i9++;
                if (i9 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (k2 instanceof int[]) {
            int[] iArr = (int[]) k2;
            while (i9 < iArr.length) {
                sb.append(iArr[i9]);
                i9++;
                if (i9 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (k2 instanceof double[]) {
            double[] dArr = (double[]) k2;
            while (i9 < dArr.length) {
                sb.append(dArr[i9]);
                i9++;
                if (i9 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(k2 instanceof C0853f[])) {
            return null;
        }
        C0853f[] c0853fArr = (C0853f[]) k2;
        while (i9 < c0853fArr.length) {
            sb.append(c0853fArr[i9].f13317a);
            sb.append('/');
            sb.append(c0853fArr[i9].f13318b);
            i9++;
            if (i9 != c0853fArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:52), block:B:162:0x0033 */
    /* JADX WARN: Removed duplicated region for block: B:165:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v22, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v23, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r15v24, types: [j0.f[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v25, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v27, types: [j0.f[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v28, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable k(ByteOrder byteOrder) {
        C0849b c0849b;
        InputStream inputStream;
        byte b9;
        String sb;
        int i9 = 0;
        byte[] bArr = this.f13312d;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    c0849b = new C0849b(bArr);
                    try {
                        c0849b.f13304c = byteOrder;
                        int i10 = this.f13309a;
                        int i11 = this.f13310b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b9 = bArr[0]) < 0 || b9 > 1) {
                                    String str = new String(bArr, C0855h.d0);
                                    try {
                                        c0849b.close();
                                        return str;
                                    } catch (IOException e9) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                        return str;
                                    }
                                }
                                String str2 = new String(new char[]{(char) (b9 + 48)});
                                try {
                                    c0849b.close();
                                    return str2;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    return str2;
                                }
                            case 2:
                            case 7:
                                if (i11 >= C0855h.f13339V.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = C0855h.f13339V;
                                        if (i12 >= bArr2.length) {
                                            i9 = bArr2.length;
                                        } else if (bArr[i12] == bArr2[i12]) {
                                            i12++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (i9 < i11) {
                                        byte b10 = bArr[i9];
                                        if (b10 == 0) {
                                            sb = sb2.toString();
                                            c0849b.close();
                                            return sb;
                                        }
                                        if (b10 >= 32) {
                                            sb2.append((char) b10);
                                        } else {
                                            sb2.append('?');
                                        }
                                        i9++;
                                    }
                                    c0849b.close();
                                    return sb;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return sb;
                                }
                                sb = sb2.toString();
                            case 3:
                                ?? r15 = new int[i11];
                                while (i9 < i11) {
                                    r15[i9] = c0849b.readUnsignedShort();
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r15;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                    return r15;
                                }
                            case 4:
                                ?? r152 = new long[i11];
                                while (i9 < i11) {
                                    r152[i9] = c0849b.readInt() & 4294967295L;
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r152;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                    return r152;
                                }
                            case 5:
                                ?? r153 = new C0853f[i11];
                                while (i9 < i11) {
                                    r153[i9] = new C0853f(c0849b.readInt() & 4294967295L, c0849b.readInt() & 4294967295L);
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r153;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                    return r153;
                                }
                            case 8:
                                ?? r154 = new int[i11];
                                while (i9 < i11) {
                                    r154[i9] = c0849b.readShort();
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r154;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                    return r154;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                ?? r155 = new int[i11];
                                while (i9 < i11) {
                                    r155[i9] = c0849b.readInt();
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r155;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                    return r155;
                                }
                            case 10:
                                ?? r156 = new C0853f[i11];
                                while (i9 < i11) {
                                    r156[i9] = new C0853f(c0849b.readInt(), c0849b.readInt());
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r156;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                    return r156;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                ?? r157 = new double[i11];
                                while (i9 < i11) {
                                    r157[i9] = c0849b.readFloat();
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r157;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                    return r157;
                                }
                            case 12:
                                ?? r158 = new double[i11];
                                while (i9 < i11) {
                                    r158[i9] = c0849b.readDouble();
                                    i9++;
                                }
                                try {
                                    c0849b.close();
                                    return r158;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                    return r158;
                                }
                            default:
                                c0849b.close();
                                return null;
                        }
                    } catch (IOException e20) {
                        e = e20;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0849b != null) {
                            c0849b.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e21) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                        }
                    }
                    throw th;
                }
            } catch (IOException e22) {
                e = e22;
                c0849b = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e23) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C0855h.f13337T[this.f13309a]);
        sb.append(", data length:");
        return v.m(sb, this.f13312d.length, ")");
    }

    public C0851d(long j9, byte[] bArr, int i9, int i10) {
        this.f13309a = i9;
        this.f13310b = i10;
        this.f13311c = j9;
        this.f13312d = bArr;
    }
}
