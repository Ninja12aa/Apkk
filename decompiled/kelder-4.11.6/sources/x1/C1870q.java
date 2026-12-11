package x1;

import X2.AbstractC0323t;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: x1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1870q implements InterfaceC1858e {

    /* renamed from: b, reason: collision with root package name */
    public static final C1870q f12557b = new C1870q();

    public void a(C1860g nv21Image, long j, R4.l lVar) {
        kotlin.jvm.internal.l.f(nv21Image, "nv21Image");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = (int) nv21Image.f12524c;
        int i6 = (int) nv21Image.f12525d;
        YuvImage yuvImage = new YuvImage(nv21Image.f12523b, 17, i5, i6, null);
        H h6 = nv21Image.f12527f;
        int i7 = h6 != null ? (int) h6.f12437a : 0;
        int i8 = h6 != null ? (int) h6.f12438b : 0;
        if (h6 != null) {
            i5 = (int) h6.f12439c;
        }
        if (h6 != null) {
            i6 = (int) h6.f12440d;
        }
        if (!yuvImage.compressToJpeg(new Rect(i7, i8, i5, i6), (int) j, byteArrayOutputStream)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(new Exception("YuvImage failed to encode jpeg.")), lVar);
        }
        lVar.invoke(new F4.j(new C1860g(EnumC1855b.f12505U, byteArrayOutputStream.toByteArray(), nv21Image.f12524c, nv21Image.f12525d, null, nv21Image.f12527f, nv21Image.f12528g)));
    }

    public void b(C1860g c1860g, R4.l lVar) {
        List list = c1860g.f12526e;
        kotlin.jvm.internal.l.c(list);
        Object obj = list.get(0);
        kotlin.jvm.internal.l.c(obj);
        Y y6 = (Y) obj;
        Object obj2 = list.get(1);
        kotlin.jvm.internal.l.c(obj2);
        Y y7 = (Y) obj2;
        Object obj3 = list.get(2);
        kotlin.jvm.internal.l.c(obj3);
        Y y8 = (Y) obj3;
        ByteBuffer wrap = ByteBuffer.wrap(y6.f12490a);
        ByteBuffer wrap2 = ByteBuffer.wrap(y7.f12490a);
        ByteBuffer wrap3 = ByteBuffer.wrap(y8.f12490a);
        wrap.rewind();
        wrap2.rewind();
        wrap3.rewind();
        int remaining = wrap.remaining();
        int i5 = (int) c1860g.f12524c;
        long j = c1860g.f12525d;
        int i6 = (int) j;
        byte[] bArr = new byte[android.support.v4.media.session.a.f(i5, i6, 2, remaining)];
        long j6 = 0;
        int i7 = 0;
        while (j6 < j) {
            wrap.get(bArr, i7, i5);
            i7 += i5;
            wrap.position(Math.min(remaining, (wrap.position() - i5) + ((int) y6.f12491b)));
            j6++;
            i5 = i5;
            j = j;
        }
        int i8 = i6 / 2;
        int i9 = i5 / 2;
        int i10 = (int) y8.f12491b;
        int i11 = (int) y7.f12491b;
        Long l6 = y8.f12492c;
        kotlin.jvm.internal.l.c(l6);
        int longValue = (int) l6.longValue();
        Long l7 = y7.f12492c;
        kotlin.jvm.internal.l.c(l7);
        int longValue2 = (int) l7.longValue();
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = new byte[i11];
        for (int i12 = 0; i12 < i8; i12++) {
            wrap3.get(bArr2, 0, Math.min(i10, wrap3.remaining()));
            wrap2.get(bArr3, 0, Math.min(i11, wrap2.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                int i16 = i7 + 1;
                bArr[i7] = bArr2[i13];
                i7 += 2;
                bArr[i16] = bArr3[i14];
                i13 += longValue;
                i14 += longValue2;
            }
        }
        lVar.invoke(new F4.j(new C1860g(EnumC1855b.f12506V, bArr, c1860g.f12524c, c1860g.f12525d, null, c1860g.f12527f, c1860g.f12528g)));
    }
}
