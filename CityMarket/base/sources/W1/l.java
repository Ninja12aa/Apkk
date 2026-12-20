package W1;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PackageManagerHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8760a = androidx.work.l.g("PackageManagerHelper");

    private l() {
    }

    public static void a(@NonNull Context context, @NonNull Class<?> cls, boolean z10) {
        String str = f8760a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            androidx.work.l lVarE = androidx.work.l.e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z10 ? "enabled" : "disabled");
            lVarE.a(str, sb2.toString());
        } catch (Exception e10) {
            androidx.work.l lVarE2 = androidx.work.l.e();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z10 ? "enabled" : "disabled");
            lVarE2.b(str, sb3.toString(), e10);
        }
    }
}
