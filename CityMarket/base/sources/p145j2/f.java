package p145j2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.Intrinsics;
import p252pe.e;
import p252pe.t;

/* JADX INFO: compiled from: CustomTabsPackageProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lj2/f;", "", "", "", "packages", "<init>", "(Ljava/util/Set;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "launcher_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Set<String> f30529a;

    public f(@NotNull Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Set setB;
        Intrinsics.checkNotNullParameter(context, "context");
        e.f30527a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentAddCategory = new Intent("android.intent.action.VIEW", Uri.parse("http://")).addCategory("android.intent.category.BROWSABLE");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "Intent(ACTION_VIEW, Uri.…ntent.CATEGORY_BROWSABLE)");
        PackageManager pm = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(pm, "pm");
        if (Build.VERSION.SDK_INT >= 33) {
            listQueryIntentActivities = pm.queryIntentActivities(intentAddCategory, PackageManager.ResolveInfoFlags.of(131072));
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "{\n            pm.queryIn…)\n            )\n        }");
        } else {
            listQueryIntentActivities = pm.queryIntentActivities(intentAddCategory, 131072);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "{\n            pm.queryIn…s(intent, flag)\n        }");
        }
        e eVarH = t.h(t.h(t.k(CollectionsKt.A(listQueryIntentActivities), b.f30524a), c.f30525a), new d(pm));
        Intrinsics.checkNotNullParameter(eVarH, "<this>");
        e.a aVar = new e.a(eVarH);
        if (aVar.hasNext()) {
            Object next = aVar.next();
            if (aVar.hasNext()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(next);
                while (aVar.hasNext()) {
                    linkedHashSet.add(aVar.next());
                }
                setB = linkedHashSet;
            } else {
                setB = M.b(next);
            }
        } else {
            setB = EmptySet.f31178a;
        }
        this((Set<String>) setB);
    }

    public f(@NotNull Set<String> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.f30529a = packages;
        if (packages == null || !packages.isEmpty()) {
            for (String str : packages) {
                e.f30527a.getClass();
                if (e.f30528b.contains(str)) {
                    throw new IllegalArgumentException("Packages must not contain any Chrome packages.");
                }
            }
        }
    }
}
