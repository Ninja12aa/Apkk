package p402z5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f38254a;

    public c(@NonNull Context context) {
        this.f38254a = context;
    }

    @NonNull
    public final ApplicationInfo a(int i10, @NonNull String str) {
        return this.f38254a.getPackageManager().getApplicationInfo(str, i10);
    }

    @NonNull
    public final PackageInfo b(int i10, @NonNull String str) {
        return this.f38254a.getPackageManager().getPackageInfo(str, i10);
    }

    public final boolean c() {
        int callingUid = Binder.getCallingUid();
        int iMyUid = Process.myUid();
        Context context = this.f38254a;
        if (callingUid == iMyUid) {
            return b.a(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
