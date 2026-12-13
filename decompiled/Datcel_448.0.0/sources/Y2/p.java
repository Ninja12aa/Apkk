package Y2;

import android.content.Context;
import d3.InterfaceC0653b;
import h3.InterfaceC0781a;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static volatile j f7882e;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0781a f7883a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0781a f7884b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0653b f7885c;

    /* renamed from: d, reason: collision with root package name */
    public final e3.i f7886d;

    public p(InterfaceC0781a interfaceC0781a, InterfaceC0781a interfaceC0781a2, InterfaceC0653b interfaceC0653b, e3.i iVar, e3.j jVar) {
        this.f7883a = interfaceC0781a;
        this.f7884b = interfaceC0781a2;
        this.f7885c = interfaceC0653b;
        this.f7886d = iVar;
        jVar.getClass();
        jVar.f11568a.execute(new com.google.android.material.timepicker.e(jVar, 2));
    }

    public static p a() {
        j jVar = f7882e;
        if (jVar != null) {
            return (p) jVar.f7872f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f7882e == null) {
            synchronized (p.class) {
                try {
                    if (f7882e == null) {
                        u3.k kVar = new u3.k();
                        context.getClass();
                        kVar.f16552a = context;
                        f7882e = kVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final o c(W2.a aVar) {
        byte[] bytes;
        Set unmodifiableSet = aVar != null ? Collections.unmodifiableSet(W2.a.f7256d) : Collections.singleton(new V2.c("proto"));
        p2.b a2 = i.a();
        aVar.getClass();
        a2.f14912b = "cct";
        String str = aVar.f7259a;
        String str2 = aVar.f7260b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = StringUtils.EMPTY;
            }
            bytes = AbstractC1330t.e("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a2.f14913c = bytes;
        return new o(unmodifiableSet, a2.j(), this);
    }
}
