package B0;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f313b;

    public a(c cVar, m mVar, Typeface typeface) {
        this.f312a = mVar;
        this.f313b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f312a.b(this.f313b);
    }
}
