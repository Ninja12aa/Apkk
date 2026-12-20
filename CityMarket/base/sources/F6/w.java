package F6;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: PasswordToggleEndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f2097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f2098g;

    public w(@NonNull com.google.android.material.textfield.a aVar, int i10) {
        super(aVar);
        this.f2096e = R.drawable.design_password_eye;
        this.f2098g = new a(this, 1);
        if (i10 != 0) {
            this.f2096e = i10;
        }
    }

    @Override // F6.q
    public final void b() {
        q();
    }

    @Override // F6.q
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // F6.q
    public final int d() {
        return this.f2096e;
    }

    @Override // F6.q
    public final View.OnClickListener f() {
        return this.f2098g;
    }

    @Override // F6.q
    public final boolean k() {
        return true;
    }

    @Override // F6.q
    public final boolean l() {
        EditText editText = this.f2097f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // F6.q
    public final void m(EditText editText) {
        this.f2097f = editText;
        q();
    }

    @Override // F6.q
    public final void r() {
        EditText editText = this.f2097f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f2097f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // F6.q
    public final void s() {
        EditText editText = this.f2097f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
