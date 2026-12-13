package o4;

import J2.C0077d;
import V7.v;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* renamed from: o4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1033c {

    /* renamed from: a, reason: collision with root package name */
    public final v f14629a;

    /* renamed from: b, reason: collision with root package name */
    public final IntentFilter f14630b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f14631c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f14632d;

    /* renamed from: e, reason: collision with root package name */
    public C0077d f14633e;

    public C1033c(Context context) {
        v vVar = new v("AppUpdateListenerRegistry");
        IntentFilter intentFilter = new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
        this.f14632d = new HashSet();
        this.f14633e = null;
        this.f14629a = vVar;
        this.f14630b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.f14631c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        C0077d c0077d;
        HashSet hashSet = this.f14632d;
        boolean isEmpty = hashSet.isEmpty();
        Context context = this.f14631c;
        if (!isEmpty && this.f14633e == null) {
            C0077d c0077d2 = new C0077d(this, 4);
            this.f14633e = c0077d2;
            int i9 = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.f14630b;
            if (i9 >= 33) {
                context.registerReceiver(c0077d2, intentFilter, 2);
            } else {
                context.registerReceiver(c0077d2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (c0077d = this.f14633e) == null) {
            return;
        }
        context.unregisterReceiver(c0077d);
        this.f14633e = null;
    }
}
