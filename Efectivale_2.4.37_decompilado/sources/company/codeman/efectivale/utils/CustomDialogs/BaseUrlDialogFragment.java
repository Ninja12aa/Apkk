package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.BaseUrlDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BaseUrlDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    @BindView
    CheckBox cbDesarrollo;

    @BindView
    CheckBox cbJuan;

    @BindView
    CheckBox cbLuis;

    @BindView
    EfectivaleEditText etBaseUrl;

    /* renamed from: t, reason: collision with root package name */
    View.OnClickListener f11357t = new View.OnClickListener() { // from class: c5.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseUrlDialogFragment.this.lambda$new$0(view);
        }
    };

    @BindView
    EfectivaleTextView tvBaseUrl;

    public static BaseUrlDialogFragment E() {
        return new BaseUrlDialogFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept_base_url) {
            if (id != R.id.btn_cancel_base_url) {
                return;
            }
            p();
            return;
        }
        if (this.cbDesarrollo.isChecked()) {
            EfectivaleApplication.d().e().n("KEY_BASE_URL", this.cbDesarrollo.getText().toString());
        } else if (this.cbJuan.isChecked()) {
            EfectivaleApplication.d().e().n("KEY_BASE_URL", this.cbJuan.getText().toString());
        } else if (this.cbLuis.isChecked()) {
            EfectivaleApplication.d().e().n("KEY_BASE_URL", this.cbLuis.getText().toString());
        } else {
            EfectivaleApplication.d().e().n("KEY_BASE_URL", this.etBaseUrl.getText().toString());
        }
        p();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.base_url, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.btnAccept.setText(getString(R.string.action_accept));
        this.btnCancel.setText(getString(R.string.action_cancel));
        z(false);
        this.tvBaseUrl.setText("http://" + EfectivaleApplication.d().e().g("KEY_BASE_URL") + "/Efectivale-WS/rest/");
        this.btnAccept.setOnClickListener(this.f11357t);
        this.btnCancel.setOnClickListener(this.f11357t);
    }
}
