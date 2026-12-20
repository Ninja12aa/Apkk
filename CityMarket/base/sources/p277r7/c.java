package p277r7;

import android.os.Bundle;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Locale;
import p213n7.a;
import p293s7.f;
import p309t7.b;
import p309t7.d;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements a.InterfaceC0426a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p309t7.c f35665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f35666b;

    public final void a(int i10, Bundle bundle) {
        f fVar = f.f35828b;
        Locale locale = Locale.US;
        fVar.f("Analytics listener received message. ID: " + i10 + ", Extras: " + bundle);
        String string = bundle.getString(Constants.NAME);
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            b bVar = "clx".equals(bundle2.getString("_o")) ? this.f35665a : this.f35666b;
            if (bVar == null) {
                return;
            }
            bVar.b(bundle2, string);
        }
    }
}
