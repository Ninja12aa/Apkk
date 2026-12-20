package B1;

import C1.f;
import C1.g;
import C1.i;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: WebSettingsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private b() {
    }

    public static f a(WebSettings webSettings) {
        try {
            return new f((WebSettingsBoundaryInterface) Qe.a.a(WebSettingsBoundaryInterface.class, i.a.f958a.f961a.convertSettings(webSettings)));
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new g();
        }
    }
}
