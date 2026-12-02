package company.codeman.efectivale.utils.CustomDialogs;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.BillingInformationDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BillingInformationDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnShared;

    /* renamed from: t, reason: collision with root package name */
    private DataUser f11359t;

    @BindView
    EfectivaleTextView tvAddress;

    @BindView
    EfectivaleTextView tvEmail;

    @BindView
    EfectivaleTextView tvNameCompany;

    @BindView
    EfectivaleTextView tvRFC;

    /* renamed from: u, reason: collision with root package name */
    private String f11360u;

    /* renamed from: v, reason: collision with root package name */
    private String f11361v;

    /* renamed from: w, reason: collision with root package name */
    private String f11362w;

    /* renamed from: x, reason: collision with root package name */
    private String f11363x;

    /* renamed from: y, reason: collision with root package name */
    private View.OnClickListener f11364y = new View.OnClickListener() { // from class: c5.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BillingInformationDialogFragment.this.lambda$new$0(view);
        }
    };

    public static BillingInformationDialogFragment E() {
        return new BillingInformationDialogFragment();
    }

    private void F() {
        String str = "Compañia: " + this.f11360u + "\nRFC: " + this.f11361v + "\nDireccion: " + this.f11362w + "\nCorreo: " + this.f11363x;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        startActivity(Intent.createChooser(intent, "Compartir por:"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept) {
            if (id != R.id.btn_shared) {
                return;
            }
            F();
            return;
        }
        p();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_show_billing_information, viewGroup);
        ButterKnife.b(this, inflate);
        z(false);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        DataUser dataUser = (DataUser) EfectivaleApplication.d().e().e("KEY_DATA_USER", DataUser.CREATOR);
        this.f11359t = dataUser;
        if (dataUser != null) {
            if (dataUser.getBillData().getCompanyName() != null) {
                String companyName = this.f11359t.getBillData().getCompanyName();
                this.f11360u = companyName;
                this.tvNameCompany.setText(companyName);
            }
            if (this.f11359t.getBillData().getRfc() != null) {
                String rfc = this.f11359t.getBillData().getRfc();
                this.f11361v = rfc;
                this.tvRFC.setText(rfc);
            }
            if (this.f11359t.getBillData().getCompanyAddress() != null) {
                String companyAddress = this.f11359t.getBillData().getCompanyAddress();
                this.f11362w = companyAddress;
                this.tvAddress.setText(companyAddress);
            }
            if (this.f11359t.getBillData().getProductMail() != null) {
                String productMail = this.f11359t.getBillData().getProductMail();
                this.f11363x = productMail;
                this.tvEmail.setText(productMail);
            }
        }
        this.btnAccept.setOnClickListener(this.f11364y);
        this.btnShared.setOnClickListener(this.f11364y);
    }
}
