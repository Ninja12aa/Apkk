package p333v;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import p031c.a;
import p031c.b;

/* JADX INFO: compiled from: CustomTabsSession.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f36614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f36615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentName f36616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f36617d;

    public q(b bVar, a aVar, ComponentName componentName, PendingIntent pendingIntent) {
        this.f36614a = bVar;
        this.f36615b = aVar;
        this.f36616c = componentName;
        this.f36617d = pendingIntent;
    }

    public final boolean a(Uri uri, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        PendingIntent pendingIntent = this.f36617d;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
        try {
            return this.f36614a.S1(this.f36615b, uri, bundle, arrayList);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
