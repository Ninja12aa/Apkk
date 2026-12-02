package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.google.firebase.analytics.FirebaseAnalytics;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AllPromotionsActivity extends BaseActivityMVP<AllPromotionsModel, AllPromotionsView, AllPromotionsPresenter> implements AllPromotionsView {
    private AllPromotionsFragment allPromotionsFragment;
    private DataCards dataCards;

    @BindView
    ImageView ivReturnView;
    private FirebaseAnalytics mFirebaseAnalytics;
    private ProgressDialog progressDialog;
    private final String ubicacionClic = "todas_las_promociones";
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.promociones.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AllPromotionsActivity.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        if (view.getId() != R.id.back_arrow) {
            return;
        }
        onBackPressed();
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        this.allPromotionsFragment = new AllPromotionsFragment();
        this.mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        return this.allPromotionsFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void initActivity(Bundle bundle) {
        super.initActivity(bundle);
        this.ivReturnView.setOnClickListener(this.onClickListener);
    }

    public void logPromotionClick(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("item_id", str);
        bundle.putString("item_name", str2);
        bundle.putString("ubicacion_clic", "todas_las_promociones");
        this.mFirebaseAnalytics.a("select_content", bundle);
        Log.i("firebase registro", "Evento de promoción registrado: " + str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.q, android.app.Activity
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), this, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public AllPromotionsModel createPresentationModel() {
        AllPromotionsModel allPromotionsModel = AllPromotionsModel.getInstance();
        DataCards dataCards = (DataCards) getIntent().getParcelableExtra("ARG_DATA_CARD_MANAGEMENT");
        this.dataCards = dataCards;
        allPromotionsModel.setDataCards(dataCards);
        return allPromotionsModel;
    }
}
