package com.google.firebase;

import F3.e;
import F3.g;
import M4.i;
import O2.AbstractC0409z5;
import Q3.a;
import Q3.b;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import o0.C1492b;
import s5.C1674b;
import t3.f;
import v3.InterfaceC1849a;
import w3.C1870a;
import w3.h;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        i a6 = C1870a.a(b.class);
        a6.d(new h(2, 0, a.class));
        a6.f2149f = new B1.a(16);
        arrayList.add(a6.e());
        r rVar = new r(InterfaceC1849a.class, Executor.class);
        i iVar = new i(e.class, new Class[]{g.class, F3.i.class});
        iVar.d(h.a(Context.class));
        iVar.d(h.a(f.class));
        iVar.d(new h(2, 0, F3.f.class));
        iVar.d(new h(1, 1, b.class));
        iVar.d(new h(rVar, 1, 0));
        iVar.f2149f = new F3.b(rVar, 0);
        arrayList.add(iVar.e());
        arrayList.add(AbstractC0409z5.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC0409z5.a("fire-core", "21.0.0"));
        arrayList.add(AbstractC0409z5.a("device-name", a(Build.PRODUCT)));
        arrayList.add(AbstractC0409z5.a("device-model", a(Build.DEVICE)));
        arrayList.add(AbstractC0409z5.a("device-brand", a(Build.BRAND)));
        arrayList.add(AbstractC0409z5.b("android-target-sdk", new C1492b(16)));
        arrayList.add(AbstractC0409z5.b("android-min-sdk", new C1492b(17)));
        arrayList.add(AbstractC0409z5.b("android-platform", new C1492b(18)));
        arrayList.add(AbstractC0409z5.b("android-installer", new C1492b(19)));
        try {
            C1674b.f12836L.getClass();
            str = "2.1.0";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(AbstractC0409z5.a("kotlin", str));
        }
        return arrayList;
    }
}
