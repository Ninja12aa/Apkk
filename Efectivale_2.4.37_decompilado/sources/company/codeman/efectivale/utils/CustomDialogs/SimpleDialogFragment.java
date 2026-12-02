package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SimpleDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    /* renamed from: t, reason: collision with root package name */
    View.OnClickListener f11383t = new View.OnClickListener() { // from class: c5.g
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            view.getId();
        }
    };

    @BindView
    EfectivaleTextView tvText;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_simple, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvText.setText(getArguments().getString("ARG_DIALOG_TEXT"));
        z(getArguments().getBoolean("ARG_DIALOG_IS_CANCELABLE"));
        this.btnAccept.setOnClickListener(this.f11383t);
    }
}
