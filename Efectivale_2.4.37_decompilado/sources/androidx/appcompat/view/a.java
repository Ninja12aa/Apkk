package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f847a;

    private a(Context context) {
        this.f847a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        if (this.f847a.getApplicationInfo().targetSdkVersion < 14) {
            return true;
        }
        return false;
    }

    public int c() {
        return this.f847a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f847a.getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i6 <= 600) {
            if (i6 <= 960 || i7 <= 720) {
                if (i6 <= 720 || i7 <= 960) {
                    if (i6 < 500) {
                        if (i6 <= 640 || i7 <= 480) {
                            if (i6 <= 480 || i7 <= 640) {
                                if (i6 >= 360) {
                                    return 3;
                                }
                                return 2;
                            }
                            return 4;
                        }
                        return 4;
                    }
                    return 4;
                }
                return 5;
            }
            return 5;
        }
        return 5;
    }

    public boolean e() {
        return this.f847a.getResources().getBoolean(c.b.f5450a);
    }

    public boolean f() {
        return true;
    }
}
