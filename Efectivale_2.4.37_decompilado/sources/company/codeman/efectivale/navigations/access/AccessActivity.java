package company.codeman.efectivale.navigations.access;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.j;
import androidx.appcompat.app.a;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.onesignal.outcomes.OSOutcomeConstants;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.navigations.access.newpassword.NewPasswordFragment;
import company.codeman.efectivale.navigations.access.register.RegisterFragment;
import w4.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AccessActivity extends BaseActivityMVP<AccessModel, AccessView, d> {

    /* renamed from: b, reason: collision with root package name */
    private LoginFragment f11192b;

    @BindView
    ImageView btnBackArrow;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11193e = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends j {
        a(boolean z6) {
            super(z6);
        }

        @Override // androidx.activity.j
        public void handleOnBackPressed() {
            if (AccessActivity.this.getCurrentFragmentView(NewPasswordFragment.class)) {
                AccessActivity.this.finishAffinity();
                return;
            }
            if (AccessActivity.this.getCurrentFragmentView(RegisterFragment.class) && AccessActivity.this.f11193e) {
                AccessActivity.this.D();
                return;
            }
            setEnabled(false);
            AccessActivity.this.getOnBackPressedDispatcher().e();
            setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(DialogInterface dialogInterface, int i6) {
        dialogInterface.dismiss();
        getSupportFragmentManager().Z0();
    }

    private Fragment B(String str, String str2, String str3, String str4) {
        NewPasswordFragment newPasswordFragment = new NewPasswordFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_ID_USER_DEEP_LINK", str2);
        bundle.putString("ARG_ID_CARD_DEEP_LINK", str);
        bundle.putString("ARG_ACTIVATION_DEEP_LINK", str3);
        bundle.putString("ARG_TYPE_DEEP_LINK", str4);
        newPasswordFragment.setArguments(bundle);
        return newPasswordFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        new a.C0009a(this).l("¿Abandonar registro?").g("¿Estás seguro de que deseas salir? Podrás completar este registro solicitando un nuevo código a tu correo.").d(false).j("Aceptar", new DialogInterface.OnClickListener() { // from class: w4.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                AccessActivity.this.A(dialogInterface, i6);
            }
        }).h("Cancelar", new DialogInterface.OnClickListener() { // from class: w4.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                dialogInterface.dismiss();
            }
        }).n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initActivity$0(View view) {
        getOnBackPressedDispatcher().e();
    }

    private void y(Intent intent) {
        if (intent.getData() != null) {
            Uri data = intent.getData();
            startNextFragment(B(data.getQueryParameter("idCard"), data.getQueryParameter(OSOutcomeConstants.OUTCOME_ID), data.getQueryParameter("token"), data.getPathSegments().get(1)));
        }
    }

    public void C(boolean z6) {
        this.btnBackArrow.setVisibility(0);
        this.f11193e = z6;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        LoginFragment loginFragment = new LoginFragment();
        this.f11192b = loginFragment;
        return loginFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void hideSoftKeyboard() {
        getWindow().setSoftInputMode(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void initActivity(Bundle bundle) {
        super.initActivity(bundle);
        this.btnBackArrow.setOnClickListener(new View.OnClickListener() { // from class: w4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccessActivity.this.lambda$initActivity$0(view);
            }
        });
        getOnBackPressedDispatcher().b(this, new a(true));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        y(intent);
        super.onNewIntent(intent);
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public AccessModel createPresentationModel() {
        return AccessModel.getInstance();
    }

    public void z() {
        this.btnBackArrow.setVisibility(8);
    }
}
