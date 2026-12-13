package R2;

import J2.H;
import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class A extends H {

    /* renamed from: x, reason: collision with root package name */
    public final String f5711x;

    /* renamed from: y, reason: collision with root package name */
    public final String f5712y;

    /* renamed from: z, reason: collision with root package name */
    public final long f5713z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(Activity context, String str, String str2, String str3) {
        super(context, 65546, 65547, 20170411, str, null);
        kotlin.jvm.internal.k.f(context, "context");
        this.f5711x = str2;
        this.f5712y = str3;
        this.f5713z = 5000L;
    }

    @Override // J2.H
    public final void b(Bundle bundle) {
        bundle.putString("com.facebook.platform.extra.LOGGER_REF", this.f5711x);
        bundle.putString("com.facebook.platform.extra.GRAPH_API_VERSION", this.f5712y);
        bundle.putLong("com.facebook.platform.extra.EXTRA_TOAST_DURATION_MS", this.f5713z);
    }
}
