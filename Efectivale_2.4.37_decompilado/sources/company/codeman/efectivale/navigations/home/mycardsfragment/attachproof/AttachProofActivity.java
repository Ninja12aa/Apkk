package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.base.BaseViewEmpty;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AttachProofActivity extends BaseActivityMVP<BaseModelEmpty, BaseViewEmpty, BasePresenterEmpty> {

    @BindView
    ImageView ivReturnView;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() != R.id.back_arrow) {
                return;
            }
            String string = AttachProofActivity.this.getString(R.string.label_cancel_upload_file);
            String string2 = AttachProofActivity.this.getString(R.string.action_acept);
            String string3 = AttachProofActivity.this.getString(R.string.action_cancels);
            AttachProofActivity attachProofActivity = AttachProofActivity.this;
            DialogBuilder.g(string, string2, string3, attachProofActivity, false, attachProofActivity.actionCancelBack);
        }
    };
    private DialogBuilder.AlertAction actionCancelBack = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofActivity.2
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            AttachProofActivity.this.finish();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        AttachProofFragment attachProofFragment = new AttachProofFragment();
        attachProofFragment.setArguments(getIntent().getExtras());
        return attachProofFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void initActivity(Bundle bundle) {
        super.initActivity(bundle);
        this.ivReturnView.setOnClickListener(this.onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i6, int i7, Intent intent) {
        List<Fragment> w02 = getSupportFragmentManager().w0();
        if (w02 != null) {
            for (Fragment fragment : w02) {
                if (fragment != null) {
                    fragment.onActivityResult(i6, i7, intent);
                }
            }
        }
        super.onActivityResult(i6, i7, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        DialogBuilder.g(getString(R.string.label_cancel_upload_file), getString(R.string.action_acept), getString(R.string.action_cancels), this, false, this.actionCancelBack);
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        List<Fragment> w02 = getSupportFragmentManager().w0();
        if (w02 != null) {
            for (Fragment fragment : w02) {
                if (fragment != null) {
                    fragment.onRequestPermissionsResult(i6, strArr, iArr);
                }
            }
        }
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
