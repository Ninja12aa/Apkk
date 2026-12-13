package Z6;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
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
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public class w implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final w f8220a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f8221b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f8222c;

    static {
        f8221b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        f8222c = Charset.forName("UTF8");
    }

    public static void c(int i9, ByteBuffer byteBuffer) {
        int position = byteBuffer.position() % i9;
        if (position != 0) {
            byteBuffer.position((byteBuffer.position() + i9) - position);
        }
    }

    public static int d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int i9 = byteBuffer.get() & ForkServer.ERROR;
        return i9 < 254 ? i9 : i9 == 254 ? byteBuffer.getChar() : byteBuffer.getInt();
    }

    public static void g(ByteArrayOutputStream byteArrayOutputStream, int i9) {
        int size = byteArrayOutputStream.size() % i9;
        if (size != 0) {
            for (int i10 = 0; i10 < i9 - size; i10++) {
                byteArrayOutputStream.write(0);
            }
        }
    }

    public static void h(ByteArrayOutputStream byteArrayOutputStream, int i9) {
        if (f8221b) {
            byteArrayOutputStream.write(i9);
            byteArrayOutputStream.write(i9 >>> 8);
            byteArrayOutputStream.write(i9 >>> 16);
            byteArrayOutputStream.write(i9 >>> 24);
            return;
        }
        byteArrayOutputStream.write(i9 >>> 24);
        byteArrayOutputStream.write(i9 >>> 16);
        byteArrayOutputStream.write(i9 >>> 8);
        byteArrayOutputStream.write(i9);
    }

    public static void i(ByteArrayOutputStream byteArrayOutputStream, long j9) {
        if (f8221b) {
            byteArrayOutputStream.write((byte) j9);
            byteArrayOutputStream.write((byte) (j9 >>> 8));
            byteArrayOutputStream.write((byte) (j9 >>> 16));
            byteArrayOutputStream.write((byte) (j9 >>> 24));
            byteArrayOutputStream.write((byte) (j9 >>> 32));
            byteArrayOutputStream.write((byte) (j9 >>> 40));
            byteArrayOutputStream.write((byte) (j9 >>> 48));
            byteArrayOutputStream.write((byte) (j9 >>> 56));
            return;
        }
        byteArrayOutputStream.write((byte) (j9 >>> 56));
        byteArrayOutputStream.write((byte) (j9 >>> 48));
        byteArrayOutputStream.write((byte) (j9 >>> 40));
        byteArrayOutputStream.write((byte) (j9 >>> 32));
        byteArrayOutputStream.write((byte) (j9 >>> 24));
        byteArrayOutputStream.write((byte) (j9 >>> 16));
        byteArrayOutputStream.write((byte) (j9 >>> 8));
        byteArrayOutputStream.write((byte) j9);
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, int i9) {
        if (i9 < 254) {
            byteArrayOutputStream.write(i9);
            return;
        }
        if (i9 > 65535) {
            byteArrayOutputStream.write(255);
            h(byteArrayOutputStream, i9);
            return;
        }
        byteArrayOutputStream.write(254);
        if (f8221b) {
            byteArrayOutputStream.write(i9);
            byteArrayOutputStream.write(i9 >>> 8);
        } else {
            byteArrayOutputStream.write(i9 >>> 8);
            byteArrayOutputStream.write(i9);
        }
    }

    @Override // Z6.n
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        G7.a aVar = new G7.a();
        k(aVar, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // Z6.n
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object e9 = e(byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return e9;
    }

    public final Object e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public Object f(byte b9, ByteBuffer byteBuffer) {
        Charset charset = f8222c;
        int i9 = 0;
        switch (b9) {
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
            case 6:
                c(8, byteBuffer);
                return Double.valueOf(byteBuffer.getDouble());
            case 7:
                byte[] bArr2 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr2);
                return new String(bArr2, charset);
            case 8:
                byte[] bArr3 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int d4 = d(byteBuffer);
                int[] iArr = new int[d4];
                c(4, byteBuffer);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((d4 * 4) + byteBuffer.position());
                return iArr;
            case 10:
                int d7 = d(byteBuffer);
                long[] jArr = new long[d7];
                c(8, byteBuffer);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((d7 * 8) + byteBuffer.position());
                return jArr;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int d9 = d(byteBuffer);
                double[] dArr = new double[d9];
                c(8, byteBuffer);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((d9 * 8) + byteBuffer.position());
                return dArr;
            case 12:
                int d10 = d(byteBuffer);
                ArrayList arrayList = new ArrayList(d10);
                while (i9 < d10) {
                    arrayList.add(e(byteBuffer));
                    i9++;
                }
                return arrayList;
            case 13:
                int d11 = d(byteBuffer);
                HashMap hashMap = new HashMap();
                while (i9 < d11) {
                    hashMap.put(e(byteBuffer), e(byteBuffer));
                    i9++;
                }
                return hashMap;
            case 14:
                int d12 = d(byteBuffer);
                float[] fArr = new float[d12];
                c(4, byteBuffer);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((d12 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
    }

    public void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        int i9 = 0;
        if (obj == null || obj.equals(null)) {
            byteArrayOutputStream.write(0);
            return;
        }
        if (obj instanceof Boolean) {
            byteArrayOutputStream.write(((Boolean) obj).booleanValue() ? 1 : 2);
            return;
        }
        boolean z8 = obj instanceof Number;
        Charset charset = f8222c;
        if (z8) {
            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                byteArrayOutputStream.write(3);
                h(byteArrayOutputStream, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                byteArrayOutputStream.write(4);
                i(byteArrayOutputStream, ((Long) obj).longValue());
                return;
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                byteArrayOutputStream.write(6);
                g(byteArrayOutputStream, 8);
                i(byteArrayOutputStream, Double.doubleToLongBits(((Number) obj).doubleValue()));
                return;
            } else {
                if (!(obj instanceof BigInteger)) {
                    throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                }
                byteArrayOutputStream.write(5);
                byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                j(byteArrayOutputStream, bytes.length);
                byteArrayOutputStream.write(bytes, 0, bytes.length);
                return;
            }
        }
        if (obj instanceof CharSequence) {
            byteArrayOutputStream.write(7);
            byte[] bytes2 = obj.toString().getBytes(charset);
            j(byteArrayOutputStream, bytes2.length);
            byteArrayOutputStream.write(bytes2, 0, bytes2.length);
            return;
        }
        if (obj instanceof byte[]) {
            byteArrayOutputStream.write(8);
            byte[] bArr = (byte[]) obj;
            j(byteArrayOutputStream, bArr.length);
            byteArrayOutputStream.write(bArr, 0, bArr.length);
            return;
        }
        if (obj instanceof int[]) {
            byteArrayOutputStream.write(9);
            int[] iArr = (int[]) obj;
            j(byteArrayOutputStream, iArr.length);
            g(byteArrayOutputStream, 4);
            int length = iArr.length;
            while (i9 < length) {
                h(byteArrayOutputStream, iArr[i9]);
                i9++;
            }
            return;
        }
        if (obj instanceof long[]) {
            byteArrayOutputStream.write(10);
            long[] jArr = (long[]) obj;
            j(byteArrayOutputStream, jArr.length);
            g(byteArrayOutputStream, 8);
            int length2 = jArr.length;
            while (i9 < length2) {
                i(byteArrayOutputStream, jArr[i9]);
                i9++;
            }
            return;
        }
        if (obj instanceof double[]) {
            byteArrayOutputStream.write(11);
            double[] dArr = (double[]) obj;
            j(byteArrayOutputStream, dArr.length);
            g(byteArrayOutputStream, 8);
            int length3 = dArr.length;
            while (i9 < length3) {
                i(byteArrayOutputStream, Double.doubleToLongBits(dArr[i9]));
                i9++;
            }
            return;
        }
        if (obj instanceof List) {
            byteArrayOutputStream.write(12);
            List list = (List) obj;
            j(byteArrayOutputStream, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k(byteArrayOutputStream, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            byteArrayOutputStream.write(13);
            Map map = (Map) obj;
            j(byteArrayOutputStream, map.size());
            for (Map.Entry entry : map.entrySet()) {
                k(byteArrayOutputStream, entry.getKey());
                k(byteArrayOutputStream, entry.getValue());
            }
            return;
        }
        if (!(obj instanceof float[])) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
        }
        byteArrayOutputStream.write(14);
        float[] fArr = (float[]) obj;
        j(byteArrayOutputStream, fArr.length);
        g(byteArrayOutputStream, 4);
        int length4 = fArr.length;
        while (i9 < length4) {
            h(byteArrayOutputStream, Float.floatToIntBits(fArr[i9]));
            i9++;
        }
    }
}
