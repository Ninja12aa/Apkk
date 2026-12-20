package F6;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f2046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.textfield.a f2047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f2049d;

    public q(@NonNull com.google.android.material.textfield.a aVar) {
        this.f2046a = aVar.f20396a;
        this.f2047b = aVar;
        this.f2048c = aVar.getContext();
        this.f2049d = aVar.f20402g;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public F0.b h() {
        return null;
    }

    public boolean i(int i10) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof o;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(@NonNull F0.h hVar) {
    }

    public void o(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z10) {
    }

    public final void q() {
        this.f2047b.f(false);
    }

    public void r() {
    }

    public void s() {
    }
}
