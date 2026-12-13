package l4;

import J2.Q;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class v extends o {

    /* renamed from: e, reason: collision with root package name */
    public final int f14146e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f14147f;

    /* renamed from: g, reason: collision with root package name */
    public final Q f14148g;

    public v(n nVar, int i9) {
        super(nVar);
        this.f14146e = R.drawable.design_password_eye;
        this.f14148g = new Q(this, 5);
        if (i9 != 0) {
            this.f14146e = i9;
        }
    }

    @Override // l4.o
    public final void b() {
        q();
    }

    @Override // l4.o
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // l4.o
    public final int d() {
        return this.f14146e;
    }

    @Override // l4.o
    public final View.OnClickListener f() {
        return this.f14148g;
    }

    @Override // l4.o
    public final boolean k() {
        return true;
    }

    @Override // l4.o
    public final boolean l() {
        EditText editText = this.f14147f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // l4.o
    public final void m(EditText editText) {
        this.f14147f = editText;
        q();
    }

    @Override // l4.o
    public final void r() {
        EditText editText = this.f14147f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f14147f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // l4.o
    public final void s() {
        EditText editText = this.f14147f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
