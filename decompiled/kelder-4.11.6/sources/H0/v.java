package H0;

import C0.C0058o;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f1817d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f1818a;

    /* renamed from: b, reason: collision with root package name */
    public final C0058o f1819b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f1820c = 0;

    public v(C0058o c0058o, int i5) {
        this.f1819b = c0058o;
        this.f1818a = i5;
    }

    public final int a(int i5) {
        I0.a b2 = b();
        int a3 = b2.a(16);
        if (a3 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b2.f2035V;
        int i6 = a3 + b2.f2032S;
        return byteBuffer.getInt((i5 * 4) + byteBuffer.getInt(i6) + i6 + 4);
    }

    public final I0.a b() {
        ThreadLocal threadLocal = f1817d;
        I0.a aVar = (I0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new I0.a();
            threadLocal.set(aVar);
        }
        I0.b bVar = (I0.b) this.f1819b.f700S;
        int a3 = bVar.a(6);
        if (a3 != 0) {
            int i5 = a3 + bVar.f2032S;
            int i6 = (this.f1818a * 4) + ((ByteBuffer) bVar.f2035V).getInt(i5) + i5 + 4;
            int i7 = ((ByteBuffer) bVar.f2035V).getInt(i6) + i6;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f2035V;
            aVar.f2035V = byteBuffer;
            if (byteBuffer != null) {
                aVar.f2032S = i7;
                int i8 = i7 - byteBuffer.getInt(i7);
                aVar.f2033T = i8;
                aVar.f2034U = ((ByteBuffer) aVar.f2035V).getShort(i8);
                return aVar;
            }
            aVar.f2032S = 0;
            aVar.f2033T = 0;
            aVar.f2034U = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i5;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        I0.a b2 = b();
        int a3 = b2.a(4);
        sb.append(Integer.toHexString(a3 != 0 ? ((ByteBuffer) b2.f2035V).getInt(a3 + b2.f2032S) : 0));
        sb.append(", codepoints:");
        I0.a b4 = b();
        int a6 = b4.a(16);
        if (a6 != 0) {
            int i6 = a6 + b4.f2032S;
            i5 = ((ByteBuffer) b4.f2035V).getInt(((ByteBuffer) b4.f2035V).getInt(i6) + i6);
        } else {
            i5 = 0;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            sb.append(Integer.toHexString(a(i7)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
