package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.text.TextUtils;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private final ICustomTabsService f1832a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName f1833b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f1834c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(ICustomTabsService iCustomTabsService, ComponentName componentName, Context context) {
        this.f1832a = iCustomTabsService;
        this.f1833b = componentName;
        this.f1834c = context;
    }

    public static boolean a(Context context, String str, d dVar) {
        dVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, dVar, 33);
    }

    private ICustomTabsCallback.a b(b bVar) {
        return new a(bVar);
    }

    private e d(b bVar, PendingIntent pendingIntent) {
        boolean Z;
        ICustomTabsCallback.a b7 = b(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                Z = this.f1832a.b0(b7, bundle);
            } else {
                Z = this.f1832a.Z(b7);
            }
            if (!Z) {
                return null;
            }
            return new e(this.f1832a, b7, this.f1833b, pendingIntent);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public e c(b bVar) {
        return d(bVar, null);
    }

    public boolean e(long j6) {
        try {
            return this.f1832a.K(j6);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends ICustomTabsCallback.a {

        /* renamed from: b, reason: collision with root package name */
        private Handler f1835b = new Handler(Looper.getMainLooper());

        a(b bVar) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle F(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void w0(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void e0(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void k0(int i6, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void s0(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void z0(int i6, Uri uri, boolean z6, Bundle bundle) {
        }
    }
}
