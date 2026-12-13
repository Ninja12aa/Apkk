package l4;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f14070a;

    public l(n nVar) {
        this.f14070a = nVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        n nVar = this.f14070a;
        if (nVar.f14080F == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = nVar.f14080F;
        k kVar = nVar.f14083I;
        if (editText != null) {
            editText.removeTextChangedListener(kVar);
            if (nVar.f14080F.getOnFocusChangeListener() == nVar.b().e()) {
                nVar.f14080F.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        nVar.f14080F = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(kVar);
        }
        nVar.b().m(nVar.f14080F);
        nVar.j(nVar.b());
    }
}
