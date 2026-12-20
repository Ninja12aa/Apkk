package B0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final m f316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f317b;

    public c(@NonNull m mVar) {
        this.f316a = mVar;
        this.f317b = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }

    public c(@NonNull m mVar, @NonNull Handler handler) {
        this.f316a = mVar;
        this.f317b = handler;
    }

    public final void a(@NonNull j.a aVar) {
        int i10 = aVar.f341b;
        Handler handler = this.f317b;
        m mVar = this.f316a;
        if (i10 == 0) {
            handler.post(new a(this, mVar, aVar.f340a));
        } else {
            handler.post(new b(this, mVar, i10));
        }
    }
}
