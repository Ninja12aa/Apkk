package g5;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1026t implements InterfaceC1018l {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f7651a = Charset.forName("UTF8");

    /* renamed from: b, reason: collision with root package name */
    public static final C1026t f7652b = new Object();

    public static String c(ByteBuffer byteBuffer) {
        byte[] bArr;
        int i6;
        if (byteBuffer == null) {
            return null;
        }
        int remaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            bArr = byteBuffer.array();
            i6 = byteBuffer.arrayOffset();
        } else {
            bArr = new byte[remaining];
            byteBuffer.get(bArr);
            i6 = 0;
        }
        return new String(bArr, i6, remaining, f7651a);
    }

    public static ByteBuffer d(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(f7651a);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bytes.length);
        allocateDirect.put(bytes);
        return allocateDirect;
    }

    @Override // g5.InterfaceC1018l
    public final /* bridge */ /* synthetic */ ByteBuffer a(Object obj) {
        return d((String) obj);
    }

    @Override // g5.InterfaceC1018l
    public final /* bridge */ /* synthetic */ Object b(ByteBuffer byteBuffer) {
        return c(byteBuffer);
    }
}
