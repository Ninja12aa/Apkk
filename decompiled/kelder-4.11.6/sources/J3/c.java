package J3;

import B.B0;
import B.C0009c0;
import B.C0013e0;
import B.C0015f0;
import B.C0022j;
import B.InterfaceC0021i0;
import B.W;
import C0.C0;
import D.C0111v0;
import D.D;
import D.F0;
import D.S;
import E2.i;
import E2.n;
import F.s;
import F2.C0141q;
import F2.C0142s;
import H.d;
import H.p;
import K0.g;
import O2.f;
import X2.D2;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import android.os.Build;
import android.os.Parcel;
import android.util.Size;
import android.widget.TextView;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.l;
import c0.C0714c;
import com.google.common.util.concurrent.ListenableFuture;
import f5.B;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import k3.C1498k;
import n.AbstractC1609m;
import q.InterfaceC1685a;
import u.C1751C;
import v0.e;

/* loaded from: classes.dex */
public class c implements F0, H.c, l, H.a, i {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2166S;

    /* renamed from: T, reason: collision with root package name */
    public Object f2167T;

    public /* synthetic */ c(int i5, Object obj) {
        this.f2166S = i5;
        this.f2167T = obj;
    }

    public static M.b G(C.b bVar) {
        M.b bVar2 = bVar.f404a;
        InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) bVar2.f2370a;
        Rect rect = bVar2.f2374e;
        try {
            byte[] d4 = D2.d(interfaceC0021i0, rect, bVar.f405b, bVar2.f2375f);
            try {
                F.i iVar = new F.i(new g(new ByteArrayInputStream(d4)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                Matrix matrix = bVar2.f2376g;
                RectF rectF = s.f1472a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                return new M.b(d4, iVar, 256, size, rect2, bVar2.f2375f, matrix2, bVar2.f2377h);
            } catch (IOException e6) {
                throw new C0015f0("Failed to extract Exif from YUV-generated JPEG", e6);
            }
        } catch (L.a e7) {
            throw new C0015f0("Failed to encode the image to JPEG.", e7);
        }
    }

    public static c x(D d4) {
        D h6 = d4.h();
        e.b(h6 instanceof C1751C, "CameraInfo doesn't contain Camera2 implementation.");
        return ((C1751C) h6).f11850c;
    }

    public int A() {
        return ((Image.Plane) this.f2167T).getPixelStride();
    }

    public int B() {
        return ((Image.Plane) this.f2167T).getRowStride();
    }

    public int C(byte[] bArr) {
        int i5;
        byte b2;
        if (((LargeJpegImageQuirk) this.f2167T) == null || !(("Samsung".equalsIgnoreCase(Build.BRAND) && LargeJpegImageQuirk.f5544a.contains(Build.MODEL.toUpperCase(Locale.US))) || LargeJpegImageQuirk.e() || bArr.length > 10000000)) {
            return bArr.length;
        }
        int i6 = 2;
        while (true) {
            if (i6 + 4 > bArr.length || (b2 = bArr[i6]) != -1) {
                break;
            }
            int i7 = i6 + 2;
            int i8 = ((bArr[i7] & 255) << 8) | (bArr[i6 + 3] & 255);
            if (b2 == -1 && bArr[i6 + 1] == -38) {
                while (true) {
                    i5 = i7 + 2;
                    if (i5 <= bArr.length) {
                        if (bArr[i7] == -1 && bArr[i7 + 1] == -39) {
                            break;
                        }
                        i7++;
                    } else {
                        break;
                    }
                }
            } else {
                i6 += i8 + 2;
            }
        }
        i5 = -1;
        return i5 != -1 ? i5 : bArr.length;
    }

    public void D(B0 b02) {
        C0714c c0714c = (C0714c) this.f2167T;
        c0714c.f6411a = b02;
        Iterator it = ((LinkedList) c0714c.f6413c).iterator();
        while (it.hasNext()) {
            ((f) it.next()).b();
        }
        ((LinkedList) c0714c.f6413c).clear();
        c0714c.f6412b = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        r1 = java.util.Arrays.copyOfRange(r3, r2, r0.limit());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (r2 != (-1)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public M.b F(C.b r12, int r13) {
        /*
            r11 = this;
            M.b r12 = r12.f404a
            java.lang.Object r0 = r12.f2370a
            B.i0 r0 = (B.InterfaceC0021i0) r0
            java.lang.Object r1 = r11.f2167T
            J3.c r1 = (J3.c) r1
            java.lang.Object r1 = r1.f2167T
            androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk r1 = (androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk) r1
            r2 = 0
            if (r1 != 0) goto L29
            J3.c[] r0 = r0.e()
            r0 = r0[r2]
            java.nio.ByteBuffer r0 = r0.y()
            int r1 = r0.capacity()
            byte[] r1 = new byte[r1]
            r0.rewind()
            r0.get(r1)
        L27:
            r3 = r1
            goto L84
        L29:
            J3.c[] r0 = r0.e()
            r0 = r0[r2]
            java.nio.ByteBuffer r0 = r0.y()
            int r1 = r0.capacity()
            byte[] r3 = new byte[r1]
            r0.rewind()
            r0.get(r3)
            r4 = 2
            r5 = r4
        L41:
            int r6 = r5 + 4
            r7 = -1
            if (r6 > r1) goto L68
            r6 = r3[r5]
            if (r6 == r7) goto L4b
            goto L68
        L4b:
            if (r6 != r7) goto L56
            int r6 = r5 + 1
            r6 = r3[r6]
            r7 = -38
            if (r6 != r7) goto L56
            goto L7b
        L56:
            int r6 = r5 + 2
            r6 = r3[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            int r7 = r5 + 3
            r7 = r3[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r6 = r6 | r7
            int r6 = r6 + r4
            int r5 = r5 + r6
            goto L41
        L68:
            int r2 = r4 + 1
            if (r2 <= r1) goto L6e
            r2 = r7
            goto L79
        L6e:
            r5 = r3[r4]
            if (r5 != r7) goto L9a
            r5 = r3[r2]
            r6 = -40
            if (r5 != r6) goto L9a
            r2 = r4
        L79:
            if (r2 == r7) goto L84
        L7b:
            int r0 = r0.limit()
            byte[] r1 = java.util.Arrays.copyOfRange(r3, r2, r0)
            goto L27
        L84:
            F.i r4 = r12.f2371b
            java.util.Objects.requireNonNull(r4)
            M.b r2 = new M.b
            android.util.Size r6 = r12.f2373d
            android.graphics.Matrix r9 = r12.f2376g
            D.v r10 = r12.f2377h
            android.graphics.Rect r7 = r12.f2374e
            int r8 = r12.f2375f
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
        L9a:
            r5 = r13
            r4 = r2
            r13 = r5
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: J3.c.F(C.b, int):M.b");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r6.f495a > r2.f495a) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Type inference failed for: r3v4, types: [H0.o] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void H(C0.B0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.f(r6, r0)
        L5:
            java.lang.Object r0 = r5.f2167T
            f5.B r0 = (f5.B) r0
            java.lang.Object r1 = r0.J()
            r2 = r1
            C0.B0 r2 = (C0.B0) r2
            boolean r3 = r2 instanceof C0.s0
            if (r3 == 0) goto L16
            r3 = 1
            goto L1c
        L16:
            C0.C0 r3 = C0.C0.f498b
            boolean r3 = kotlin.jvm.internal.l.a(r2, r3)
        L1c:
            if (r3 == 0) goto L1f
            goto L29
        L1f:
            boolean r3 = r2 instanceof C0.C0046e
            if (r3 == 0) goto L2b
            int r3 = r2.f495a
            int r4 = r6.f495a
            if (r4 <= r3) goto L2f
        L29:
            r2 = r6
            goto L2f
        L2b:
            boolean r3 = r2 instanceof C0.C0047e0
            if (r3 == 0) goto L3e
        L2f:
            H0.o r3 = g5.h.f9848a
            if (r1 != 0) goto L34
            r1 = r3
        L34:
            if (r2 != 0) goto L37
            r2 = r3
        L37:
            boolean r0 = r0.L(r1, r2)
            if (r0 == 0) goto L5
            return
        L3e:
            F4.f r6 = new F4.f
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: J3.c.H(C0.B0):void");
    }

    public void I() {
        C0013e0 c0013e0 = (C0013e0) this.f2167T;
        synchronized (c0013e0.f200p) {
            try {
                Integer num = (Integer) c0013e0.f200p.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != c0013e0.G()) {
                    c0013e0.J();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        return H.l.e(((InterfaceC1685a) this.f2167T).apply(obj));
    }

    public boolean equals(Object obj) {
        switch (this.f2166S) {
            case 7:
                return ((C0022j) this.f2167T).equals(obj);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f2166S) {
            case 7:
                return ((C0022j) this.f2167T).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // D.F0
    public S n() {
        switch (this.f2166S) {
            case 2:
                return (S) this.f2167T;
            default:
                return (C0111v0) this.f2167T;
        }
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        switch (this.f2166S) {
            case 4:
                break;
            case 5:
                break;
            default:
                ((M.i) this.f2167T).run();
                break;
        }
    }

    @Override // H.c
    public void q(Throwable th) {
        switch (this.f2166S) {
            case 4:
                ((InterfaceC0021i0) this.f2167T).close();
                break;
            case 5:
                ((W) this.f2167T).close();
                break;
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(k kVar) {
        switch (this.f2166S) {
            case 17:
                d dVar = (d) this.f2167T;
                e.g(dVar.f1738T == null, "The result can only set once!");
                dVar.f1738T = kVar;
                return "FutureChain[" + dVar + "]";
            default:
                p pVar = (p) this.f2167T;
                e.g(pVar.f1768X == null, "The result can only set once!");
                pVar.f1768X = kVar;
                return "ListFuture[" + this + "]";
        }
    }

    public String toString() {
        switch (this.f2166S) {
            case 7:
                return ((C0022j) this.f2167T).toString();
            case 10:
                return super.toString() + "[Count = " + ((B1.a) this.f2167T).a() + ']';
            default:
                return super.toString();
        }
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        Parcel obtain;
        C1498k c1498k = (C1498k) obj2;
        switch (this.f2166S) {
            case 20:
                H2.b bVar = (H2.b) ((H2.a) obj).n();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(bVar.f2991e);
                R2.c.b(obtain, (C0142s) this.f2167T);
                try {
                    bVar.f2990d.transact(1, obtain, null, 1);
                    obtain.recycle();
                    c1498k.b(null);
                    return;
                } finally {
                }
            default:
                H2.c cVar = (H2.c) ((H2.f) obj).n();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(cVar.f2991e);
                R2.c.b(obtain, (C0141q) this.f2167T);
                try {
                    cVar.f2990d.transact(1, obtain, null, 1);
                    obtain.recycle();
                    c1498k.b(null);
                    return;
                } finally {
                }
        }
    }

    public Object w(Object obj) {
        M.b G5;
        C.b bVar = (C.b) obj;
        M.b bVar2 = bVar.f404a;
        try {
            int i5 = bVar2.f2372c;
            Object obj2 = bVar2.f2370a;
            if (i5 == 35) {
                G5 = G(bVar);
            } else {
                if (i5 != 256 && i5 != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + i5);
                }
                G5 = F(bVar, i5);
            }
            ((InterfaceC0021i0) obj2).close();
            return G5;
        } catch (Throwable th) {
            ((InterfaceC0021i0) bVar2.f2370a).close();
            throw th;
        }
    }

    public ByteBuffer y() {
        return ((Image.Plane) this.f2167T).getBuffer();
    }

    public C0.B0 z() {
        return (C0.B0) ((B) this.f2167T).J();
    }

    public /* synthetic */ c(int i5, boolean z2) {
        this.f2166S = i5;
    }

    public c(n nVar) {
        this.f2166S = 14;
        Objects.requireNonNull(nVar);
        this.f2167T = nVar;
    }

    public c(C0714c c0714c) {
        this.f2166S = 27;
        Objects.requireNonNull(c0714c);
        this.f2167T = c0714c;
    }

    public c(Set set) {
        this.f2166S = 0;
        this.f2167T = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            HashMap hashMap = (HashMap) this.f2167T;
            bVar.getClass();
            hashMap.put(a.class, bVar.f2165a);
        }
    }

    public c(boolean z2) {
        this.f2166S = 16;
        this.f2167T = new AtomicBoolean(z2);
    }

    public c(B.D d4, int i5) {
        this.f2166S = i5;
        switch (i5) {
            case 25:
                this.f2167T = (IncorrectJpegMetadataQuirk) d4.c(IncorrectJpegMetadataQuirk.class);
                break;
            default:
                this.f2167T = new c(d4, 25);
                break;
        }
    }

    public c(Size size, Rect rect, int i5) {
        this.f2166S = 7;
        this.f2167T = new C0022j(size, rect, i5);
    }

    public c(TextView textView) {
        this.f2166S = 23;
        this.f2167T = new J0.g(textView);
    }

    public c(AbstractC1609m abstractC1609m) {
        this.f2166S = 22;
        this.f2167T = new C0009c0(abstractC1609m);
    }

    public c(int i5) {
        this.f2166S = i5;
        switch (i5) {
            case 12:
                this.f2167T = new AtomicInteger(0);
                break;
            case 13:
                this.f2167T = new B(C0.f498b);
                break;
            case 24:
                this.f2167T = (LargeJpegImageQuirk) J.b.f2134a.c(LargeJpegImageQuirk.class);
                break;
            default:
                this.f2167T = new B1.a();
                break;
        }
    }

    private final void E(Throwable th) {
    }
}
