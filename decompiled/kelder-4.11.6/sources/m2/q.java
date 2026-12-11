package m2;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.J1;
import j2.C1467c;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import k2.C1487a;
import r2.InterfaceC1695b;
import v2.InterfaceC1810a;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static volatile k f10917e;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1810a f10918a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1810a f10919b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1695b f10920c;

    /* renamed from: d, reason: collision with root package name */
    public final s2.g f10921d;

    public q(InterfaceC1810a interfaceC1810a, InterfaceC1810a interfaceC1810a2, InterfaceC1695b interfaceC1695b, s2.g gVar, s2.h hVar) {
        this.f10918a = interfaceC1810a;
        this.f10919b = interfaceC1810a2;
        this.f10920c = interfaceC1695b;
        this.f10921d = gVar;
        hVar.getClass();
        hVar.f11742a.execute(new com.facebook.appevents.b(11, hVar));
    }

    public static q a() {
        k kVar = f10917e;
        if (kVar != null) {
            return (q) kVar.f10904Y.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f10917e == null) {
            synchronized (q.class) {
                try {
                    if (f10917e == null) {
                        H0.l lVar = new H0.l();
                        context.getClass();
                        lVar.f1789a = context;
                        f10917e = lVar.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final o c(C1487a c1487a) {
        byte[] bytes;
        Set unmodifiableSet = c1487a != null ? Collections.unmodifiableSet(C1487a.f10480d) : Collections.singleton(new C1467c("proto"));
        J1 a3 = j.a();
        c1487a.getClass();
        a3.f9189T = "cct";
        String str = c1487a.f10483a;
        String str2 = c1487a.f10484b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        a3.f9191V = bytes;
        return new o(unmodifiableSet, a3.c(), this);
    }
}
