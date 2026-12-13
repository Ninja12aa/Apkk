package I4;

import C4.f;
import android.content.Context;
import android.preference.PreferenceManager;
import q.f1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f3249b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final f f3250a;

    public a(f1 f1Var) {
        Context context = (Context) f1Var.f15288a;
        String str = (String) f1Var.f15289b;
        String str2 = (String) f1Var.f15290c;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            applicationContext.getSharedPreferences(str2, 0).edit();
        }
        this.f3250a = (f) f1Var.f15294t;
    }
}
