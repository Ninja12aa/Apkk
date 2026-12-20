package p253q;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f34576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f34577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34578c;

    public C(B b10, TextView textView, Typeface typeface, int i10) {
        this.f34576a = textView;
        this.f34577b = typeface;
        this.f34578c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34576a.setTypeface(this.f34577b, this.f34578c);
    }
}
