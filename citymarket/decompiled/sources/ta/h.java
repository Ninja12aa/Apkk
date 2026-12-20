package ta;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class h implements sa.a {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f34272a = Uri.parse("content://com.android.badge/badge");

    @Override // sa.a
    public List a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // sa.a
    public void b(Context context, ComponentName componentName, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i10);
        context.getContentResolver().call(this.f34272a, "setAppBadgeCount", (String) null, bundle);
    }
}
