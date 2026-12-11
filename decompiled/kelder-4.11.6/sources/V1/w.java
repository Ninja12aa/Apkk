package V1;

import H1.C0159p;
import N1.V;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.M;

/* loaded from: classes.dex */
public final class w extends V {

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f3520g0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public final String f3521f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(M context, String str, String customRedirectUri) {
        super(context, str);
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(customRedirectUri, "customRedirectUri");
        this.f3521f0 = customRedirectUri;
        this.f2616T = customRedirectUri;
    }

    @Override // N1.V
    public final Bundle c(String str) {
        String str2 = this.f3521f0;
        if (str2.length() <= 0 || !a5.o.o(str, str2)) {
            return super.c(str);
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            dismiss();
        } catch (Exception e6) {
            e(new C0159p("Failed to launch custom redirect: " + e6.getMessage(), -1, str));
        }
        return new Bundle();
    }
}
