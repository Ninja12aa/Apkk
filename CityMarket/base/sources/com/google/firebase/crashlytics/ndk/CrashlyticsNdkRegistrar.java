package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Arrays;
import java.util.List;
import p261q7.i;
import p261q7.t;

/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<p261q7.a<?>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(p293s7.a.class);
        bVarA.f35212a = "fire-cls-ndk";
        bVarA.a(i.e(Context.class));
        bVarA.f35217f = new p261q7.d() { // from class: com.google.firebase.crashlytics.ndk.a
            @Override // p261q7.d
            public final Object create(p261q7.b bVar) {
                this.f22108a.getClass();
                Context context = (Context) ((t) bVar).get(Context.class);
                FirebaseCrashlyticsNdk firebaseCrashlyticsNdk = new FirebaseCrashlyticsNdk(new b(context, new JniNativeApi(context), new A7.i(context)), !(CommonUtils.f(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
                FirebaseCrashlyticsNdk.f22100e = firebaseCrashlyticsNdk;
                return firebaseCrashlyticsNdk;
            }
        };
        bVarA.d(2);
        return Arrays.asList(bVarA.b(), W7.f.a("fire-cls-ndk", "21.0.1"));
    }
}
