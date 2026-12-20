package P4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalBrowserLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/ExternalBrowserLauncher;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "options", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsIntentOptions;", "createIntent", "Landroid/content/Intent;", "createIntent$flutter_custom_tabs_android_release", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static boolean a(@NotNull Context context, @NotNull Uri uri, @Nullable Q4.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        if (eVar != null) {
            Q4.a aVar = eVar.f6161k;
            if (aVar == null) {
                intent = null;
            } else {
                if (Intrinsics.a(aVar.f6121a, Boolean.TRUE)) {
                    Map<String, String> map = aVar.f6124d;
                    if (map != null) {
                        intent.putExtra("com.android.browser.headers", S4.a.a(map));
                    }
                } else {
                    intent = null;
                }
            }
        }
        if (intent == null) {
            return false;
        }
        intent.setData(uri);
        context.startActivity(intent);
        return true;
    }
}
