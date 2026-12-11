package K0;

import B.AbstractC0020i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f2188a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2189b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2190c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f2191d;

    public c(byte[] bArr, int i5, int i6) {
        this(-1L, bArr, i5, i6);
    }

    public static c a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new c(new byte[]{(byte) (str.charAt(0) - '0')}, 1, 1);
        }
        byte[] bytes = str.getBytes(g.f2226c0);
        return new c(bytes, 1, bytes.length);
    }

    public static c b(String str) {
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(g.f2226c0);
        return new c(bytes, 2, bytes.length);
    }

    public static c c(long j, ByteOrder byteOrder) {
        return d(new long[]{j}, byteOrder);
    }

    public static c d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f2217T[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j : jArr) {
            wrap.putInt((int) j);
        }
        return new c(wrap.array(), 4, jArr.length);
    }

    public static c e(e[] eVarArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f2217T[5] * eVarArr.length]);
        wrap.order(byteOrder);
        for (e eVar : eVarArr) {
            wrap.putInt((int) eVar.f2196a);
            wrap.putInt((int) eVar.f2197b);
        }
        return new c(wrap.array(), 5, eVarArr.length);
    }

    public static c f(int i5, ByteOrder byteOrder) {
        return g(new int[]{i5}, byteOrder);
    }

    public static c g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f2217T[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i5 : iArr) {
            wrap.putShort((short) i5);
        }
        return new c(wrap.array(), 3, iArr.length);
    }

    public final double h(ByteOrder byteOrder) {
        Object k6 = k(byteOrder);
        if (k6 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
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
        if (!(k6 instanceof e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        e[] eVarArr = (e[]) k6;
        if (eVarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        e eVar = eVarArr[0];
        return eVar.f2196a / eVar.f2197b;
    }

    public final int i(ByteOrder byteOrder) {
        Object k6 = k(byteOrder);
        if (k6 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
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
        if (!(k6 instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) k6;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) {
        Object k6 = k(byteOrder);
        if (k6 == null) {
            return null;
        }
        if (k6 instanceof String) {
            return (String) k6;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        if (k6 instanceof long[]) {
            long[] jArr = (long[]) k6;
            while (i5 < jArr.length) {
                sb.append(jArr[i5]);
                i5++;
                if (i5 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (k6 instanceof int[]) {
            int[] iArr = (int[]) k6;
            while (i5 < iArr.length) {
                sb.append(iArr[i5]);
                i5++;
                if (i5 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (k6 instanceof double[]) {
            double[] dArr = (double[]) k6;
            while (i5 < dArr.length) {
                sb.append(dArr[i5]);
                i5++;
                if (i5 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(k6 instanceof e[])) {
            return null;
        }
        e[] eVarArr = (e[]) k6;
        while (i5 < eVarArr.length) {
            sb.append(eVarArr[i5].f2196a);
            sb.append('/');
            sb.append(eVarArr[i5].f2197b);
            i5++;
            if (i5 != eVarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:52), block:B:162:0x0033 */
    /* JADX WARN: Removed duplicated region for block: B:165:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v22, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v23, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r15v24, types: [K0.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v25, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v27, types: [K0.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v28, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable k(java.nio.ByteOrder r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.k(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(g.f2216S[this.f2188a]);
        sb.append(", data length:");
        return AbstractC0020i.k(sb, this.f2191d.length, ")");
    }

    public c(long j, byte[] bArr, int i5, int i6) {
        this.f2188a = i5;
        this.f2189b = i6;
        this.f2190c = j;
        this.f2191d = bArr;
    }
}
