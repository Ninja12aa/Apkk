package z0;

import java.util.ArrayList;
import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import u7.AbstractC1330t;
import v0.InterfaceC1339B;
import w0.AbstractC1404c;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1550a implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final String f17900a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f17901b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17902c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17903d;

    public C1550a(String str, byte[] bArr, int i9, int i10) {
        boolean z8;
        byte b9;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                AbstractC1506a.c(i10 == 23 && bArr.length == 4);
                break;
            case "auxiliary.tracks.interleaved":
                if (i10 != 75 || bArr.length != 1 || ((b9 = bArr[0]) != 0 && b9 != 1)) {
                    z8 = false;
                }
                AbstractC1506a.c(z8);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                AbstractC1506a.c(i10 == 78 && bArr.length == 8);
                break;
            case "auxiliary.tracks.map":
                AbstractC1506a.c(i10 == 0);
                break;
        }
        this.f17900a = str;
        this.f17901b = bArr;
        this.f17902c = i9;
        this.f17903d = i10;
    }

    public final ArrayList d() {
        AbstractC1506a.h("Metadata is not an auxiliary tracks map", this.f17900a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f17901b;
        byte b9 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < b9; i9++) {
            arrayList.add(Integer.valueOf(bArr[i9 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1550a.class == obj.getClass()) {
            C1550a c1550a = (C1550a) obj;
            if (this.f17900a.equals(c1550a.f17900a) && Arrays.equals(this.f17901b, c1550a.f17901b) && this.f17902c == c1550a.f17902c && this.f17903d == c1550a.f17903d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f17901b) + AbstractC1330t.a(527, 31, this.f17900a)) * 31) + this.f17902c) * 31) + this.f17903d;
    }

    public final String toString() {
        String sb;
        String str = this.f17900a;
        byte[] bArr = this.f17901b;
        int i9 = this.f17903d;
        if (i9 == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d4 = d();
                StringBuilder b9 = B.j.b("track types = ");
                new p5.e(String.valueOf(','), 2).a(b9, d4.iterator());
                sb = b9.toString();
            }
            sb = AbstractC1527v.X(bArr);
        } else if (i9 == 1) {
            sb = AbstractC1527v.o(bArr);
        } else if (i9 == 23) {
            boolean z8 = bArr.length >= 4;
            int length = bArr.length;
            if (!z8) {
                throw new IllegalArgumentException(AbstractC1404c.r("array too small: %s < %s", Integer.valueOf(length), 4));
            }
            sb = String.valueOf(Float.intBitsToFloat(D3.c.D(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i9 == 67) {
            boolean z9 = bArr.length >= 4;
            int length2 = bArr.length;
            if (!z9) {
                throw new IllegalArgumentException(AbstractC1404c.r("array too small: %s < %s", Integer.valueOf(length2), 4));
            }
            sb = String.valueOf(D3.c.D(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i9 != 75) {
            if (i9 == 78) {
                sb = String.valueOf(new C1521p(bArr).C());
            }
            sb = AbstractC1527v.X(bArr);
        } else {
            sb = String.valueOf(bArr[0] & ForkServer.ERROR);
        }
        return AbstractC1330t.e("mdta: key=", str, ", value=", sb);
    }
}
