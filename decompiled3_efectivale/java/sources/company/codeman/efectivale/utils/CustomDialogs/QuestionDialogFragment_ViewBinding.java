package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class QuestionDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private QuestionDialogFragment f11367b;

    @UiThread
    public QuestionDialogFragment_ViewBinding(QuestionDialogFragment questionDialogFragment, View view) {
        this.f11367b = questionDialogFragment;
        questionDialogFragment.tvQuestion = (EfectivaleTextView) a.c(view, R.id.tv_question, "field 'tvQuestion'", EfectivaleTextView.class);
        questionDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
        questionDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel, "field 'btnCancel'", EfectivaleButton.class);
    }
}
