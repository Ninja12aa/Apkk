package p297sb;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
public final /* synthetic */ class t extends C2986p implements Function0<f.a> {
    public t(Object obj) {
        super(0, obj, s.class, "installationIdFlag", "installationIdFlag()Lcom/onesignal/notifications/internal/registration/impl/FCMTokenProvider$InstallationIdFlag;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final f.a invoke() {
        String string;
        Object obj;
        s sVar = (s) this.receiver;
        int i10 = s.f35937m;
        sVar.getClass();
        AndroidUtils androidUtils = AndroidUtils.f25600a;
        Context contextF = sVar.f35938e.f();
        androidUtils.getClass();
        Bundle bundleC = AndroidUtils.c(contextF);
        boolean z10 = bundleC != null ? bundleC.getBoolean("firebase_messaging_installation_id_enabled") : false;
        if (bundleC == null || (obj = bundleC.get("firebase_messaging_installation_id_enabled")) == null || (string = obj.toString()) == null) {
            string = "not set";
        }
        return new f.a(z10, string);
    }
}
