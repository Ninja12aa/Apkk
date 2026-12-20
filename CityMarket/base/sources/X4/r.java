package X4;

import F.E;
import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile g f9419e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p100g5.a f9420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p100g5.a f9421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p037c5.d f9422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p053d5.d f9423d;

    public r(p100g5.a aVar, p100g5.a aVar2, p037c5.d dVar, p053d5.d dVar2, p053d5.f fVar) {
        this.f9420a = aVar;
        this.f9421b = aVar2;
        this.f9422c = dVar;
        this.f9423d = dVar2;
        fVar.getClass();
        fVar.f26478a.execute(new E(fVar, 26));
    }

    public static r a() {
        g gVar = f9419e;
        if (gVar != null) {
            return gVar.f9404i.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f9419e == null) {
            synchronized (r.class) {
                if (f9419e == null) {
                    new f();
                    context.getClass();
                    f9419e = new g(context);
                }
            }
        }
    }

    public final o c(V4.a aVar) {
        byte[] bytes;
        Set setUnmodifiableSet = aVar != null ? Collections.unmodifiableSet(V4.a.f8500d) : Collections.singleton(U4.c.a("proto"));
        d.b bVarA = n.a();
        aVar.getClass();
        bVarA.f9393a = "cct";
        String str = aVar.f8503a;
        String str2 = aVar.f8504b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = androidx.camera.camera2.pipe.internal.j.m("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        bVarA.f9394b = bytes;
        return new o(setUnmodifiableSet, bVarA.a(), this);
    }
}
