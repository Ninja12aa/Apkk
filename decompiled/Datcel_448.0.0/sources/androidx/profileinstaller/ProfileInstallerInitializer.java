package androidx.profileinstaller;

import Q1.b;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import z5.C1563d;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // Q1.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // Q1.b
    public final Object b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: L1.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j9) {
                ProfileInstallerInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new f(applicationContext, 0), new Random().nextInt(Math.max(PipesIterator.DEFAULT_QUEUE_SIZE, 1)) + 5000);
            }
        });
        return new C1563d(10);
    }
}
