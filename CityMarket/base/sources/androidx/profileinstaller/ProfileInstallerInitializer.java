package androidx.profileinstaller;

import F6.m;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements p335v1.b<a> {

    public static class a {
    }

    @Override // p335v1.b
    @NonNull
    public final List<Class<? extends p335v1.b<?>>> a() {
        return Collections.emptyList();
    }

    @Override // p335v1.b
    @NonNull
    public final a b(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.profileinstaller.g
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.f15437a.getClass();
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new m(applicationContext, 18), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new a();
    }
}
