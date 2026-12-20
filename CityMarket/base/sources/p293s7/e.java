package p293s7;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f35825b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f35826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f35827b;

        private b(e eVar) {
            int iF = CommonUtils.f(eVar.f35824a, "com.google.firebase.crashlytics.unity_version", "string");
            Context context = eVar.f35824a;
            if (iF != 0) {
                this.f35826a = "Unity";
                String string = context.getResources().getString(iF);
                this.f35827b = string;
                f.f35828b.f("Unity Editor version is: " + string);
                return;
            }
            if (context.getAssets() != null) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    this.f35826a = "Flutter";
                    this.f35827b = null;
                    f.f35828b.f("Development platform is: Flutter");
                    return;
                } catch (IOException unused) {
                }
            }
            this.f35826a = null;
            this.f35827b = null;
        }
    }

    public e(Context context) {
        this.f35824a = context;
    }

    public final b a() {
        if (this.f35825b == null) {
            this.f35825b = new b();
        }
        return this.f35825b;
    }
}
