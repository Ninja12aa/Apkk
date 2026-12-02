package b2;

import O3.y;
import android.content.Context;
import androidx.lifecycle.G;
import g2.InterfaceC1005b;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import k2.InterfaceC1369a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static volatile j f6227e;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1369a f6228a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1369a f6229b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1005b f6230c;

    /* renamed from: d, reason: collision with root package name */
    public final L4.a f6231d;

    public q(InterfaceC1369a interfaceC1369a, InterfaceC1369a interfaceC1369a2, InterfaceC1005b interfaceC1005b, L4.a aVar, y yVar) {
        this.f6228a = interfaceC1369a;
        this.f6229b = interfaceC1369a2;
        this.f6230c = interfaceC1005b;
        this.f6231d = aVar;
        ((Executor) yVar.f3284H).execute(new G(5, yVar));
    }

    public static q a() {
        j jVar = f6227e;
        if (jVar != null) {
            return (q) jVar.f6214Y.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f6227e == null) {
            synchronized (q.class) {
                try {
                    if (f6227e == null) {
                        A.j jVar = new A.j(23, false);
                        context.getClass();
                        jVar.f24L = context;
                        f6227e = jVar.Q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final o c(k kVar) {
        Set singleton;
        byte[] bytes;
        if (kVar != null) {
            singleton = Collections.unmodifiableSet(Z1.a.f5321d);
        } else {
            singleton = Collections.singleton(new Y1.c("proto"));
        }
        C1567k a6 = i.a();
        kVar.getClass();
        a6.f12438L = "cct";
        Z1.a aVar = (Z1.a) kVar;
        String str = aVar.f5324a;
        String str2 = aVar.f5325b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        a6.f12439M = bytes;
        return new o(singleton, a6.g(), this);
    }
}
