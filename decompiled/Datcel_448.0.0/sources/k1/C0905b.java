package k1;

import a1.K;
import j1.C0856a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import l1.C0968a;
import v0.C1340C;
import y0.C1521p;

/* renamed from: k1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0905b extends android.support.v4.media.session.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13666e;

    public static C0968a E(C1521p c1521p) {
        String s5 = c1521p.s();
        s5.getClass();
        String s9 = c1521p.s();
        s9.getClass();
        return new C0968a(s5, s9, c1521p.r(), c1521p.r(), Arrays.copyOfRange(c1521p.f17717a, c1521p.f17718b, c1521p.f17719c));
    }

    @Override // android.support.v4.media.session.b
    public final C1340C j(C0856a c0856a, ByteBuffer byteBuffer) {
        boolean z8 = true;
        switch (this.f13666e) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                K k2 = new K(byteBuffer.array(), byteBuffer.limit());
                int i9 = 12;
                k2.t(12);
                int f9 = (k2.f() + k2.i(12)) - 4;
                k2.t(44);
                k2.u(k2.i(12));
                k2.t(16);
                ArrayList arrayList = new ArrayList();
                while (k2.f() < f9) {
                    k2.t(48);
                    int i10 = k2.i(8);
                    k2.t(4);
                    int f10 = k2.f() + k2.i(i9);
                    String str = null;
                    String str2 = null;
                    while (k2.f() < f10) {
                        int i11 = k2.i(8);
                        int i12 = k2.i(8);
                        boolean z9 = z8;
                        int f11 = k2.f() + i12;
                        if (i11 == 2) {
                            int i13 = k2.i(16);
                            k2.t(8);
                            if (i13 == 3) {
                                while (k2.f() < f11) {
                                    int i14 = k2.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i14];
                                    k2.l(bArr, i14);
                                    String str3 = new String(bArr, charset);
                                    int i15 = k2.i(8);
                                    for (int i16 = 0; i16 < i15; i16++) {
                                        k2.u(k2.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i11 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i12];
                            k2.l(bArr2, i12);
                            str2 = new String(bArr2, charset2);
                        }
                        k2.q(f11 * 8);
                        z8 = z9;
                    }
                    boolean z10 = z8;
                    k2.q(f10 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new C0904a(i10, str.concat(str2)));
                    }
                    z8 = z10;
                    i9 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new C1340C(arrayList);
            default:
                return new C1340C(E(new C1521p(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
