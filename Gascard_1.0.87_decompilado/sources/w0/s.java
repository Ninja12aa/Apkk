package w0;

import O3.y;
import java.nio.ByteBuffer;
import n0.AbstractC1470q;
import x0.C1882a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f13912d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f13913a;

    /* renamed from: b, reason: collision with root package name */
    public final y f13914b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f13915c = 0;

    public s(y yVar, int i6) {
        this.f13914b = yVar;
        this.f13913a = i6;
    }

    public final int a(int i6) {
        C1882a b6 = b();
        int a6 = b6.a(16);
        if (a6 != 0) {
            ByteBuffer byteBuffer = (ByteBuffer) b6.f12100Q;
            int i7 = a6 + b6.f12097H;
            return byteBuffer.getInt((i6 * 4) + byteBuffer.getInt(i7) + i7 + 4);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [n0.q, java.lang.Object] */
    public final C1882a b() {
        ThreadLocal threadLocal = f13912d;
        C1882a c1882a = (C1882a) threadLocal.get();
        C1882a c1882a2 = c1882a;
        if (c1882a == null) {
            ?? abstractC1470q = new AbstractC1470q();
            threadLocal.set(abstractC1470q);
            c1882a2 = abstractC1470q;
        }
        x0.b bVar = (x0.b) this.f13914b.f3284H;
        int a6 = bVar.a(6);
        if (a6 != 0) {
            int i6 = a6 + bVar.f12097H;
            int i7 = (this.f13913a * 4) + ((ByteBuffer) bVar.f12100Q).getInt(i6) + i6 + 4;
            int i8 = ((ByteBuffer) bVar.f12100Q).getInt(i7) + i7;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f12100Q;
            c1882a2.f12100Q = byteBuffer;
            if (byteBuffer != null) {
                c1882a2.f12097H = i8;
                int i9 = i8 - byteBuffer.getInt(i8);
                c1882a2.f12098L = i9;
                c1882a2.f12099M = ((ByteBuffer) c1882a2.f12100Q).getShort(i9);
                return c1882a2;
            }
            c1882a2.f12097H = 0;
            c1882a2.f12098L = 0;
            c1882a2.f12099M = 0;
        }
        return c1882a2;
    }

    public final String toString() {
        int i6;
        int i7;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C1882a b6 = b();
        int a6 = b6.a(4);
        if (a6 != 0) {
            i6 = ((ByteBuffer) b6.f12100Q).getInt(a6 + b6.f12097H);
        } else {
            i6 = 0;
        }
        sb.append(Integer.toHexString(i6));
        sb.append(", codepoints:");
        C1882a b7 = b();
        int a7 = b7.a(16);
        if (a7 != 0) {
            int i8 = a7 + b7.f12097H;
            i7 = ((ByteBuffer) b7.f12100Q).getInt(((ByteBuffer) b7.f12100Q).getInt(i8) + i8);
        } else {
            i7 = 0;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            sb.append(Integer.toHexString(a(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
