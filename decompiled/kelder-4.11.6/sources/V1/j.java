package V1;

import B.B0;
import N1.E;
import N1.K;
import U2.C0184d;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class j implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3450a;

    /* renamed from: b, reason: collision with root package name */
    public final E f3451b;

    /* renamed from: c, reason: collision with root package name */
    public A.f f3452c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3453d;

    /* renamed from: e, reason: collision with root package name */
    public Messenger f3454e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3455f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3456g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3457h;

    /* renamed from: i, reason: collision with root package name */
    public final String f3458i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final String f3459k;

    public j(Context context, n request) {
        kotlin.jvm.internal.l.f(request, "request");
        String valueOf = String.valueOf(request.f3469W);
        String applicationId = request.f3468V;
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f3450a = applicationContext != null ? applicationContext : context;
        this.f3455f = 65536;
        this.f3456g = 65537;
        this.f3457h = applicationId;
        this.f3458i = valueOf;
        this.j = 20121101;
        this.f3459k = request.f3483k0;
        this.f3451b = new E(this);
    }

    public final void a(Bundle bundle) {
        if (this.f3453d) {
            this.f3453d = false;
            A.f fVar = this.f3452c;
            if (fVar != null) {
                k this$0 = (k) fVar.f18T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                n request = (n) fVar.f19U;
                kotlin.jvm.internal.l.f(request, "$request");
                j jVar = this$0.f3460U;
                if (jVar != null) {
                    jVar.f3452c = null;
                }
                this$0.f3460U = null;
                C0184d c0184d = this$0.d().f3498W;
                if (c0184d != null) {
                    View view = ((q) c0184d.f3142T).f3510W;
                    if (view == null) {
                        kotlin.jvm.internal.l.k("progressBar");
                        throw null;
                    }
                    view.setVisibility(8);
                }
                if (bundle != null) {
                    List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
                    if (stringArrayList == null) {
                        stringArrayList = G4.s.f1729S;
                    }
                    Set<String> set = request.f3466T;
                    if (set == null) {
                        set = G4.u.f1731S;
                    }
                    String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
                    if (set.contains("openid") && (string == null || string.length() == 0)) {
                        this$0.d().j();
                        return;
                    }
                    if (stringArrayList.containsAll(set)) {
                        String string2 = bundle.getString("com.facebook.platform.extra.USER_ID");
                        if (string2 != null && string2.length() != 0) {
                            this$0.l(request, bundle);
                            return;
                        }
                        C0184d c0184d2 = this$0.d().f3498W;
                        if (c0184d2 != null) {
                            View view2 = ((q) c0184d2.f3142T).f3510W;
                            if (view2 == null) {
                                kotlin.jvm.internal.l.k("progressBar");
                                throw null;
                            }
                            view2.setVisibility(0);
                        }
                        String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                        if (string3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        K.o(new B0(bundle, this$0, request, 11), string3);
                        return;
                    }
                    HashSet hashSet = new HashSet();
                    for (String str : set) {
                        if (!stringArrayList.contains(str)) {
                            hashSet.add(str);
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        this$0.a("new_permissions", TextUtils.join(",", hashSet));
                    }
                    request.f3466T = hashSet;
                }
                this$0.d().j();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(service, "service");
        this.f3454e = new Messenger(service);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f3457h);
        String str = this.f3459k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        String str2 = this.f3458i;
        if (str2 != null) {
            bundle.putString("com.facebook.platform.extra.REDIRECT_URI", str2);
        }
        Message obtain = Message.obtain((Handler) null, this.f3455f);
        obtain.arg1 = this.j;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.f3451b);
        try {
            Messenger messenger = this.f3454e;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.l.f(name, "name");
        this.f3454e = null;
        try {
            this.f3450a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
