package R2;

import J2.G;
import J2.N;
import android.graphics.Point;
import android.os.Bundle;
import h2.C0779a;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import o4.AbstractC1032b;
import q2.C1156a;
import q2.C1159d;
import u7.AbstractC1330t;
import v0.C1353P;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1527v;
import z5.InterfaceC1564e;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements G, Z4.c, V0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5820a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5821b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5822c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5823d;

    public /* synthetic */ u(V0.j jVar, String str, int[] iArr, Point point) {
        this.f5821b = jVar;
        this.f5820a = str;
        this.f5822c = iArr;
        this.f5823d = point;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    @Override // V0.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i0 a(int i9, C1353P c1353p, int[] iArr) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Point point;
        int i15;
        int i16;
        C1353P c1353p2 = c1353p;
        int i17 = ((int[]) this.f5822c)[i9];
        V0.j jVar = (V0.j) this.f5821b;
        Point point2 = (Point) this.f5823d;
        int i18 = point2 != null ? point2.x : jVar.f16836e;
        int i19 = point2 != null ? point2.y : jVar.f16837f;
        boolean z8 = jVar.f16839h;
        if (i18 == Integer.MAX_VALUE || i19 == Integer.MAX_VALUE) {
            i10 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        } else {
            int i20 = Integer.MAX_VALUE;
            for (int i21 = 0; i21 < c1353p2.f16804a; i21++) {
                C1372o c1372o = c1353p2.f16807d[i21];
                int i22 = c1372o.f16977u;
                if (i22 > 0 && (i12 = c1372o.f16978v) > 0) {
                    if (z8) {
                        if ((i22 > i12) != (i18 > i19)) {
                            i14 = i19;
                            i13 = i18;
                            int i23 = i22 * i13;
                            int i24 = i12 * i14;
                            point = i23 < i24 ? new Point(i14, AbstractC1527v.f(i24, i22)) : new Point(AbstractC1527v.f(i23, i12), i13);
                            i15 = c1372o.f16977u;
                            i16 = i15 * i12;
                            if (i15 >= ((int) (point.x * 0.98f)) && i12 >= ((int) (point.y * 0.98f)) && i16 < i20) {
                                i20 = i16;
                            }
                        }
                    }
                    i13 = i19;
                    i14 = i18;
                    int i232 = i22 * i13;
                    int i242 = i12 * i14;
                    if (i232 < i242) {
                    }
                    i15 = c1372o.f16977u;
                    i16 = i15 * i12;
                    if (i15 >= ((int) (point.x * 0.98f))) {
                        i20 = i16;
                    }
                }
            }
            i10 = i20;
        }
        C1447H C8 = AbstractC1451L.C();
        int i25 = 0;
        while (i25 < c1353p2.f16804a) {
            C1372o c1372o2 = c1353p2.f16807d[i25];
            int i26 = c1372o2.f16977u;
            int i27 = (i26 == -1 || (i11 = c1372o2.f16978v) == -1) ? -1 : i26 * i11;
            C8.a(new V0.o(i9, c1353p2, i25, jVar, iArr[i25], (String) this.f5820a, i17, i10 == Integer.MAX_VALUE || (i27 != -1 && i27 <= i10)));
            i25++;
            c1353p2 = c1353p;
        }
        return C8.f();
    }

    @Override // J2.G
    public void e(Bundle bundle) {
        String str = (String) this.f5820a;
        s sVar = (s) this.f5822c;
        androidx.lifecycle.G g2 = (androidx.lifecycle.G) this.f5823d;
        String str2 = (String) this.f5821b;
        Y6.i iVar = (Y6.i) g2.f9048b;
        if (bundle == null) {
            sVar.a(str);
            iVar.a(null, "CANCELLED", "User has cancelled login with facebook");
            return;
        }
        String string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        String string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
        Y6.f fVar = sVar.f5816b;
        if (string != null) {
            q2.m mVar = new q2.m(AbstractC1330t.d(string, ": ", string2));
            if (!O2.a.b(sVar)) {
                try {
                    ScheduledExecutorService scheduledExecutorService = s.f5814d;
                    Bundle b9 = w.b(str);
                    b9.putString("2_result", "error");
                    b9.putString("5_error_message", mVar.toString());
                    fVar.r("fb_mobile_login_status_complete", b9);
                } catch (Throwable th) {
                    O2.a.a(th, sVar);
                }
            }
            iVar.a(null, "FAILED", mVar.getMessage());
            return;
        }
        String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date n2 = N.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string4 = bundle.getString("signed request");
        String string5 = bundle.getString("graph_domain");
        Date n5 = N.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        String l = (string4 == null || string4.length() == 0) ? null : p8.a.l(string4);
        if (string3 == null || string3.length() == 0 || stringArrayList == null || stringArrayList.isEmpty() || l == null || l.length() == 0) {
            sVar.a(str);
            iVar.a(null, "CANCELLED", "User has cancelled login with facebook");
            return;
        }
        C1156a c1156a = new C1156a(string3, str2, l, stringArrayList, null, null, null, n2, null, n5, string5);
        C1159d.f15497f.n().c(c1156a, true);
        AbstractC1032b.s();
        if (!O2.a.b(sVar)) {
            try {
                ScheduledExecutorService scheduledExecutorService2 = s.f5814d;
                Bundle b10 = w.b(str);
                b10.putString("2_result", "success");
                fVar.r("fb_mobile_login_status_complete", b10);
            } catch (Throwable th2) {
                O2.a.a(th2, sVar);
            }
        }
        iVar.c(new C0779a(c1156a));
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        return new U4.c((Q4.i) rVar.a(Q4.i.class), rVar.d(InterfaceC1564e.class), (Executor) rVar.f((Z4.p) this.f5820a), (Executor) rVar.f((Z4.p) this.f5821b), (Executor) rVar.f((Z4.p) this.f5822c), (ScheduledExecutorService) rVar.f((Z4.p) this.f5823d));
    }

    public /* synthetic */ u(Z4.p pVar, Z4.p pVar2, Z4.p pVar3, Z4.p pVar4) {
        this.f5820a = pVar;
        this.f5821b = pVar2;
        this.f5822c = pVar3;
        this.f5823d = pVar4;
    }

    public /* synthetic */ u(String str, s sVar, androidx.lifecycle.G g2, String str2) {
        this.f5820a = str;
        this.f5822c = sVar;
        this.f5823d = g2;
        this.f5821b = str2;
    }
}
