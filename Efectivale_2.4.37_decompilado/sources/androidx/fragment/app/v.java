package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class v extends s {

    /* renamed from: b, reason: collision with root package name */
    private final Activity f3707b;

    /* renamed from: e, reason: collision with root package name */
    private final Context f3708e;

    /* renamed from: f, reason: collision with root package name */
    private final Handler f3709f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3710g;

    /* renamed from: h, reason: collision with root package name */
    final FragmentManager f3711h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(q qVar) {
        this(qVar, qVar, new Handler(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Activity e() {
        return this.f3707b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f3708e;
    }

    public Handler g() {
        return this.f3709f;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public abstract boolean l(String str);

    public void m(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (i6 == -1) {
            ContextCompat.k(this.f3708e, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    public void n(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        if (i6 == -1) {
            ActivityCompat.w(this.f3707b, intentSender, i6, intent, i7, i8, i9, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    public abstract void o();

    v(Activity activity, Context context, Handler handler, int i6) {
        this.f3711h = new d0();
        this.f3707b = activity;
        this.f3708e = (Context) androidx.core.util.f.g(context, "context == null");
        this.f3709f = (Handler) androidx.core.util.f.g(handler, "handler == null");
        this.f3710g = i6;
    }

    public void k(Fragment fragment, String[] strArr, int i6) {
    }
}
