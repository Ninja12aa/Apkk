package R4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.text.TextUtils;
import io.flutter.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p333v.m;
import p333v.p;
import p333v.q;

/* JADX INFO: compiled from: CustomTabsSessionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001e\u001a\u00020\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b@\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionController;", "Landroidx/browser/customtabs/CustomTabsServiceConnection;", "packageName", "", "<init>", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "context", "Landroid/content/Context;", "session", "Landroidx/browser/customtabs/CustomTabsSession;", "getSession$flutter_custom_tabs_android_release", "()Landroidx/browser/customtabs/CustomTabsSession;", "setSession$flutter_custom_tabs_android_release", "(Landroidx/browser/customtabs/CustomTabsSession;)V", "value", "", "isCustomTabsServiceBound", "()Z", "bindCustomTabsService", "tryBindCustomTabsService", "unbindCustomTabsService", "", "onCustomTabsServiceConnected", Constants.NAME, "Landroid/content/ComponentName;", "client", "Landroidx/browser/customtabs/CustomTabsClient;", "onServiceDisconnected", "mayLaunchUrls", "urls", "", "Companion", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Context f6482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public q f6483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6484e;

    /* JADX INFO: renamed from: R4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabsSessionController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionController$Companion;", "", "<init>", "()V", "TAG", "", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0103a {
        private C0103a() {
        }

        public /* synthetic */ C0103a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0103a(null);
    }

    public a(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f6481b = packageName;
    }

    @Override // p333v.p
    public final void a(@NotNull ComponentName name, @NotNull p.a client) {
        boolean zWarmup;
        p031c.b bVar = client.f36601a;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(client, "client");
        try {
            zWarmup = bVar.warmup();
        } catch (RemoteException unused) {
            zWarmup = false;
        }
        Log.d("CustomTabsAndroid", "Custom Tab(" + name.getPackageName() + ") warmedUp: " + zWarmup);
        q qVar = null;
        m mVar = new m(client, null);
        try {
            if (bVar.o1(mVar)) {
                qVar = new q(bVar, mVar, client.f36602b, null);
            }
        } catch (RemoteException unused2) {
        }
        this.f6483d = qVar;
    }

    public final boolean b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = this.f6484e;
        String str = this.f6481b;
        if (z10) {
            Log.d("CustomTabsAndroid", "Custom Tab(" + str + ") already bound.");
            return true;
        }
        try {
            this.f36613a = context.getApplicationContext();
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
            }
            boolean zBindService = context.bindService(intent, this, 33);
            Log.d("CustomTabsAndroid", "Custom Tab(" + str + ") bound: " + zBindService);
            if (zBindService) {
                this.f6482c = context;
            }
            this.f6484e = zBindService;
        } catch (SecurityException unused) {
            this.f6484e = false;
        }
        return this.f6484e;
    }

    public final void c() {
        Context context = this.f6482c;
        if (context != null) {
            context.unbindService(this);
        }
        this.f6483d = null;
        this.f6484e = false;
        Log.d("CustomTabsAndroid", "Custom Tab(" + this.f6481b + ") unbound.");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f6483d = null;
        this.f6484e = false;
        Log.d("CustomTabsAndroid", "Custom Tab(" + this.f6481b + ") disconnected.");
    }
}
