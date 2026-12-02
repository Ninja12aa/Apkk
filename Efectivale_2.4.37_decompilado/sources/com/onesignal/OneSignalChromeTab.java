package com.onesignal;

import android.content.ComponentName;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OneSignalChromeTab {
    OneSignalChromeTab() {
    }

    private static boolean hasChromeTabLibrary() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean open(String str, boolean z6) {
        if (!hasChromeTabLibrary()) {
            return false;
        }
        return androidx.browser.customtabs.c.a(OneSignal.appContext, "com.android.chrome", new OneSignalCustomTabsServiceConnection(str, z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class OneSignalCustomTabsServiceConnection extends androidx.browser.customtabs.d {
        private boolean openActivity;
        private String url;

        OneSignalCustomTabsServiceConnection(@NonNull String str, boolean z6) {
            this.url = str;
            this.openActivity = z6;
        }

        @Override // androidx.browser.customtabs.d
        public void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull androidx.browser.customtabs.c cVar) {
            cVar.e(0L);
            e c7 = cVar.c(null);
            if (c7 != null) {
                Uri parse = Uri.parse(this.url);
                c7.f(parse, null, null);
                if (this.openActivity) {
                    CustomTabsIntent a7 = new CustomTabsIntent.a(c7).a();
                    a7.f1813a.setData(parse);
                    a7.f1813a.addFlags(268435456);
                    OneSignal.appContext.startActivity(a7.f1813a, a7.f1814b);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
