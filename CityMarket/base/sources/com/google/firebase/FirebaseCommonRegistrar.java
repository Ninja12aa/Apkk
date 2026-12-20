package com.google.firebase;

import B.q;
import E.z;
import L7.e;
import W7.d;
import W7.g;
import android.content.Context;
import android.os.Build;
import android.support.v4.media.session.c;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.KotlinVersion;
import p183l7.f;
import p183l7.h;
import p261q7.a;
import p261q7.i;
import p261q7.s;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        a.b bVarA = a.a(g.class);
        bVarA.a(i.i(d.class));
        bVarA.f35217f = new z(14);
        arrayList.add(bVarA.b());
        s sVar = new s(p245p7.a.class, Executor.class);
        String string = null;
        a.b bVar = new a.b(com.google.firebase.heartbeatinfo.a.class, new Class[]{L7.g.class, HeartBeatInfo.class});
        bVar.a(i.e(Context.class));
        bVar.a(i.e(f.class));
        bVar.a(i.i(e.class));
        bVar.a(i.g(g.class));
        bVar.a(i.f(sVar));
        bVar.f35217f = new q(sVar, 5);
        arrayList.add(bVar.b());
        arrayList.add(W7.f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(W7.f.a("fire-core", "23.0.0"));
        arrayList.add(W7.f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(W7.f.a("device-model", a(Build.DEVICE)));
        arrayList.add(W7.f.a("device-brand", a(Build.BRAND)));
        arrayList.add(W7.f.b("android-target-sdk", new c(29)));
        arrayList.add(W7.f.b("android-min-sdk", new h(0)));
        arrayList.add(W7.f.b("android-platform", new C1443e(27)));
        arrayList.add(W7.f.b("android-installer", new p183l7.i(0)));
        try {
            string = KotlinVersion.f10343f.toString();
        } catch (NoClassDefFoundError unused) {
        }
        if (string != null) {
            arrayList.add(W7.f.a("kotlin", string));
        }
        return arrayList;
    }
}
