package p010aa;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p333v.m;
import p333v.o;
import p333v.p;
import p333v.q;

/* JADX INFO: compiled from: OneSignalChromeTab.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Laa/b;", "", "<init>", "()V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f10650a = new b();

    /* JADX INFO: compiled from: OneSignalChromeTab.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Laa/b$a;", "Lv/p;", "", "url", "", "openActivity", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;ZLandroid/content/Context;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f10651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Context f10653d;

        public a(@NotNull String url, boolean z10, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f10651b = url;
            this.f10652c = z10;
            this.f10653d = context;
        }

        @Override // p333v.p
        public final void a(@NotNull ComponentName componentName, @NotNull p.a customTabsClient) {
            q qVar;
            p031c.b bVar = customTabsClient.f36601a;
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(customTabsClient, "customTabsClient");
            try {
                bVar.warmup();
            } catch (RemoteException unused) {
            }
            m mVar = new m(customTabsClient, null);
            try {
                qVar = !bVar.o1(mVar) ? null : new q(bVar, mVar, customTabsClient.f36602b, null);
            } catch (RemoteException unused2) {
            }
            if (qVar == null) {
                return;
            }
            Uri uri = Uri.parse(this.f10651b);
            qVar.a(uri, null);
            if (this.f10652c) {
                o oVarA = new o.d(qVar).a();
                Intrinsics.checkNotNullExpressionValue(oVarA, "build(...)");
                Intent intent = oVarA.f36603a;
                intent.setData(uri);
                intent.addFlags(268435456);
                this.f10653d.startActivity(intent, oVarA.f36604b);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    private b() {
    }
}
