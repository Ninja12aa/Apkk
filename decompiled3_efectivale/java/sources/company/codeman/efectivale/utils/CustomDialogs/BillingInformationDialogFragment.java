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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class BillingInformationDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnShared;

    /* renamed from: t, reason: collision with root package name */
    private DataUser f11356t;

    @BindView
    EfectivaleTextView tvAddress;

    @BindView
    EfectivaleTextView tvEmail;

    @BindView
    EfectivaleTextView tvNameCompany;

    @BindView
    EfectivaleTextView tvRFC;

    /* renamed from: u, reason: collision with root package name */
    private String f11357u;

    /* renamed from: v, reason: collision with root package name */
    private String f11358v;

    /* renamed from: w, reason: collision with root package name */
    private String f11359w;

    /* renamed from: x, reason: collision with root package name */
    private String f11360x;

    /* renamed from: y, reason: collision with root package name */
    private View.OnClickListener f11361y = new View.OnClickListener() { // from class: c5.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BillingInformationDialogFragment.this.lambda$new$0(view);
        }
    };

    public static BillingInformationDialogFragment E() {
        return new BillingInformationDialogFragment();
    }

    private void F() {
        String str = "Compañia: " + this.f11357u + "\nRFC: " + this.f11358v + "\nDireccion: " + this.f11359w + "\nCorreo: " + this.f11360x;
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
        this.f11356t = dataUser;
        if (dataUser != null) {
            if (dataUser.getBillData().getCompanyName() != null) {
                String companyName = this.f11356t.getBillData().getCompanyName();
                this.f11357u = companyName;
                this.tvNameCompany.setText(companyName);
            }
            if (this.f11356t.getBillData().getRfc() != null) {
                String rfc = this.f11356t.getBillData().getRfc();
                this.f11358v = rfc;
                this.tvRFC.setText(rfc);
            }
            if (this.f11356t.getBillData().getCompanyAddress() != null) {
                String companyAddress = this.f11356t.getBillData().getCompanyAddress();
                this.f11359w = companyAddress;
                this.tvAddress.setText(companyAddress);
            }
            if (this.f11356t.getBillData().getProductMail() != null) {
                String productMail = this.f11356t.getBillData().getProductMail();
                this.f11360x = productMail;
                this.tvEmail.setText(productMail);
            }
        }
        this.btnAccept.setOnClickListener(this.f11361y);
        this.btnShared.setOnClickListener(this.f11361y);
    }
}
