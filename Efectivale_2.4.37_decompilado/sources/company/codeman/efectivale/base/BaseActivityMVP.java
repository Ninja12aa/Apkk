package company.codeman.efectivale.base;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.j;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.w;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import b5.f;
import butterknife.ButterKnife;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import io.appflate.droidmvp.DroidMVPActivity;
import io.appflate.droidmvp.DroidMVPPresenter;
import io.appflate.droidmvp.DroidMVPView;
import java.util.List;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class BaseActivityMVP<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> extends DroidMVPActivity<M, V, P> {
    protected boolean backPressedEnabled = true;
    private long lastClickTime = 0;

    @Inject
    protected f preferencesHelper;

    @Inject
    P presenter;
    protected Toolbar toolbar;

    private void initFragment() {
        Fragment initialFragment = getInitialFragment();
        if (initialFragment != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.p().b(R.id.container, initialFragment).i();
            supportFragmentManager.g0();
        }
    }

    public static /* synthetic */ WindowInsetsCompat p(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.g(WindowInsetsCompat.Type.d()).f2750b, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    private void statusBarNavigationBar() {
        w.b(getWindow(), false);
        getWindow().setStatusBarColor(ContextCompat.c(this, R.color.colorPrimaryDark));
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    protected P createPresenter() {
        return this.presenter;
    }

    public void disableBackPressed() {
        this.backPressedEnabled = false;
    }

    public void enebleBackPressed() {
        this.backPressedEnabled = true;
    }

    public Fragment getCurrentFragment(Class<? extends Fragment> cls) {
        List<Fragment> w02 = getSupportFragmentManager().w0();
        if (w02 == null) {
            return null;
        }
        for (Fragment fragment : w02) {
            if (fragment != null && fragment.isVisible() && fragment.getClass().getName().equals(cls.getName())) {
                return fragment;
            }
        }
        return null;
    }

    public boolean getCurrentFragmentView(Class<? extends Fragment> cls) {
        List<Fragment> w02 = getSupportFragmentManager().w0();
        if (w02 != null) {
            for (Fragment fragment : w02) {
                if (fragment != null && fragment.isVisible() && fragment.getClass().getName().equals(cls.getName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    protected abstract int getGradient();

    protected abstract Fragment getInitialFragment();

    protected abstract int getLayout();

    public void hideNavigationIconBack() {
        getSupportActionBar().s(false);
    }

    public void hideSoftKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public void hideToolbar() {
        getSupportActionBar().k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity, androidx.fragment.app.q, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        statusBarNavigationBar();
        setContentView(getLayout());
        ButterKnife.a(this);
        getOnBackPressedDispatcher().b(this, new j(true) { // from class: company.codeman.efectivale.base.BaseActivityMVP.1
            @Override // androidx.activity.j
            public void handleOnBackPressed() {
                if (SystemClock.elapsedRealtime() - BaseActivityMVP.this.lastClickTime >= 500) {
                    BaseActivityMVP.this.lastClickTime = SystemClock.elapsedRealtime();
                    FragmentManager supportFragmentManager = BaseActivityMVP.this.getSupportFragmentManager();
                    if (!supportFragmentManager.R0() && !BaseActivityMVP.this.isFinishing() && !BaseActivityMVP.this.isDestroyed() && BaseActivityMVP.this.backPressedEnabled) {
                        if (supportFragmentManager.r0() > 0) {
                            supportFragmentManager.Z0();
                        } else {
                            BaseActivityMVP.this.finish();
                        }
                    }
                }
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.toolbar = toolbar;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            this.toolbar.setTitleTextColor(-1);
            ViewCompat.C0(this.toolbar, new OnApplyWindowInsetsListener() { // from class: company.codeman.efectivale.base.a
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BaseActivityMVP.p(view, windowInsetsCompat);
                }
            });
        }
        if (bundle == null) {
            initFragment();
        }
        initActivity(bundle);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.q, android.app.Activity
    public void onResume() {
        super.onResume();
        EfectivaleApplication.d().g(this);
    }

    public void replaceNextFragment(Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.p().o(R.id.container, fragment).i();
        supportFragmentManager.g0();
    }

    public void setTitleActionBar(String str) {
        getSupportActionBar().u(str);
    }

    public void showNavigationIconBack() {
        this.toolbar.setNavigationIcon(2131230960);
        getSupportActionBar().s(true);
    }

    public void showSoftKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && inputMethodManager != null) {
            inputMethodManager.showSoftInput(currentFocus, 1);
        }
    }

    public void showToolbar() {
        getSupportActionBar().w();
    }

    public void startNextFragment(Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.p().o(R.id.container, fragment).r(4099).g(null).i();
        supportFragmentManager.g0();
    }

    public Fragment getCurrentFragment() {
        return getSupportFragmentManager().j0(R.id.container);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initActivity(Bundle bundle) {
    }
}
