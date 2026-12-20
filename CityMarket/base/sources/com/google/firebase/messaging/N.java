package com.google.firebase.messaging;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: classes.dex */
public class N extends Binder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f22290f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f22291e;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    public interface a {
    }

    public N(a aVar) {
        this.f22291e = aVar;
    }

    public final void a(O.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        AbstractServiceC2467f.this.processIntent(aVar.f22298a).b(new androidx.profileinstaller.e(), new B.r(aVar, 19));
    }
}
