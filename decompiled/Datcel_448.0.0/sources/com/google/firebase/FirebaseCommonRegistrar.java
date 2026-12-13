package com.google.firebase;

import D4.B;
import D6.i;
import J5.t;
import L5.b;
import Z4.a;
import Z4.h;
import Z4.p;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import x7.C1494c;
import z5.C1562c;
import z5.C1563d;
import z5.InterfaceC1564e;
import z5.InterfaceC1565f;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        i b9 = a.b(b.class);
        b9.d(new h(2, 0, L5.a.class));
        b9.f1556d = new B(21);
        arrayList.add(b9.e());
        p pVar = new p(S4.a.class, Executor.class);
        i iVar = new i(C1562c.class, new Class[]{InterfaceC1564e.class, InterfaceC1565f.class});
        iVar.d(h.b(Context.class));
        iVar.d(h.b(Q4.i.class));
        iVar.d(new h(2, 0, C1563d.class));
        iVar.d(new h(1, 1, b.class));
        iVar.d(new h(pVar, 1, 0));
        iVar.f1556d = new t(pVar, 1);
        arrayList.add(iVar.e());
        arrayList.add(P7.i.f("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(P7.i.f("fire-core", "21.0.0"));
        arrayList.add(P7.i.f("device-name", a(Build.PRODUCT)));
        arrayList.add(P7.i.f("device-model", a(Build.DEVICE)));
        arrayList.add(P7.i.f("device-brand", a(Build.BRAND)));
        arrayList.add(P7.i.h("android-target-sdk", new B(24)));
        arrayList.add(P7.i.h("android-min-sdk", new B(25)));
        arrayList.add(P7.i.h("android-platform", new B(26)));
        arrayList.add(P7.i.h("android-installer", new B(27)));
        try {
            C1494c.f17656b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(P7.i.f("kotlin", str));
        }
        return arrayList;
    }
}
