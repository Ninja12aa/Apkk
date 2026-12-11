package H0;

import C0.C0058o;
import D.RunnableC0092l0;
import X2.E;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import g3.D;
import g3.J1;
import h.C1422a;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n.E0;
import o2.C1661a;

/* loaded from: classes.dex */
public final class l implements h {

    /* renamed from: a, reason: collision with root package name */
    public Context f1789a;

    public l(Context context, int i5) {
        switch (i5) {
            case 1:
                this.f1789a = context;
                break;
            default:
                this.f1789a = context.getApplicationContext();
                break;
        }
    }

    @Override // H0.h
    public void a(E e6) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0092l0(this, e6, threadPoolExecutor, 1));
    }

    public m2.k b() {
        Context context = this.f1789a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        m2.k kVar = new m2.k();
        kVar.f10898S = C1661a.a(m2.m.f10907a);
        C1422a c1422a = new C1422a(context);
        kVar.f10899T = c1422a;
        kVar.f10900U = C1661a.a(new n2.g(0, c1422a, new n2.e(c1422a, 0)));
        C1422a c1422a2 = kVar.f10899T;
        kVar.f10901V = new n2.e(c1422a2, 2);
        E4.a a3 = C1661a.a(new n2.e(c1422a2, 1));
        kVar.f10902W = a3;
        E4.a a6 = C1661a.a(new n2.g(6, kVar.f10901V, a3));
        kVar.f10903X = a6;
        D d4 = new D(12);
        C1422a c1422a3 = kVar.f10899T;
        J1 j12 = new J1(c1422a3, a6, d4, 8);
        E4.a aVar = kVar.f10898S;
        E4.a aVar2 = kVar.f10900U;
        C.l lVar = new C.l();
        lVar.f430T = aVar;
        lVar.f431U = aVar2;
        lVar.f432V = j12;
        lVar.f429S = a6;
        lVar.f433W = a6;
        kVar.f10904Y = C1661a.a(new J1(lVar, new E0(c1422a3, aVar2, a6, j12, aVar, a6, a6, 3), new C0058o(aVar, a6, j12, a6), 4));
        return kVar;
    }

    public ApplicationInfo c(int i5, String str) {
        return this.f1789a.getPackageManager().getApplicationInfo(str, i5);
    }

    public PackageInfo d(int i5, String str) {
        return this.f1789a.getPackageManager().getPackageInfo(str, i5);
    }

    public boolean e() {
        String nameForUid;
        boolean isInstantApp;
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f1789a;
        if (callingUid == myUid) {
            return N2.a.a(context);
        }
        if (!L2.d.d() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        isInstantApp = context.getPackageManager().isInstantApp(nameForUid);
        return isInstantApp;
    }
}
