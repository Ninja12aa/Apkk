package O4;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.huawei.hms.support.api.entity.core.CommonCode;
import io.flutter.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p333v.o;
import p333v.q;

/* JADX INFO: compiled from: CustomTabsLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u0000 *2\u00020\u0001:\u0001*B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\t\b\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J.\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J \u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\u001e\u0010\u001d\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001f2\u0006\u0010 \u001a\u00020\u0015H\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0015H\u0016J$\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/CustomTabsLauncher;", "Lcom/github/droibit/flutter/plugins/customtabs/CustomTabsApi;", "customTabsIntentFactory", "Lcom/github/droibit/flutter/plugins/customtabs/core/CustomTabsIntentFactory;", "customTabsSessionManager", "Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionManager;", "nativeAppLauncher", "Lcom/github/droibit/flutter/plugins/customtabs/core/NativeAppLauncher;", "externalBrowserLauncher", "Lcom/github/droibit/flutter/plugins/customtabs/core/ExternalBrowserLauncher;", "partialCustomTabsLauncher", "Lcom/github/droibit/flutter/plugins/customtabs/core/PartialCustomTabsLauncher;", "<init>", "(Lcom/github/droibit/flutter/plugins/customtabs/core/CustomTabsIntentFactory;Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionManager;Lcom/github/droibit/flutter/plugins/customtabs/core/NativeAppLauncher;Lcom/github/droibit/flutter/plugins/customtabs/core/ExternalBrowserLauncher;Lcom/github/droibit/flutter/plugins/customtabs/core/PartialCustomTabsLauncher;)V", "()V", "activity", "Landroid/app/Activity;", "setActivity", "", "launch", "urlString", "", "prefersDeepLink", "", "options", "", "", "closeAllIfPossible", "warmup", "mayLaunch", "urls", "", "sessionPackageName", "invalidate", "resolveService", "Landroid/content/pm/ResolveInfo;", "pm", "Landroid/content/pm/PackageManager;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "flags", "", "Companion", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final P4.a f5467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final R4.b f5468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final P4.c f5469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final P4.b f5470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final P4.d f5471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Activity f5472g;

    /* JADX INFO: compiled from: CustomTabsLauncher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/CustomTabsLauncher$Companion;", "", "<init>", "()V", "CODE_LAUNCH_ERROR", "", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public d() {
        this(new P4.a(), new R4.b(), new P4.c(), new P4.b(), new P4.d());
    }

    public d(@NotNull P4.a customTabsIntentFactory, @NotNull R4.b customTabsSessionManager, @NotNull P4.c nativeAppLauncher, @NotNull P4.b externalBrowserLauncher, @NotNull P4.d partialCustomTabsLauncher) {
        Intrinsics.checkNotNullParameter(customTabsIntentFactory, "customTabsIntentFactory");
        Intrinsics.checkNotNullParameter(customTabsSessionManager, "customTabsSessionManager");
        Intrinsics.checkNotNullParameter(nativeAppLauncher, "nativeAppLauncher");
        Intrinsics.checkNotNullParameter(externalBrowserLauncher, "externalBrowserLauncher");
        Intrinsics.checkNotNullParameter(partialCustomTabsLauncher, "partialCustomTabsLauncher");
        this.f5467b = customTabsIntentFactory;
        this.f5468c = customTabsSessionManager;
        this.f5469d = nativeAppLauncher;
        this.f5470e = externalBrowserLauncher;
        this.f5471f = partialCustomTabsLauncher;
    }

    @Override // O4.c
    public final void a(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "sessionPackageName");
        R4.b bVar = this.f5468c;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Map<String, R4.a> map = bVar.f6485a;
        R4.a aVar = map.get(packageName);
        if (aVar == null) {
            return;
        }
        aVar.c();
        map.remove(packageName);
    }

    @Override // O4.c
    @Nullable
    public final String b(@Nullable Map<String, ? extends Object> map) {
        R4.a aVar;
        Activity context = this.f5472g;
        if (context == null) {
            return null;
        }
        R4.b bVar = this.f5468c;
        bVar.getClass();
        Q4.f.a aVar2 = new Q4.f.a();
        if (map != null) {
            aVar2.f6175a = (Boolean) map.get("prefersDefaultBrowser");
            List list = (List) map.get("fallbackCustomTabs");
            aVar2.f6176b = list != null ? CollectionsKt.l0(list) : null;
        }
        Q4.f options = new Q4.f(aVar2.f6175a, aVar2.f6176b);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Q4.a aVar3 = options.f6174a;
        boolean z10 = !Intrinsics.a(aVar3.f6122b, Boolean.TRUE);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Set<String> set = aVar3.f6123c;
        String strA = p145j2.a.a(context, z10, set != null ? new p145j2.f(set) : new p145j2.f(context));
        if (strA == null) {
            aVar = null;
        } else {
            Map<String, R4.a> map2 = bVar.f6485a;
            aVar = map2.get(strA);
            if (aVar == null) {
                aVar = new R4.a(strA);
                map2.put(strA, aVar);
            }
        }
        if (aVar != null && aVar.b(context)) {
            return aVar.f6481b;
        }
        return null;
    }

    @Override // O4.c
    public final void c(@NotNull String packageName, @NotNull List urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(packageName, "sessionPackageName");
        R4.b bVar = this.f5468c;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        R4.a aVar = bVar.f6485a.get(packageName);
        if (aVar == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(urls, "urls");
        q qVar = aVar.f6483d;
        if (qVar == null) {
            Log.w("CustomTabsAndroid", "Custom Tab session is null. Cannot may launch URL(s).");
            return;
        }
        if (urls.isEmpty()) {
            Log.w("CustomTabsAndroid", "URLs is empty. Cannot may launch URL(s).");
            return;
        }
        if (urls.size() == 1) {
            Log.d("CustomTabsAndroid", "May launch URL: " + qVar.a(Uri.parse((String) urls.get(0)), null));
            return;
        }
        List list = urls;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(A0.c.a(new Pair("android.support.customtabs.otherurls.URL", Uri.parse((String) it.next()))));
        }
        Log.d("CustomTabsAndroid", "May launch URL(s): " + qVar.a(null, arrayList));
    }

    @Override // O4.c
    public final void d(@NotNull String urlString, @Nullable Map map, boolean z10) throws f {
        List<ResolveInfo> listQueryIntentActivities;
        List<ResolveInfo> listQueryIntentActivities2;
        P4.a aVar = this.f5467b;
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Activity context = this.f5472g;
        if (context == null) {
            throw new f("LAUNCH_ERROR", "Launching a Custom Tab requires a foreground activity.", null);
        }
        Uri uri = Uri.parse(urlString);
        if (z10) {
            this.f5469d.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE").addFlags(268436480);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                try {
                    context.startActivity(intentAddFlags);
                    return;
                } catch (ActivityNotFoundException unused) {
                }
            } else {
                PackageManager packageManager = context.getPackageManager();
                Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts(uri.getScheme(), "", null));
                Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
                Intrinsics.c(packageManager);
                if (i10 >= 33) {
                    listQueryIntentActivities = packageManager.queryIntentActivities(data, PackageManager.ResolveInfoFlags.of(131072));
                    Intrinsics.c(listQueryIntentActivities);
                } else {
                    listQueryIntentActivities = packageManager.queryIntentActivities(data, 131072);
                    Intrinsics.c(listQueryIntentActivities);
                }
                p013ad.h hVarA = P4.c.a(listQueryIntentActivities);
                Intent intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
                Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
                p013ad.h hVar = new p013ad.h();
                if (i10 >= 33) {
                    listQueryIntentActivities2 = packageManager.queryIntentActivities(intentAddCategory, PackageManager.ResolveInfoFlags.of(131072));
                    Intrinsics.c(listQueryIntentActivities2);
                } else {
                    listQueryIntentActivities2 = packageManager.queryIntentActivities(intentAddCategory, 131072);
                    Intrinsics.c(listQueryIntentActivities2);
                }
                hVar.addAll(P4.c.a(listQueryIntentActivities2));
                hVar.removeAll(hVarA);
                if (!M.a(hVar).f10804a.isEmpty()) {
                    intentAddCategory.addFlags(268435456);
                    context.startActivity(intentAddCategory);
                    return;
                }
            }
        }
        try {
            aVar.getClass();
            Q4.e eVarB = P4.a.b(map);
            this.f5470e.getClass();
            if (P4.b.a(context, uri, eVarB)) {
                return;
            }
            if (eVarB == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            o oVarA = aVar.a(context, eVarB, this.f5468c);
            this.f5471f.getClass();
            if (P4.d.a(context, uri, oVarA)) {
                return;
            }
            Intent intent = oVarA.f36603a;
            intent.setData(uri);
            context.startActivity(intent, oVarA.f36604b);
        } catch (ActivityNotFoundException e10) {
            throw new f("LAUNCH_ERROR", e10.getMessage(), null);
        }
    }

    @Override // O4.c
    public final void e() {
        Activity activity = this.f5472g;
        if (activity == null) {
            return;
        }
        ActivityManager activityManager = (ActivityManager) r0.a.b.b(activity, ActivityManager.class);
        ComponentName componentName = new ComponentName(activity, activity.getClass());
        if (activityManager == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
        while (it.hasNext()) {
            ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
            if (componentName.equals(taskInfo.baseActivity) && taskInfo.topActivity != null) {
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                ComponentName componentName2 = taskInfo.topActivity;
                Intent intent2 = intent.setPackage(componentName2 != null ? componentName2.getPackageName() : null);
                Intrinsics.checkNotNullExpressionValue(intent2, "setPackage(...)");
                PackageManager packageManager = activity.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                if ((Build.VERSION.SDK_INT >= 33 ? packageManager.resolveService(intent2, PackageManager.ResolveInfoFlags.of(0)) : packageManager.resolveService(intent2, 0)) != null) {
                    try {
                        Intent flags = new Intent(activity, activity.getClass()).setFlags(603979776);
                        Intrinsics.checkNotNullExpressionValue(flags, "setFlags(...)");
                        activity.startActivity(flags);
                        return;
                    } catch (ActivityNotFoundException unused) {
                        return;
                    }
                }
            }
        }
    }

    public final void f(@Nullable Activity activity) {
        for (R4.a aVar : this.f5468c.f6485a.values()) {
            if (activity == null) {
                aVar.c();
            } else {
                aVar.b(activity);
            }
        }
        this.f5472g = activity;
    }
}
