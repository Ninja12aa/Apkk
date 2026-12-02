package k3;

import android.content.Context;
import android.preference.PreferenceManager;
import e3.g;
import n.H0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1370a {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f11419b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final g f11420a;

    public C1370a(H0 h0) {
        Context context = (Context) h0.f11847H;
        String str = (String) h0.f11848L;
        String str2 = (String) h0.f11849M;
        if (str != null) {
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
            } else {
                applicationContext.getSharedPreferences(str2, 0).edit();
            }
            this.f11420a = (g) h0.f11853Z;
            return;
        }
        throw new IllegalArgumentException("keysetName cannot be null");
    }
}
