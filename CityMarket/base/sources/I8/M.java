package I8;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: classes3.dex */
public class M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final M f2981c = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2982a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2983b = AbstractC0635c.s();

    private M() {
    }

    @TargetApi(24)
    public final boolean a() {
        if (!this.f2982a) {
            Context context = this.f2983b;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService("user");
            this.f2982a = userManager != null ? userManager.isUserUnlocked() : false;
        }
        return this.f2982a;
    }
}
