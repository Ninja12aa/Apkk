package company.codeman.efectivale.navigations.home;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.base.BaseViewEmpty;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ContactFragment extends BaseFragmentMVP<BaseModelEmpty, BaseViewEmpty, BasePresenterEmpty> {
    private static final int PHONE_CALL_PERMISSION_REQUEST_CODE = 5;

    @BindView
    LinearLayout llBalanceReportPhone;

    @BindView
    LinearLayout llHelpPhone;

    @BindView
    LinearLayout llServicesPhone;
    private String phoneToCall = "";
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContactFragment.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.ll_balance_report_phone) {
            if (id != R.id.ll_help_phone) {
                if (id != R.id.ll_services_phone) {
                    return;
                }
                this.phoneToCall = getString(R.string.label_efecticard_services_phone).replaceAll("[^\\d]", "");
                checkPermission();
                return;
            }
            this.phoneToCall = getString(R.string.label_efecticard_charges_phone).replaceAll("[^\\d]", "");
            checkPermission();
            return;
        }
        this.phoneToCall = getString(R.string.label_efecticard_balance_report_phone).replaceAll("[^\\d]", "");
        checkPermission();
    }

    protected void call(String str) {
        try {
            if (ContextCompat.a(requireContext(), "android.permission.CALL_PHONE") == 0) {
                Intent intent = new Intent("android.intent.action.CALL");
                intent.setData(Uri.parse("tel:+" + str));
                startActivity(intent);
                return;
            }
            startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + str)));
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    public void checkPermission() {
        if (ContextCompat.a(getActivity(), "android.permission.CALL_PHONE") == 0) {
            call(this.phoneToCall);
        } else {
            ActivityCompat.r(getActivity(), new String[]{"android.permission.CALL_PHONE"}, 5);
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_contact;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return "Contacto";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.llServicesPhone.setOnClickListener(this.onClickListener);
        this.llBalanceReportPhone.setOnClickListener(this.onClickListener);
        this.llHelpPhone.setOnClickListener(this.onClickListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i6, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i6 == 5) {
            if (iArr.length > 0 && iArr[0] == 0) {
                call(this.phoneToCall);
                return;
            }
            startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + this.phoneToCall)));
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    protected void sendEmail(String str) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        getActivity().startActivity(Intent.createChooser(intent, "Enviar Email mediante:"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
