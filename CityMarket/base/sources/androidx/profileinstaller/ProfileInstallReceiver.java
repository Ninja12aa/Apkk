package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    public class a implements f.c {
        public a() {
        }

        @Override // androidx.profileinstaller.f.c
        public final void a(int i10, Serializable serializable) {
            f.f15436b.a(i10, serializable);
            ProfileInstallReceiver.this.setResultCode(i10);
        }

        @Override // androidx.profileinstaller.f.c
        public final void b() {
            f.f15436b.b();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, Intent intent) throws Throwable {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            f.b(context, new e(), new a(), true);
            return;
        }
        if (!"androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                a aVar = new a();
                Process.sendSignal(Process.myPid(), 10);
                aVar.a(12, null);
                return;
            } else {
                if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string = extras.getString("EXTRA_BENCHMARK_OPERATION");
                a aVar2 = new a();
                if (!"DROP_SHADER_CACHE".equals(string)) {
                    aVar2.a(16, null);
                    return;
                }
                if (androidx.profileinstaller.a.a(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                    aVar2.a(14, null);
                    return;
                } else {
                    aVar2.a(15, null);
                    return;
                }
            }
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            String string2 = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
            if (!"WRITE_SKIP_FILE".equals(string2)) {
                if ("DELETE_SKIP_FILE".equals(string2)) {
                    a aVar3 = new a();
                    f.a aVar4 = f.f15435a;
                    new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                    f.a aVar5 = f.f15435a;
                    aVar3.a(11, null);
                    return;
                }
                return;
            }
            a aVar6 = new a();
            f.a aVar7 = f.f15435a;
            try {
                f.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                f.a aVar8 = f.f15435a;
                aVar6.a(10, null);
            } catch (PackageManager.NameNotFoundException e10) {
                f.a aVar9 = f.f15435a;
                aVar6.a(7, e10);
            }
        }
    }
}
