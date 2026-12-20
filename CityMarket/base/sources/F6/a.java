package F6;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f2006b;

    public /* synthetic */ a(q qVar, int i10) {
        this.f2005a = i10;
        this.f2006b = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2005a) {
            case 0:
                f fVar = (f) this.f2006b;
                EditText editText = fVar.f2016i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    fVar.q();
                    break;
                }
                break;
            default:
                w wVar = (w) this.f2006b;
                EditText editText2 = wVar.f2097f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = wVar.f2097f;
                    if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        wVar.f2097f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        wVar.f2097f.setTransformationMethod(null);
                    }
                    if (selectionEnd >= 0) {
                        wVar.f2097f.setSelection(selectionEnd);
                    }
                    wVar.q();
                    break;
                }
                break;
        }
    }
}
