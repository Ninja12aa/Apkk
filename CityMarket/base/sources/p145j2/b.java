package p145j2;

import android.content.pm.ResolveInfo;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CustomTabsPackage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Landroid/content/pm/ResolveInfo;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class b extends Lambda implements Function1<ResolveInfo, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30524a = new b();

    public b() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final String invoke(ResolveInfo resolveInfo) {
        ResolveInfo it = resolveInfo;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.activityInfo.packageName;
    }
}
