package p218nc;

import Ie.V;
import Je.j;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.medallia.digital.mobilesdk.W0;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import dev.fluttercommunity.plus.share.ShareSuccessManager;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.c;
import p156jd.e;
import p156jd.f;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0019\u001a\u00020\u0003H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020 J@\u0010!\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020 H\u0002J&\u0010(\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#H\u0002J\u0018\u0010,\u001a\u00020\u000b2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#H\u0002J\u0012\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u0011H\u0002J\b\u00101\u001a\u00020\u001bH\u0002J\u0010\u00102\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017¨\u00063"}, d2 = {"Ldev/fluttercommunity/plus/share/Share;", "", "context", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "manager", "Ldev/fluttercommunity/plus/share/ShareSuccessManager;", "<init>", "(Landroid/content/Context;Landroid/app/Activity;Ldev/fluttercommunity/plus/share/ShareSuccessManager;)V", "providerAuthority", "", "getProviderAuthority", "()Ljava/lang/String;", "providerAuthority$delegate", "Lkotlin/Lazy;", "shareCacheFolder", "Ljava/io/File;", "getShareCacheFolder", "()Ljava/io/File;", "immutabilityIntentFlags", "", "getImmutabilityIntentFlags", "()I", "immutabilityIntentFlags$delegate", "getContext", "setActivity", "", "share", "text", "subject", "withResult", "", "shareFiles", "paths", "", "mimeTypes", "startActivity", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "getUrisForPaths", "Ljava/util/ArrayList;", "Landroid/net/Uri;", "Lkotlin/collections/ArrayList;", "reduceMimeTypes", "getMimeTypeBase", "mimeType", "fileIsInShareCache", Constants.FILE, "clearShareCacheFolder", "copyToShareCacheFolder", "share_plus_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Activity f33726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ShareSuccessManager f33727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33729e;

    public b(@NotNull Context context, @Nullable Activity activity, @NotNull ShareSuccessManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f33725a = context;
        this.f33726b = activity;
        this.f33727c = manager;
        this.f33728d = m.b(new V(this, 11));
        this.f33729e = m.b(new j(20));
    }

    public static String b(String str) {
        if (str == null || !StringsKt.B(str, W0.f24417c, false)) {
            return "*";
        }
        String strSubstring = str.substring(0, StringsKt.F(str, W0.f24417c, 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final Context a() {
        Activity activity = this.f33726b;
        if (activity == null) {
            return this.f33725a;
        }
        Intrinsics.c(activity);
        return activity;
    }

    public final File c() {
        return new File(a().getCacheDir(), "share_plus");
    }

    public final void d(@NotNull String text, @Nullable String str, boolean z10) {
        Intent intentCreateChooser;
        Intrinsics.checkNotNullParameter(text, "text");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", text);
        if (str != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
        }
        if (z10) {
            Context context = this.f33725a;
            intentCreateChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) this.f33729e.getValue()).intValue() | 134217728).getIntentSender());
        } else {
            intentCreateChooser = Intent.createChooser(intent, null);
        }
        Intrinsics.c(intentCreateChooser);
        f(intentCreateChooser, z10);
    }

    public final void e(@NotNull List<String> paths, @Nullable List<String> list, @Nullable String str, @Nullable String str2, boolean z10) throws IOException {
        Intent intentCreateChooser;
        boolean zQ;
        Intrinsics.checkNotNullParameter(paths, "paths");
        File fileC = c();
        File[] fileArrListFiles = fileC.listFiles();
        if (fileC.exists() && fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
            fileC.delete();
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(paths.size());
        Iterator<T> it = paths.iterator();
        while (it.hasNext()) {
            File file2 = new File((String) it.next());
            try {
                String canonicalPath = file2.getCanonicalPath();
                Intrinsics.c(canonicalPath);
                String canonicalPath2 = c().getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                zQ = n.q(canonicalPath, canonicalPath2, false);
            } catch (IOException unused) {
                zQ = false;
            }
            if (zQ) {
                throw new IOException("Shared file can not be located in '" + c().getCanonicalPath() + '\'');
            }
            File fileC2 = c();
            if (!fileC2.exists()) {
                fileC2.mkdirs();
            }
            File target = new File(fileC2, file2.getName());
            Intrinsics.checkNotNullParameter(file2, "<this>");
            Intrinsics.checkNotNullParameter(target, "target");
            if (!file2.exists()) {
                throw new p156jd.m(file2, null, "The source file doesn't exist.", 2, null);
            }
            if (target.exists() && !target.delete()) {
                throw new e(file2, target, "Tried to overwrite the destination, but failed to delete it.");
            }
            if (!file2.isDirectory()) {
                File parentFile = target.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                    try {
                        p156jd.b.a(fileInputStream, fileOutputStream, Segment.SIZE);
                        Unit unit = Unit.f31176a;
                        c.a(fileOutputStream, null);
                        c.a(fileInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        c.a(fileInputStream, th3);
                        throw th4;
                    }
                }
            } else if (!target.mkdirs()) {
                throw new f(file2, target, "Failed to create target directory.");
            }
            arrayList.add(p270r0.b.c(a(), 0, (String) this.f33728d.getValue()).b(target));
        }
        Intent intent = new Intent();
        if (arrayList.isEmpty()) {
            if (!(str == null || StringsKt.G(str))) {
                d(str, str2, z10);
                return;
            }
        }
        String str3 = "*/*";
        if (arrayList.size() == 1) {
            List<String> list2 = list;
            str3 = list2 == null || list2.isEmpty() ? "*/*" : (String) CollectionsKt.I(list);
            intent.setAction("android.intent.action.SEND");
            intent.setType(str3);
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) CollectionsKt.I(arrayList));
        } else {
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            if (!(list != null ? list.isEmpty() : true)) {
                Intrinsics.c(list);
                if (list.size() != 1) {
                    String str4 = (String) CollectionsKt.I(list);
                    int iF = p.f(list);
                    if (1 > iF) {
                        str3 = str4;
                        break;
                    }
                    int i10 = 1;
                    while (true) {
                        if (!Intrinsics.a(str4, list.get(i10))) {
                            if (!Intrinsics.a(b(str4), b(list.get(i10)))) {
                                break;
                            }
                            str4 = b(list.get(i10)) + "/*";
                        }
                        if (i10 == iF) {
                            str3 = str4;
                            break;
                        }
                        i10++;
                    }
                } else {
                    str3 = (String) CollectionsKt.I(list);
                }
            }
            intent.setType(str3);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        }
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        if (str2 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        intent.addFlags(1);
        if (z10) {
            Context context = this.f33725a;
            intentCreateChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) this.f33729e.getValue()).intValue() | 134217728).getIntentSender());
        } else {
            intentCreateChooser = Intent.createChooser(intent, null);
        }
        List<ResolveInfo> listQueryIntentActivities = a().getPackageManager().queryIntentActivities(intentCreateChooser, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<T> it2 = listQueryIntentActivities.iterator();
        while (it2.hasNext()) {
            String str5 = ((ResolveInfo) it2.next()).activityInfo.packageName;
            Iterator<? extends Parcelable> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a().grantUriPermission(str5, (Uri) it3.next(), 3);
            }
        }
        Intrinsics.c(intentCreateChooser);
        f(intentCreateChooser, z10);
    }

    public final void f(Intent intent, boolean z10) {
        MethodChannel.Result result;
        Activity activity = this.f33726b;
        if (activity != null) {
            if (z10) {
                activity.startActivityForResult(intent, 22643);
                return;
            } else {
                activity.startActivity(intent);
                return;
            }
        }
        intent.addFlags(268435456);
        if (z10) {
            ShareSuccessManager shareSuccessManager = this.f33727c;
            if (shareSuccessManager.f26611b.compareAndSet(false, true) && (result = shareSuccessManager.f26610a) != null) {
                result.success("dev.fluttercommunity.plus/share/unavailable");
                shareSuccessManager.f26610a = null;
            }
        }
        this.f33725a.startActivity(intent);
    }
}
