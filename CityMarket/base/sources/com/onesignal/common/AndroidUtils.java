package com.onesignal.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p215n9.e;

/* JADX INFO: compiled from: AndroidUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/onesignal/common/AndroidUtils;", "", "<init>", "()V", "Ljava/lang/Class;", "_class", "", "opaqueHasClass", "(Ljava/lang/Class;)Z", "SchemaType", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AndroidUtils f25600a = new AndroidUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25601b = Build.VERSION.SDK_INT;

    /* JADX INFO: compiled from: AndroidUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/onesignal/common/AndroidUtils$SchemaType;", "", "", "text", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "a", "DATA", "HTTPS", "HTTP", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum SchemaType {
        DATA("data"),
        HTTPS("https"),
        HTTP("http");


        @NotNull
        private final String text;
        private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.onesignal.common.AndroidUtils$SchemaType$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: AndroidUtils.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/AndroidUtils$SchemaType$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        SchemaType(String str) {
            this.text = str;
        }

        @NotNull
        public static p092fd.a<SchemaType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AndroidUtils.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25602a;

        static {
            int[] iArr = new int[SchemaType.values().length];
            try {
                iArr[SchemaType.DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SchemaType.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SchemaType.HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25602a = iArr;
        }
    }

    private AndroidUtils() {
    }

    @Nullable
    public static String a(@NotNull Context context) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.toString();
        }
        return null;
    }

    public static boolean b(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleC = c(context);
        if (bundleC != null) {
            return bundleC.getBoolean(str);
        }
        return false;
    }

    @Nullable
    public static Bundle c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e10) {
            S9.a.c("Manifest application info not found", e10);
            return null;
        }
    }

    @Nullable
    public static String d(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", context.getPackageName());
        return identifier != 0 ? resources.getString(identifier) : str2;
    }

    @Nullable
    public static String e(@NotNull IOException subjectThrowable) {
        Intrinsics.checkNotNullParameter(subjectThrowable, "throwable");
        Intrinsics.checkNotNullParameter(subjectThrowable, "subjectThrowable");
        Throwable th = subjectThrowable;
        while (th.getCause() != null && th.getCause() != th) {
            Throwable cause = th.getCause();
            Intrinsics.c(cause);
            th = cause;
        }
        return th.getMessage();
    }

    public static boolean f(@NotNull String permission, boolean z10, @NotNull e applicationService) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        try {
            PackageInfo packageInfo = applicationService.f().getPackageManager().getPackageInfo(applicationService.f().getPackageName(), 4096);
            Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
            String[] requestedPermissions = packageInfo.requestedPermissions;
            Intrinsics.checkNotNullExpressionValue(requestedPermissions, "requestedPermissions");
            if (p.g(Arrays.copyOf(requestedPermissions, requestedPermissions.length)).contains(permission)) {
                return (z10 && p270r0.a.a(applicationService.f(), permission) == -1) ? false : true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean g(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z10 = activity.getWindow().getDecorView().getApplicationWindowToken() != null;
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return z10 && (decorView.getRootWindowInsets() != null);
    }

    public static boolean h() {
        return Intrinsics.a(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    public static boolean i(@Nullable String str) {
        return (str == null || new Regex("^[0-9]").c(str)) ? false : true;
    }

    @NotNull
    public static Intent j(@NotNull Uri uri) {
        Intent intentMakeMainSelectorActivity;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SchemaType schemaType = null;
        if (uri.getScheme() != null) {
            SchemaType.Companion companion = SchemaType.INSTANCE;
            String scheme = uri.getScheme();
            companion.getClass();
            for (SchemaType schemaType2 : SchemaType.values()) {
                if (n.j(schemaType2.text, scheme, true)) {
                    schemaType = schemaType2;
                    break;
                }
            }
        }
        if (schemaType == null) {
            schemaType = SchemaType.HTTP;
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!StringsKt.B(string, "://", false)) {
                uri = Uri.parse("http://" + uri);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            }
        }
        int i10 = a.f25602a[schemaType.ordinal()];
        if (i10 != 1) {
            intentMakeMainSelectorActivity = (i10 == 2 || i10 != 3) ? new Intent("android.intent.action.VIEW", uri) : new Intent("android.intent.action.VIEW", uri);
        } else {
            intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            Intrinsics.checkNotNullExpressionValue(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
            intentMakeMainSelectorActivity.setData(uri);
        }
        intentMakeMainSelectorActivity.addFlags(268435456);
        return intentMakeMainSelectorActivity;
    }

    @Keep
    public final boolean opaqueHasClass(@NotNull Class<?> _class) {
        Intrinsics.checkNotNullParameter(_class, "_class");
        return true;
    }
}
