package g0;

import J5.B;
import h0.C0777a;
import h0.C0778b;
import java.nio.ByteBuffer;
import org.apache.tika.utils.StringUtils;

/* renamed from: g0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0748u {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f12087d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f12088a;

    /* renamed from: b, reason: collision with root package name */
    public final B f12089b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f12090c = 0;

    public C0748u(B b9, int i9) {
        this.f12089b = b9;
        this.f12088a = i9;
    }

    public final int a(int i9) {
        C0777a b9 = b();
        int a2 = b9.a(16);
        if (a2 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b9.f6616d;
        int i10 = a2 + b9.f6613a;
        return byteBuffer.getInt((i9 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final C0777a b() {
        ThreadLocal threadLocal = f12087d;
        C0777a c0777a = (C0777a) threadLocal.get();
        if (c0777a == null) {
            c0777a = new C0777a();
            threadLocal.set(c0777a);
        }
        C0778b c0778b = (C0778b) this.f12089b.f3830b;
        int a2 = c0778b.a(6);
        if (a2 != 0) {
            int i9 = a2 + c0778b.f6613a;
            int i10 = (this.f12088a * 4) + ((ByteBuffer) c0778b.f6616d).getInt(i9) + i9 + 4;
            int i11 = ((ByteBuffer) c0778b.f6616d).getInt(i10) + i10;
            ByteBuffer byteBuffer = (ByteBuffer) c0778b.f6616d;
            c0777a.f6616d = byteBuffer;
            if (byteBuffer != null) {
                c0777a.f6613a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                c0777a.f6614b = i12;
                c0777a.f6615c = ((ByteBuffer) c0777a.f6616d).getShort(i12);
                return c0777a;
            }
            c0777a.f6613a = 0;
            c0777a.f6614b = 0;
            c0777a.f6615c = 0;
        }
        return c0777a;
    }

    public final String toString() {
        int i9;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0777a b9 = b();
        int a2 = b9.a(4);
        sb.append(Integer.toHexString(a2 != 0 ? ((ByteBuffer) b9.f6616d).getInt(a2 + b9.f6613a) : 0));
        sb.append(", codepoints:");
        C0777a b10 = b();
        int a4 = b10.a(16);
        if (a4 != 0) {
            int i10 = a4 + b10.f6613a;
            i9 = ((ByteBuffer) b10.f6616d).getInt(((ByteBuffer) b10.f6616d).getInt(i10) + i10);
        } else {
            i9 = 0;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            sb.append(Integer.toHexString(a(i11)));
            sb.append(StringUtils.SPACE);
        }
        return sb.toString();
    }
}
