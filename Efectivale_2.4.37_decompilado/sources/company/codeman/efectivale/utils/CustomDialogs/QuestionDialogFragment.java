package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.QuestionDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class QuestionDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    /* renamed from: t, reason: collision with root package name */
    View.OnClickListener f11369t = new View.OnClickListener() { // from class: c5.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuestionDialogFragment.this.lambda$new$0(view);
        }
    };

    @BindView
    EfectivaleTextView tvQuestion;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept) {
            if (id != R.id.btn_cancel) {
                return;
            }
            p();
            return;
        }
        Toast.makeText(getActivity(), "Aceptar", 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_question, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvQuestion.setText(getArguments().getString("ARG_DIALOG_QUESTION"));
        this.btnAccept.setText(getArguments().getString("ARG_DIALOG_QUESTION_ACCEPT"));
        this.btnCancel.setText(getArguments().getString("ARG_DIALOG_QUESTION_CANCEL"));
        z(getArguments().getBoolean("ARG_DIALOG_IS_CANCELABLE"));
        this.btnAccept.setOnClickListener(this.f11369t);
        this.btnCancel.setOnClickListener(this.f11369t);
    }
}
