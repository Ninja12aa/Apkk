package Qa;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.G;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p343v9.c;

/* JADX INFO: compiled from: BadgeCountUpdater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000f¨\u0006\u0011"}, d2 = {"LQa/a;", "LPa/a;", "Ln9/e;", "_applicationService", "LZa/a;", "_queryHelper", "Lv9/c;", "_databaseProvider", "", "_sdkInt", "<init>", "(Ln9/e;LZa/a;Lv9/c;I)V", "applicationService", "queryHelper", "databaseProvider", "(Ln9/e;LZa/a;Lv9/c;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Pa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f6323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Za.a f6324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f6325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6327e;

    /* JADX INFO: renamed from: Qa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeCountUpdater.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQa/a$a;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0098a {
        private C0098a() {
        }

        public /* synthetic */ C0098a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0098a(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull e applicationService, @NotNull Za.a queryHelper, @NotNull c databaseProvider) {
        this(applicationService, queryHelper, databaseProvider, Build.VERSION.SDK_INT);
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(queryHelper, "queryHelper");
        Intrinsics.checkNotNullParameter(databaseProvider, "databaseProvider");
    }

    private a(e eVar, Za.a aVar, c cVar, int i10) {
        this.f6323a = eVar;
        this.f6324b = aVar;
        this.f6325c = cVar;
        this.f6326d = i10;
        this.f6327e = -1;
    }

    public /* synthetic */ a(e eVar, Za.a aVar, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, aVar, cVar, i10);
    }

    @Override // Pa.a
    public final void a(int i10) {
        if (c() && this.f6326d < 26) {
            try {
                Ra.c.a(this.f6323a.f(), i10);
            } catch (Ra.b unused) {
            }
        }
    }

    @Override // Pa.a
    public final void b() {
        int i10;
        if (c()) {
            Ya.e eVar = Ya.e.f10116a;
            e eVar2 = this.f6323a;
            Context contextF = eVar2.f();
            eVar.getClass();
            if (!Ya.e.a(contextF, null) || (i10 = this.f6326d) >= 26) {
                return;
            }
            if (i10 < 23) {
                G g10 = new G();
                p359w9.c cVarA = this.f6325c.a();
                String string = this.f6324b.a().toString();
                p122hb.a.C0337a.f28709a.getClass();
                cVarA.a("notification", (240 & 2) != 0 ? null : null, (240 & 4) != 0 ? null : string, (240 & 8) != 0 ? null : null, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : String.valueOf(p122hb.a.C0337a.f28710b), new b(g10));
                a(g10.f31218a);
                return;
            }
            int i11 = 0;
            for (StatusBarNotification statusBarNotification : Ya.e.c(eVar2.f())) {
                Ya.e.f10116a.getClass();
                if (!Ya.e.g(statusBarNotification)) {
                    i11++;
                }
            }
            a(i11);
        }
    }

    public final boolean c() {
        e eVar = this.f6323a;
        int i10 = this.f6327e;
        if (i10 != -1) {
            return i10 == 1;
        }
        try {
            ApplicationInfo applicationInfo = eVar.f().getPackageManager().getApplicationInfo(eVar.f().getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                this.f6327e = !"DISABLE".equals(bundle.getString("com.onesignal.BadgeCount")) ? 1 : 0;
            } else {
                this.f6327e = 1;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            this.f6327e = 0;
            S9.a.c("Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e10);
        }
        return this.f6327e == 1;
    }
}
