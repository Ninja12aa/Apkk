package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final Object f1838a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final ICustomTabsService f1839b;

    /* renamed from: c, reason: collision with root package name */
    private final ICustomTabsCallback f1840c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f1841d;

    /* renamed from: e, reason: collision with root package name */
    private final PendingIntent f1842e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, PendingIntent pendingIntent) {
        this.f1839b = iCustomTabsService;
        this.f1840c = iCustomTabsCallback;
        this.f1841d = componentName;
        this.f1842e = pendingIntent;
    }

    private void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f1842e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    private Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder c() {
        return this.f1840c.asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentName d() {
        return this.f1841d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PendingIntent e() {
        return this.f1842e;
    }

    public boolean f(Uri uri, Bundle bundle, List list) {
        try {
            return this.f1839b.f(this.f1840c, uri, b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
