package p308t6;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import p371x6.d;
import p371x6.f;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f36164c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference<b> f36166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f36167f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f36162a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f36163b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36165d = true;

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public class a extends f {
        public a() {
        }

        @Override // p371x6.f
        public final void a(int i10) {
            q qVar = q.this;
            qVar.f36165d = true;
            b bVar = qVar.f36166e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // p371x6.f
        public final void b(@NonNull Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            q qVar = q.this;
            qVar.f36165d = true;
            b bVar = qVar.f36166e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public q(b bVar) {
        this.f36166e = new WeakReference<>(null);
        this.f36166e = new WeakReference<>(bVar);
    }

    public final float a(String str) {
        if (!this.f36165d) {
            return this.f36164c;
        }
        TextPaint textPaint = this.f36162a;
        this.f36164c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f36165d = false;
        return this.f36164c;
    }
}
