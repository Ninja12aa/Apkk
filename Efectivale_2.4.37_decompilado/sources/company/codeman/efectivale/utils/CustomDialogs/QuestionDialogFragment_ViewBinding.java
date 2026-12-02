package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class QuestionDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private QuestionDialogFragment f11370b;

    @UiThread
    public QuestionDialogFragment_ViewBinding(QuestionDialogFragment questionDialogFragment, View view) {
        this.f11370b = questionDialogFragment;
        questionDialogFragment.tvQuestion = (EfectivaleTextView) a.c(view, R.id.tv_question, "field 'tvQuestion'", EfectivaleTextView.class);
        questionDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
        questionDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel, "field 'btnCancel'", EfectivaleButton.class);
    }
}
