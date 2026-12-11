package B;

import U2.C0184d;
import Y2.A5;
import Y2.C0382b7;
import Y2.C0400d7;
import Y2.C0470l5;
import Y2.C0506p5;
import Y2.EnumC0461k5;
import Y2.EnumC0595z5;
import Y2.S7;
import android.graphics.Bitmap;
import g3.C1353c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public final class G implements S7 {

    /* renamed from: a, reason: collision with root package name */
    public long f94a;

    /* renamed from: b, reason: collision with root package name */
    public Object f95b;

    /* renamed from: c, reason: collision with root package name */
    public Object f96c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f97d;

    public /* synthetic */ G(Q3.a aVar, long j, A5 a52, M3.a aVar2) {
        this.f95b = aVar;
        this.f94a = j;
        this.f96c = a52;
        this.f97d = aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x012b, code lost:
    
        if (r9 != null) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.gms.internal.measurement.C1005y4 a(com.google.android.gms.internal.measurement.C1005y4 r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.G.a(com.google.android.gms.internal.measurement.y4, java.lang.String):com.google.android.gms.internal.measurement.y4");
    }

    @Override // Y2.S7
    public B4.a zza() {
        int limit;
        Q3.a aVar = (Q3.a) this.f95b;
        long j = this.f94a;
        A5 a52 = (A5) this.f96c;
        M3.a aVar2 = (M3.a) this.f97d;
        aVar.getClass();
        Y2.M m6 = new Y2.M();
        C.l lVar = new C.l();
        lVar.f430T = Long.valueOf(j & Long.MAX_VALUE);
        lVar.f431U = a52;
        lVar.f432V = Boolean.valueOf(Q3.a.f2947i);
        Boolean bool = Boolean.TRUE;
        lVar.f429S = bool;
        lVar.f433W = bool;
        m6.f4529S = new C0506p5(lVar);
        Q3.a.j.getClass();
        int i5 = aVar2.f2478f;
        if (i5 == -1) {
            Bitmap bitmap = aVar2.f2473a;
            F2.C.h(bitmap);
            limit = bitmap.getAllocationByteCount();
        } else if (i5 == 17 || i5 == 842094169) {
            ByteBuffer byteBuffer = aVar2.f2474b;
            F2.C.h(byteBuffer);
            limit = byteBuffer.limit();
        } else {
            if (i5 == 35) {
                F2.C.h(null);
                throw null;
            }
            limit = 0;
        }
        U.g gVar = new U.g(13);
        gVar.f3121T = i5 != -1 ? i5 != 35 ? i5 != 842094169 ? i5 != 16 ? i5 != 17 ? EnumC0461k5.UNKNOWN_FORMAT : EnumC0461k5.NV21 : EnumC0461k5.NV16 : EnumC0461k5.YV12 : EnumC0461k5.YUV_420_888 : EnumC0461k5.BITMAP;
        gVar.f3122U = Integer.valueOf(Integer.MAX_VALUE & limit);
        m6.f4530T = new C0470l5(gVar);
        C0184d c0184d = new C0184d(9, false);
        aVar.f2951g.getClass();
        c0184d.f3142T = Q3.e.a(1);
        m6.f4531U = new C0400d7(c0184d);
        C0382b7 c0382b7 = new C0382b7(m6);
        u.o0 o0Var = new u.o0();
        o0Var.f12063c = aVar.f2951g.d() ? EnumC0595z5.TYPE_THICK : EnumC0595z5.TYPE_THIN;
        o0Var.f12064d = c0382b7;
        return new B4.a(o0Var, 0);
    }

    public /* synthetic */ G(C1353c c1353c) {
        Objects.requireNonNull(c1353c);
        this.f97d = c1353c;
    }

    public G(G g2) {
        this.f95b = Collections.unmodifiableList((ArrayList) g2.f95b);
        this.f96c = Collections.unmodifiableList((ArrayList) g2.f96c);
        this.f97d = Collections.unmodifiableList((ArrayList) g2.f97d);
        this.f94a = g2.f94a;
    }

    public G(o0 o0Var, int i5) {
        ArrayList arrayList = new ArrayList();
        this.f95b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f96c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f97d = arrayList3;
        this.f94a = 5000L;
        v0.e.b(i5 >= 1 && i5 <= 7, "Invalid metering mode " + i5);
        arrayList.add(o0Var);
        if ((i5 & 2) != 0) {
            arrayList2.add(o0Var);
        }
        if ((i5 & 4) != 0) {
            arrayList3.add(o0Var);
        }
    }
}
