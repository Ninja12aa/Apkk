package p145j2;

import android.content.Intent;
import android.content.pm.PackageManager;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CustomTabsPackage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class d extends Lambda implements Function1<String, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PackageManager f30526a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(PackageManager packageManager) {
        super(1);
        this.f30526a = packageManager;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService").setPackage(str);
        Intrinsics.checkNotNullExpressionValue(intent, "Intent(CustomTabsService…          .setPackage(it)");
        return Boolean.valueOf(this.f30526a.resolveService(intent, 0) != null);
    }
}
