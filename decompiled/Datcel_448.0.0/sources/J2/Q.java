package J2;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3515b;

    public /* synthetic */ Q(Object obj, int i9) {
        this.f3514a = i9;
        this.f3515b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3514a) {
            case 0:
                Y this$0 = (Y) this.f3515b;
                kotlin.jvm.internal.k.f(this$0, "this$0");
                this$0.cancel();
                return;
            case 1:
                R2.i this$02 = (R2.i) this.f3515b;
                kotlin.jvm.internal.k.f(this$02, "this$0");
                this$02.f0();
                return;
            case 2:
                ((com.google.android.material.datepicker.l) this.f3515b).d0();
                throw null;
            case 3:
                l4.d dVar = (l4.d) this.f3515b;
                EditText editText = dVar.f14048i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                dVar.q();
                return;
            case 4:
                ((l4.j) this.f3515b).u();
                return;
            default:
                l4.v vVar = (l4.v) this.f3515b;
                EditText editText2 = vVar.f14147f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = vVar.f14147f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    vVar.f14147f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    vVar.f14147f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    vVar.f14147f.setSelection(selectionEnd);
                }
                vVar.q();
                return;
        }
    }
}
