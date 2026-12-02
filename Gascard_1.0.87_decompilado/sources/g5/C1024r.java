package g5;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1024r implements InterfaceC1018l {

    /* renamed from: a, reason: collision with root package name */
    public static final C1024r f7647a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f7648b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f7649c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, g5.r] */
    static {
        boolean z3;
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            z3 = true;
        } else {
            z3 = false;
        }
        f7648b = z3;
        f7649c = Charset.forName("UTF8");
    }

    public static void c(int i6, ByteBuffer byteBuffer) {
        int position = byteBuffer.position() % i6;
        if (position != 0) {
            byteBuffer.position((byteBuffer.position() + i6) - position);
        }
    }

    public static int d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i6 = byteBuffer.get() & 255;
            if (i6 < 254) {
                return i6;
            }
            if (i6 == 254) {
                return byteBuffer.getChar();
            }
            return byteBuffer.getInt();
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static void g(C1023q c1023q, int i6) {
        int size = c1023q.size() % i6;
        if (size != 0) {
            for (int i7 = 0; i7 < i6 - size; i7++) {
                c1023q.write(0);
            }
        }
    }

    public static void h(C1023q c1023q, int i6) {
        if (f7648b) {
            c1023q.write(i6);
            c1023q.write(i6 >>> 8);
            c1023q.write(i6 >>> 16);
            c1023q.write(i6 >>> 24);
            return;
        }
        c1023q.write(i6 >>> 24);
        c1023q.write(i6 >>> 16);
        c1023q.write(i6 >>> 8);
        c1023q.write(i6);
    }

    public static void i(C1023q c1023q, long j) {
        if (f7648b) {
            c1023q.write((byte) j);
            c1023q.write((byte) (j >>> 8));
            c1023q.write((byte) (j >>> 16));
            c1023q.write((byte) (j >>> 24));
            c1023q.write((byte) (j >>> 32));
            c1023q.write((byte) (j >>> 40));
            c1023q.write((byte) (j >>> 48));
            c1023q.write((byte) (j >>> 56));
            return;
        }
        c1023q.write((byte) (j >>> 56));
        c1023q.write((byte) (j >>> 48));
        c1023q.write((byte) (j >>> 40));
        c1023q.write((byte) (j >>> 32));
        c1023q.write((byte) (j >>> 24));
        c1023q.write((byte) (j >>> 16));
        c1023q.write((byte) (j >>> 8));
        c1023q.write((byte) j);
    }

    public static void j(C1023q c1023q, int i6) {
        if (i6 < 254) {
            c1023q.write(i6);
            return;
        }
        if (i6 <= 65535) {
            c1023q.write(254);
            if (f7648b) {
                c1023q.write(i6);
                c1023q.write(i6 >>> 8);
                return;
            } else {
                c1023q.write(i6 >>> 8);
                c1023q.write(i6);
                return;
            }
        }
        c1023q.write(255);
        h(c1023q, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, g5.q] */
    @Override // g5.InterfaceC1018l
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    @Override // g5.InterfaceC1018l
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object e5 = e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return e5;
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public final Object e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public Object f(byte b6, ByteBuffer byteBuffer) {
        Charset charset = f7649c;
        int i6 = 0;
        switch (b6) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                byte[] bArr = new byte[d(byteBuffer)];
                byteBuffer.get(bArr);
                return new BigInteger(new String(bArr, charset), 16);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                c(8, byteBuffer);
                return Double.valueOf(byteBuffer.getDouble());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                byte[] bArr2 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr2);
                return new String(bArr2, charset);
            case 8:
                byte[] bArr3 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case 9:
                int d6 = d(byteBuffer);
                int[] iArr = new int[d6];
                c(4, byteBuffer);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((d6 * 4) + byteBuffer.position());
                return iArr;
            case 10:
                int d7 = d(byteBuffer);
                long[] jArr = new long[d7];
                c(8, byteBuffer);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((d7 * 8) + byteBuffer.position());
                return jArr;
            case 11:
                int d8 = d(byteBuffer);
                double[] dArr = new double[d8];
                c(8, byteBuffer);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((d8 * 8) + byteBuffer.position());
                return dArr;
            case 12:
                int d9 = d(byteBuffer);
                ArrayList arrayList = new ArrayList(d9);
                while (i6 < d9) {
                    arrayList.add(e(byteBuffer));
                    i6++;
                }
                return arrayList;
            case 13:
                int d10 = d(byteBuffer);
                HashMap hashMap = new HashMap();
                while (i6 < d10) {
                    hashMap.put(e(byteBuffer), e(byteBuffer));
                    i6++;
                }
                return hashMap;
            case 14:
                int d11 = d(byteBuffer);
                float[] fArr = new float[d11];
                c(4, byteBuffer);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((d11 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
    }

    public void k(C1023q c1023q, Object obj) {
        int i6;
        int i7 = 0;
        if (obj != null && !obj.equals(null)) {
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    i6 = 1;
                } else {
                    i6 = 2;
                }
                c1023q.write(i6);
                return;
            }
            boolean z3 = obj instanceof Number;
            Charset charset = f7649c;
            if (z3) {
                if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Long) {
                        c1023q.write(4);
                        i(c1023q, ((Long) obj).longValue());
                        return;
                    }
                    if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        if (obj instanceof BigInteger) {
                            c1023q.write(5);
                            byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                            j(c1023q, bytes.length);
                            c1023q.write(bytes, 0, bytes.length);
                            return;
                        }
                        throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                    }
                    c1023q.write(6);
                    g(c1023q, 8);
                    i(c1023q, Double.doubleToLongBits(((Number) obj).doubleValue()));
                    return;
                }
                c1023q.write(3);
                h(c1023q, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof CharSequence) {
                c1023q.write(7);
                byte[] bytes2 = obj.toString().getBytes(charset);
                j(c1023q, bytes2.length);
                c1023q.write(bytes2, 0, bytes2.length);
                return;
            }
            if (obj instanceof byte[]) {
                c1023q.write(8);
                byte[] bArr = (byte[]) obj;
                j(c1023q, bArr.length);
                c1023q.write(bArr, 0, bArr.length);
                return;
            }
            if (obj instanceof int[]) {
                c1023q.write(9);
                int[] iArr = (int[]) obj;
                j(c1023q, iArr.length);
                g(c1023q, 4);
                int length = iArr.length;
                while (i7 < length) {
                    h(c1023q, iArr[i7]);
                    i7++;
                }
                return;
            }
            if (obj instanceof long[]) {
                c1023q.write(10);
                long[] jArr = (long[]) obj;
                j(c1023q, jArr.length);
                g(c1023q, 8);
                int length2 = jArr.length;
                while (i7 < length2) {
                    i(c1023q, jArr[i7]);
                    i7++;
                }
                return;
            }
            if (obj instanceof double[]) {
                c1023q.write(11);
                double[] dArr = (double[]) obj;
                j(c1023q, dArr.length);
                g(c1023q, 8);
                int length3 = dArr.length;
                while (i7 < length3) {
                    i(c1023q, Double.doubleToLongBits(dArr[i7]));
                    i7++;
                }
                return;
            }
            if (obj instanceof List) {
                c1023q.write(12);
                List list = (List) obj;
                j(c1023q, list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k(c1023q, it.next());
                }
                return;
            }
            if (obj instanceof Map) {
                c1023q.write(13);
                Map map = (Map) obj;
                j(c1023q, map.size());
                for (Map.Entry entry : map.entrySet()) {
                    k(c1023q, entry.getKey());
                    k(c1023q, entry.getValue());
                }
                return;
            }
            if (obj instanceof float[]) {
                c1023q.write(14);
                float[] fArr = (float[]) obj;
                j(c1023q, fArr.length);
                g(c1023q, 4);
                int length4 = fArr.length;
                while (i7 < length4) {
                    h(c1023q, Float.floatToIntBits(fArr[i7]));
                    i7++;
                }
                return;
            }
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
        }
        c1023q.write(0);
    }
}
