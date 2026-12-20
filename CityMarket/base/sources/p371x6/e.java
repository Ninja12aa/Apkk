package p371x6;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f37376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f37377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f37378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f37379d;

    public e(d dVar, Context context, TextPaint textPaint, f fVar) {
        this.f37379d = dVar;
        this.f37376a = context;
        this.f37377b = textPaint;
        this.f37378c = fVar;
    }

    @Override // p371x6.f
    public final void a(int i10) {
        this.f37378c.a(i10);
    }

    @Override // p371x6.f
    public final void b(@NonNull Typeface typeface, boolean z10) {
        this.f37379d.g(this.f37376a, this.f37377b, typeface);
        this.f37378c.b(typeface, z10);
    }
}
