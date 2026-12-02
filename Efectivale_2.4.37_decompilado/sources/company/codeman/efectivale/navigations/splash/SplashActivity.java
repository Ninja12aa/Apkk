package company.codeman.efectivale.navigations.splash;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SplashActivity extends BaseActivityMVP<BaseModelEmpty, SplashView, a5.a> implements SplashView {

    /* renamed from: b, reason: collision with root package name */
    private Timer f11351b;

    /* renamed from: e, reason: collision with root package name */
    private TimerTask f11352e;

    /* renamed from: f, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11353f = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ((a5.a) SplashActivity.this.getPresenter()).v();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements DialogBuilder.SimpleAlertAction {
        b() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public void OnAcept(DialogInterface dialogInterface, int i6) {
            String packageName = SplashActivity.this.getPackageName();
            try {
                SplashActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
            } catch (ActivityNotFoundException unused) {
                SplashActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            }
            SplashActivity.this.finish();
        }
    }

    private void t() {
        this.f11351b = new Timer();
        a aVar = new a();
        this.f11352e = aVar;
        this.f11351b.schedule(aVar, 2000L);
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_splash;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP, io.appflate.droidmvp.DroidMVPActivity, androidx.fragment.app.q, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!this.preferencesHelper.c("KEY_UUID")) {
            this.preferencesHelper.n("KEY_UUID", b5.b.e());
        }
        this.preferencesHelper.k("KEY_UPDATE_CARD", false);
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", false);
        t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity, androidx.appcompat.app.b, androidx.fragment.app.q, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.f11351b;
        if (timer != null) {
            timer.cancel();
            this.f11351b = null;
        }
    }

    @Override // company.codeman.efectivale.navigations.splash.SplashView
    public void onUpdateRequired() {
        DialogBuilder.b(getString(R.string.update_app), getString(R.string.action_accept), this, false, this.f11353f);
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        if (EfectivaleApplication.b() != null) {
            EfectivaleApplication.b().inject(this);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) SplashActivity.class);
        intent.addFlags(268468224);
        startActivity(intent);
        Runtime.getRuntime().exit(0);
    }

    @Override // company.codeman.efectivale.navigations.splash.SplashView
    public void startApp() {
        Intent intent;
        if (this.preferencesHelper.c("KEY_DATA_USER") && this.preferencesHelper.g("KEY_DATA_USER") != null) {
            intent = new Intent(this, (Class<?>) HomeActivity.class);
        } else {
            EfectivaleApplication.d().h(null);
            AdministratorCardsModel.getInstance().setGetCardsResponse(null);
            this.preferencesHelper.a("KEY_CARD_TYPES");
            intent = new Intent(this, (Class<?>) AccessActivity.class);
        }
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
