package company.codeman.efectivale.navigations.home;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.activity.j;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.SearchView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.google.android.material.navigation.NavigationView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.base.User;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.home.MyProfile.MyProfileFragment;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardActivity;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsFragment;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel;
import company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment;
import company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralFragment;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.TermsAndConditionsProgramFragment;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class HomeActivity extends BaseActivityMVP<HomeModel, HomeView, HomePresenter> implements HomeView {
    private static final long DIAS_ESPERA_PERMISO_NOTIFICACIONES = 604800000;
    private static final String KEY_PERMISO_NOTIFICACIONES_POSPUESTO = "KEY_PERMISO_NOTIFICACIONES_POSPUESTO";
    private static final int REQUEST_CODE_PERMISO_NOTIFICACIONES = 7100;
    public MenuItem MysearchView;
    private AdministratorCardsFragment administratorCardsFragment;

    @BindView
    ImageView btnMenuLateral;
    private int cardManagementType;

    @BindView
    DrawerLayout drawerLayout;
    private boolean isActiveFilter;

    @BindView
    ImageView ivAboutNav;

    @BindView
    ImageView ivAddCard;

    @BindView
    ImageView ivCardNav;

    @BindView
    ImageView ivContactNav;

    @BindView
    ImageView ivExitNav;

    @BindView
    ImageView ivImagotipoHome;

    @BindView
    ImageView ivProfileNav;

    @BindView
    LinearLayout llAboutNav;

    @BindView
    LinearLayout llCardNav;

    @BindView
    LinearLayout llContacNav;

    @BindView
    LinearLayout llExitNav;

    @BindView
    LinearLayout llProfileNav;
    private MyCardFragment myCardFragment;

    @BindView
    NavigationView navigationView;
    private ProgressDialog progressDialog;
    public SearchView searchView;

    @BindView
    Spinner spinnerCardTypeAdmin;
    private String titleImageCard;

    @BindView
    EfectivaleTextView tvAboutNav;

    @BindView
    EfectivaleTextView tvCardNav;

    @BindView
    EfectivaleTextView tvContactNav;

    @BindView
    EfectivaleTextView tvCurrentVersion;

    @BindView
    EfectivaleTextView tvExitNav;

    @BindView
    EfectivaleTextView tvNoticePrivacy;

    @BindView
    EfectivaleTextView tvProfileNav;

    @BindView
    EfectivaleTextView tvTerminosCondiciones;
    private boolean isLongPressActive = false;
    private int tapCount = 0;
    private Handler handler = new Handler();
    private int currentSpinnerPosition = -1;
    private int cerditoClickCount = 0;
    private long lastCerditoClickTime = 0;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.iv_add_card /* 2131362262 */:
                    HomeActivity.this.startActivityForResult(new Intent(HomeActivity.this, (Class<?>) AddNewCardActivity.class), 10001);
                    return;
                case R.id.lateral_menu /* 2131362301 */:
                    if (HomeActivity.this.drawerLayout.C(8388611)) {
                        HomeActivity.this.drawerLayout.d(8388613);
                        return;
                    } else {
                        HomeActivity.this.drawerLayout.J(8388611);
                        return;
                    }
                case R.id.ll_about_nav /* 2131362335 */:
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(HomeActivity.this.getString(R.string.link_about)));
                    HomeActivity.this.startActivity(intent);
                    return;
                case R.id.ll_card_nav /* 2131362353 */:
                    HomeActivity.this.drawerLayout.h();
                    HomeActivity homeActivity = HomeActivity.this;
                    homeActivity.changeColorItem(homeActivity.tvCardNav, homeActivity.ivCardNav, 2131230989);
                    if (EfectivaleApplication.d().c().getUser().getUserType() == 2) {
                        HomeActivity.this.changeFragment(new MyCardFragment(), "TAG_FRAGMENT_MY_CARD");
                        return;
                    } else {
                        if (EfectivaleApplication.d().c().getUser().getUserType() == 1) {
                            HomeActivity.this.changeFragment(new AdministratorCardsFragment(), "TAG_FRAGMENT_ADMINISTRATIONR_CARDS");
                            return;
                        }
                        return;
                    }
                case R.id.ll_contact_nav /* 2131362364 */:
                    HomeActivity.this.drawerLayout.h();
                    HomeActivity homeActivity2 = HomeActivity.this;
                    homeActivity2.changeColorItem(homeActivity2.tvContactNav, homeActivity2.ivContactNav, 2131230992);
                    HomeActivity.this.changeFragment(new ContactFragment(), "TAG_FRAGMENT_CONTACT");
                    return;
                case R.id.ll_exit_nav /* 2131362412 */:
                    String string = HomeActivity.this.getString(R.string.label_sign_off_question);
                    String string2 = HomeActivity.this.getString(R.string.action_acept);
                    String string3 = HomeActivity.this.getString(R.string.action_cancels);
                    HomeActivity homeActivity3 = HomeActivity.this;
                    DialogBuilder.f(string, string2, string3, homeActivity3, false, homeActivity3.actionSignout);
                    return;
                case R.id.ll_profile_nav /* 2131362432 */:
                    HomeActivity.this.drawerLayout.h();
                    HomeActivity homeActivity4 = HomeActivity.this;
                    homeActivity4.changeColorItem(homeActivity4.tvProfileNav, homeActivity4.ivProfileNav, 2131230991);
                    HomeActivity.this.changeFragment(new MyProfileFragment(), "TAG_FRAGMENT_MY_PROFILE");
                    return;
                case R.id.tv_notice_privacy /* 2131362983 */:
                    HomeActivity.this.ivAddCard.setVisibility(8);
                    HomeActivity.this.resetChangeColorItems();
                    HomeActivity.this.changeMenu(false);
                    HomeActivity.this.drawerLayout.h();
                    WebViewGeneralFragment webViewGeneralFragment = new WebViewGeneralFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("ARG_TYPE_WEB_VIEW", 1);
                    webViewGeneralFragment.setArguments(bundle);
                    HomeActivity.this.changeFragment(webViewGeneralFragment, "TAG_FRAGMENT_NOTICE_PRIVACY");
                    return;
                case R.id.tv_terminos_condiciones /* 2131363002 */:
                    HomeActivity.this.changeFragment(new TermsAndConditionsProgramFragment(1, "", ""), "TAG_FRAGMENT_TERMS_CONDITIONS");
                    HomeActivity.this.drawerLayout.h();
                    return;
                default:
                    return;
            }
        }
    };
    private DialogBuilder.AlertAction actionSignout = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.5
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((HomePresenter) HomeActivity.this.getPresenter()).signout(true);
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };
    private AdapterView.OnItemSelectedListener onItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.6
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            if (HomeActivity.this.currentSpinnerPosition != i6) {
                HomeActivity.this.currentSpinnerPosition = i6;
                if (HomeActivity.this.administratorCardsFragment == null) {
                    return;
                }
                ((BaseActivityMVP) HomeActivity.this).preferencesHelper.n("KEY_LAST_SPINNER_POS", String.valueOf(i6));
                String obj = adapterView.getItemAtPosition(i6).toString();
                if (obj.equals(HomeActivity.this.getString(R.string.label_spinner_fuel))) {
                    HomeActivity.this.cardManagementType = 2;
                    HomeActivity.this.administratorCardsFragment.selectCardType(2);
                } else if (obj.equals(HomeActivity.this.getString(R.string.label_spinner_corporate))) {
                    HomeActivity.this.cardManagementType = 3;
                    HomeActivity.this.administratorCardsFragment.selectCardType(3);
                }
                HomeActivity.this.invalidateOptionsMenu();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    };
    private SearchView.OnQueryTextListener onQueryTextListener = new SearchView.OnQueryTextListener() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.7
        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            HomeActivity.this.administratorCardsFragment.searchCard(str);
            return false;
        }
    };
    private SearchView.OnCloseListener onCloseListener = new SearchView.OnCloseListener() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.8
        @Override // androidx.appcompat.widget.SearchView.OnCloseListener
        public boolean onClose() {
            HomeActivity.this.spinnerCardTypeAdmin.setVisibility(0);
            HomeActivity.this.administratorCardsFragment.closeSearch();
            return false;
        }
    };
    private View.OnClickListener onSearchClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomeActivity.this.spinnerCardTypeAdmin.setVisibility(8);
        }
    };

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class ViewHolder {

        @BindView
        ImageView ivProfile;

        @BindView
        EfectivaleTextView tvGoodDay;

        @BindView
        EfectivaleTextView tvUserName;

        public ViewHolder(View view) {
            ButterKnife.b(this, view);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class ViewHolder_ViewBinding implements Unbinder {
        private ViewHolder target;

        @UiThread
        public ViewHolder_ViewBinding(ViewHolder viewHolder, View view) {
            this.target = viewHolder;
            viewHolder.ivProfile = (ImageView) n0.a.c(view, R.id.iv_profile, "field 'ivProfile'", ImageView.class);
            viewHolder.tvGoodDay = (EfectivaleTextView) n0.a.c(view, R.id.tv_day_good, "field 'tvGoodDay'", EfectivaleTextView.class);
            viewHolder.tvUserName = (EfectivaleTextView) n0.a.c(view, R.id.tv_name_user, "field 'tvUserName'", EfectivaleTextView.class);
        }

        @CallSuper
        public void unbind() {
            ViewHolder viewHolder = this.target;
            if (viewHolder != null) {
                this.target = null;
                viewHolder.ivProfile = null;
                viewHolder.tvGoodDay = null;
                viewHolder.tvUserName = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeColorItem(EfectivaleTextView efectivaleTextView, ImageView imageView, int i6) {
        this.ivAddCard.setVisibility(8);
        changeMenu(false);
        headerBehaviour(false);
        resetChangeColorItems();
        DataUser c7 = EfectivaleApplication.d().c();
        if (i6 == 2131230989) {
            if (c7 != null && c7.getUser() != null) {
                int userType = c7.getUser().getUserType();
                if (userType == 2) {
                    this.ivAddCard.setVisibility(0);
                } else if (userType == 1) {
                    changeMenu(true);
                    headerBehaviour(true);
                }
            } else {
                Log.e("HomeActivity", "El usuario es nulo en changeColorItem");
            }
        }
        efectivaleTextView.setTextColor(ContextCompat.c(this, R.color.rouge));
        imageView.setImageResource(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeFragment(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment j02 = supportFragmentManager.j0(R.id.container);
        if (j02 == null || !str.equals(j02.getTag())) {
            h0 p6 = supportFragmentManager.p();
            p6.r(4099);
            Fragment k02 = supportFragmentManager.k0(str);
            if (k02 == null) {
                p6.p(R.id.container, fragment, str);
                p6.g(str);
            } else {
                p6.p(R.id.container, k02, str);
                fragment = k02;
            }
            p6.i();
            supportFragmentManager.g0();
            if (EfectivaleApplication.d().c() != null && EfectivaleApplication.d().c().getUser() != null && EfectivaleApplication.d().c().getUser().getUserType() == 2 && (fragment instanceof MyCardFragment)) {
                ((MyCardFragment) fragment).setPreviousPosition();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeMenu(boolean z6) {
        this.isActiveFilter = z6;
        invalidateOptionsMenu();
    }

    private void handleCerditoLogic(ImageView imageView) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastCerditoClickTime > 500) {
            this.cerditoClickCount = 0;
        }
        this.lastCerditoClickTime = currentTimeMillis;
        int i6 = this.cerditoClickCount + 1;
        this.cerditoClickCount = i6;
        if (i6 == 3) {
            imageView.setImageResource(R.drawable.cerditoperfil);
            this.cerditoClickCount = 0;
        }
    }

    private void headerBehaviour(boolean z6) {
        this.isActiveFilter = z6;
        if (z6) {
            this.spinnerCardTypeAdmin.setVisibility(0);
            this.ivImagotipoHome.setVisibility(8);
        } else {
            this.spinnerCardTypeAdmin.setVisibility(8);
            this.ivImagotipoHome.setVisibility(0);
        }
    }

    private void initSpinner(final List<String> list) {
        new Handler().postDelayed(new Runnable() { // from class: company.codeman.efectivale.navigations.home.f
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity.this.lambda$initSpinner$4(list);
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initActivity$0() {
        this.isLongPressActive = false;
        Log.e("EasterEgg", "🔒 Bóveda cerrada por tiempo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initActivity$1(ViewHolder viewHolder) {
        this.isLongPressActive = true;
        this.tapCount = 0;
        Log.e("EasterEgg", "🔓 ¡Bóveda abierta! Mantuvo el dedo 3 segundos.");
        Vibrator vibrator = (Vibrator) viewHolder.ivProfile.getContext().getSystemService("vibrator");
        if (vibrator != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
            } else {
                vibrator.vibrate(100L);
            }
        }
        this.handler.removeCallbacksAndMessages(null);
        this.handler.postDelayed(new Runnable() { // from class: company.codeman.efectivale.navigations.home.b
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity.this.lambda$initActivity$0();
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initActivity$3(ViewHolder viewHolder, View view) {
        if (this.isLongPressActive) {
            Log.i("EasterEgg", "¡Clic de Changuito!");
            int i6 = this.tapCount + 1;
            this.tapCount = i6;
            if (i6 == 2) {
                viewHolder.ivProfile.setImageResource(R.drawable.changoperfil);
                this.isLongPressActive = false;
                return;
            }
            return;
        }
        Log.i("EasterEgg", "¡Clic de Cerdito!");
        handleCerditoLogic(viewHolder.ivProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpinner$4(List list) {
        int i6;
        this.spinnerCardTypeAdmin.setAdapter((SpinnerAdapter) new d5.a(this, R.layout.item_spinner_card_type_administrator, list));
        String g6 = this.preferencesHelper.g("KEY_LAST_SPINNER_POS");
        if (g6 != null && !g6.isEmpty()) {
            i6 = Integer.parseInt(g6);
        } else {
            i6 = 0;
        }
        this.currentSpinnerPosition = i6;
        if (i6 < list.size()) {
            String str = (String) list.get(i6);
            if (str.equals(getString(R.string.label_spinner_fuel))) {
                this.cardManagementType = 2;
            } else if (str.equals(getString(R.string.label_spinner_corporate))) {
                this.cardManagementType = 3;
            }
            this.spinnerCardTypeAdmin.setSelection(i6, false);
        }
        this.spinnerCardTypeAdmin.setOnItemSelectedListener(this.onItemSelectedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetChangeColorItems() {
        this.ivCardNav.setImageResource(2131230951);
        this.ivProfileNav.setImageResource(2131230953);
        this.ivExitNav.setImageResource(2131230952);
        this.ivAboutNav.setImageResource(2131230950);
        this.ivContactNav.setImageResource(2131230954);
        this.tvCardNav.setTextColor(ContextCompat.c(this, R.color.default_text));
        this.tvProfileNav.setTextColor(ContextCompat.c(this, R.color.default_text));
        this.tvExitNav.setTextColor(ContextCompat.c(this, R.color.default_text));
        this.tvAboutNav.setTextColor(ContextCompat.c(this, R.color.default_text));
        this.tvContactNav.setTextColor(ContextCompat.c(this, R.color.default_text));
    }

    private void solicitarPermisoNotificaciones() {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            String g6 = this.preferencesHelper.g(KEY_PERMISO_NOTIFICACIONES_POSPUESTO);
            if (g6 != null && !g6.isEmpty()) {
                try {
                    if (System.currentTimeMillis() - Long.parseLong(g6) < DIAS_ESPERA_PERMISO_NOTIFICACIONES) {
                        return;
                    }
                } catch (NumberFormatException unused) {
                }
            }
            DialogBuilder.f(getString(R.string.label_permiso_notificaciones), getString(R.string.action_activar), getString(R.string.action_ahora_no), this, false, new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.3
                @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
                public void NegativeMethod(DialogInterface dialogInterface, int i6) {
                    ((BaseActivityMVP) HomeActivity.this).preferencesHelper.n(HomeActivity.KEY_PERMISO_NOTIFICACIONES_POSPUESTO, String.valueOf(System.currentTimeMillis()));
                    dialogInterface.dismiss();
                }

                @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
                public void PositiveMethod(DialogInterface dialogInterface, int i6) {
                    ActivityCompat.r(HomeActivity.this, new String[]{"android.permission.POST_NOTIFICATIONS"}, HomeActivity.REQUEST_CODE_PERMISO_NOTIFICACIONES);
                }

                @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
                public void onCancel() {
                }
            });
        }
    }

    private void updateNavigationUI(Fragment fragment) {
        if (!(fragment instanceof MyCardFragment) && !(fragment instanceof AdministratorCardsFragment)) {
            if (fragment instanceof MyProfileFragment) {
                changeColorItem(this.tvProfileNav, this.ivProfileNav, 2131230991);
                return;
            }
            if (fragment instanceof ContactFragment) {
                changeColorItem(this.tvContactNav, this.ivContactNav, 2131230992);
                return;
            } else {
                if ((fragment instanceof WebViewGeneralFragment) && "TAG_FRAGMENT_ABOUT_EFECTIVALE".equals(fragment.getTag())) {
                    changeColorItem(this.tvAboutNav, this.ivAboutNav, 2131230988);
                    return;
                }
                return;
            }
        }
        changeColorItem(this.tvCardNav, this.ivCardNav, 2131230989);
    }

    public static /* synthetic */ boolean w(Handler handler, Runnable runnable, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            handler.removeCallbacks(runnable);
            if (motionEvent.getEventTime() - motionEvent.getDownTime() < 500) {
                view.performClick();
            }
            return true;
        }
        handler.postDelayed(runnable, 3000L);
        return true;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        User user;
        getOnBackPressedDispatcher().b(this, new j(true) { // from class: company.codeman.efectivale.navigations.home.HomeActivity.1
            private long lastClickTime = 0;

            @Override // androidx.activity.j
            public void handleOnBackPressed() {
                if (SystemClock.elapsedRealtime() - this.lastClickTime >= 500) {
                    this.lastClickTime = SystemClock.elapsedRealtime();
                    if (HomeActivity.this.drawerLayout.C(8388611)) {
                        HomeActivity.this.drawerLayout.h();
                        return;
                    }
                    FragmentManager supportFragmentManager = HomeActivity.this.getSupportFragmentManager();
                    if (!supportFragmentManager.R0() && !HomeActivity.this.isFinishing() && !HomeActivity.this.isDestroyed() && ((BaseActivityMVP) HomeActivity.this).backPressedEnabled) {
                        Fragment k02 = supportFragmentManager.k0("TAG_FRAGMENT_MY_CARD");
                        if (k02 != null && k02.isVisible()) {
                            HomeActivity.this.moveTaskToBack(true);
                        } else if (supportFragmentManager.r0() > 0) {
                            supportFragmentManager.Z0();
                        } else {
                            HomeActivity.this.finish();
                        }
                    }
                }
            }
        });
        EfectivaleApplication d6 = EfectivaleApplication.d();
        DataUser c7 = d6.c();
        if (c7 != null) {
            user = c7.getUser();
        } else {
            user = null;
        }
        if (user == null) {
            d6.e().a("KEY_DATA_USER");
            AdministratorCardsModel.getInstance().setGetCardsResponse(null);
            startActivity(new Intent(this, (Class<?>) AccessActivity.class));
            finish();
            return null;
        }
        int userType = user.getUserType();
        if (userType == 2) {
            this.titleImageCard = getString(R.string.label_my_cards);
            this.isActiveFilter = false;
            MyCardFragment myCardFragment = new MyCardFragment();
            this.myCardFragment = myCardFragment;
            changeFragment(myCardFragment, "TAG_FRAGMENT_MY_CARD");
        } else if (userType == 1) {
            this.titleImageCard = getString(R.string.label_my_cards_admin);
            this.isActiveFilter = true;
            AdministratorCardsFragment administratorCardsFragment = new AdministratorCardsFragment();
            this.administratorCardsFragment = administratorCardsFragment;
            changeFragment(administratorCardsFragment, "TAG_FRAGMENT_ADMINISTRATIONR_CARDS");
        }
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_home;
    }

    public void hideAddCard() {
        this.ivAddCard.setVisibility(8);
    }

    @Override // company.codeman.efectivale.navigations.home.HomeView
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    @SuppressLint({"ClickableViewAccessibility"})
    public void initActivity(Bundle bundle) {
        String g6;
        super.initActivity(bundle);
        View g7 = this.navigationView.g(0);
        this.tvCurrentVersion.setText(String.format("v%s", "2.4.38"));
        View findViewById = g7.findViewById(R.id.ll_container_header_content);
        g7.setClickable(false);
        if (findViewById != null) {
            findViewById.setClickable(false);
        }
        final ViewHolder viewHolder = new ViewHolder(g7);
        viewHolder.tvGoodDay.setText(b5.a.a(this));
        if (EfectivaleApplication.d().c() != null && EfectivaleApplication.d().c().getUser() != null) {
            viewHolder.tvUserName.setText(EfectivaleApplication.d().c().getUser().getName());
            this.preferencesHelper.n("KEY_NAME_INICIO", EfectivaleApplication.d().c().getUser().getName());
            int userType = EfectivaleApplication.d().c().getUser().getUserType();
            if (userType == 1) {
                headerBehaviour(true);
                this.ivAddCard.setVisibility(8);
                if ((HomeModel.getInstance().getCardTypes() == null || HomeModel.getInstance().getCardTypes().isEmpty()) && (g6 = this.preferencesHelper.g("KEY_CARD_TYPES")) != null && !g6.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : g6.split(",")) {
                        if (str != null && !str.trim().isEmpty()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(str.trim())));
                        }
                    }
                    HomeModel.getInstance().setCardTypes(arrayList);
                }
                if (HomeModel.getInstance().getCardTypes() != null && !HomeModel.getInstance().getCardTypes().isEmpty()) {
                    ((HomePresenter) getPresenter()).initArray();
                }
            } else if (userType == 2) {
                headerBehaviour(false);
                this.ivAddCard.setVisibility(0);
            }
        }
        this.tvCardNav.setText(this.titleImageCard);
        changeColorItem(this.tvCardNav, this.ivCardNav, 2131230989);
        this.btnMenuLateral.setOnClickListener(this.onClickListener);
        this.ivAddCard.setOnClickListener(this.onClickListener);
        this.tvNoticePrivacy.setOnClickListener(this.onClickListener);
        this.tvTerminosCondiciones.setOnClickListener(this.onClickListener);
        SpannableString spannableString = new SpannableString(this.tvNoticePrivacy.getText());
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        this.tvNoticePrivacy.setText(spannableString);
        SpannableString spannableString2 = new SpannableString(this.tvTerminosCondiciones.getText());
        spannableString2.setSpan(new UnderlineSpan(), 0, spannableString2.length(), 0);
        this.tvTerminosCondiciones.setText(spannableString2);
        this.llCardNav.setOnClickListener(this.onClickListener);
        this.llProfileNav.setOnClickListener(this.onClickListener);
        this.llExitNav.setOnClickListener(this.onClickListener);
        this.llAboutNav.setOnClickListener(this.onClickListener);
        this.llContacNav.setOnClickListener(this.onClickListener);
        g7.setClickable(false);
        this.navigationView.setClickable(true);
        viewHolder.ivProfile.setClickable(true);
        viewHolder.ivProfile.setFocusable(true);
        viewHolder.ivProfile.setLongClickable(true);
        final Handler handler = new Handler();
        final Runnable runnable = new Runnable() { // from class: company.codeman.efectivale.navigations.home.c
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity.this.lambda$initActivity$1(viewHolder);
            }
        };
        viewHolder.ivProfile.setOnTouchListener(new View.OnTouchListener() { // from class: company.codeman.efectivale.navigations.home.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HomeActivity.w(handler, runnable, view, motionEvent);
            }
        });
        viewHolder.ivProfile.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.this.lambda$initActivity$3(viewHolder, view);
            }
        });
        this.drawerLayout.a(new DrawerLayout.f() { // from class: company.codeman.efectivale.navigations.home.HomeActivity.2
            @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(View view) {
                super.onDrawerClosed(view);
                viewHolder.ivProfile.setImageResource(2131230865);
                HomeActivity.this.isLongPressActive = false;
                HomeActivity.this.tapCount = 0;
                HomeActivity.this.cerditoClickCount = 0;
            }
        });
        if (bundle == null) {
            solicitarPermisoNotificaciones();
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_filter, menu);
        if (((HomePresenter) getPresenter()).getPresentationModel() != null) {
            switch (((HomePresenter) getPresenter()).getPresentationModel().getFilterSelected()) {
                case 1:
                    menu.findItem(R.id.filter_with_balance_request).setChecked(true);
                    break;
                case 2:
                    menu.findItem(R.id.filter_without_balance_request).setChecked(true);
                    break;
                case 3:
                    menu.findItem(R.id.filter_all_chip).setChecked(true);
                    break;
                case 4:
                    menu.findItem(R.id.filter_only_chip).setChecked(true);
                    break;
                case 5:
                    menu.findItem(R.id.filter_only_dg).setChecked(true);
                    break;
                case 6:
                    menu.findItem(R.id.filter_only_tag_plus).setChecked(true);
                    break;
                default:
                    menu.findItem(R.id.filter_all).setChecked(true);
                    break;
            }
        }
        MenuItem findItem = menu.findItem(R.id.search_card);
        this.MysearchView = findItem;
        SearchView searchView = (SearchView) findItem.getActionView();
        this.searchView = searchView;
        ((TextView) searchView.findViewById(R.id.search_src_text)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(16)});
        return this.isActiveFilter;
    }

    @Override // company.codeman.efectivale.navigations.home.HomeView
    public void onErrorSignout(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.HomeView
    public void onInitSpinner(List<String> list) {
        initSpinner(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseActivityMVP, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            switch (itemId) {
                case R.id.filter_all /* 2131362156 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(0);
                    this.administratorCardsFragment.viewAllData();
                    return true;
                case R.id.filter_all_chip /* 2131362157 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(3);
                    this.administratorCardsFragment.viewAllGAS();
                    return true;
                case R.id.filter_only_chip /* 2131362158 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(4);
                    this.administratorCardsFragment.viewOnlyChip();
                    return true;
                case R.id.filter_only_dg /* 2131362159 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(5);
                    this.administratorCardsFragment.viewOnlyDigital();
                    return true;
                case R.id.filter_only_tag_plus /* 2131362160 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(6);
                    this.administratorCardsFragment.viewOnlyTag();
                    return true;
                case R.id.filter_with_balance_request /* 2131362161 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(1);
                    this.administratorCardsFragment.viewOnlyWithBalanceRequest();
                    return true;
                case R.id.filter_without_balance_request /* 2131362162 */:
                    menuItem.setChecked(true);
                    ((HomePresenter) getPresenter()).getPresentationModel().setFilterSelected(2);
                    this.administratorCardsFragment.viewOnlyWithoutBalanceRequest();
                    return true;
                default:
                    return super.onOptionsItemSelected(menuItem);
            }
        }
        if (this.drawerLayout.C(8388611)) {
            this.drawerLayout.d(8388613);
        } else {
            this.drawerLayout.J(8388611);
        }
        return true;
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

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItem;
        this.MysearchView = menu.findItem(R.id.search_card);
        if ((getSupportFragmentManager().j0(R.id.container) instanceof AdministratorCardsFragment) && (menuItem = this.MysearchView) != null) {
            menuItem.setVisible(true);
        }
        int i6 = this.cardManagementType;
        if (i6 != 2) {
            if (i6 != 3) {
                return true;
            }
            menu.findItem(R.id.filter).setVisible(false);
            MenuItem menuItem2 = this.MysearchView;
            if (menuItem2 != null) {
                SearchView searchView = (SearchView) menuItem2.getActionView();
                this.searchView = searchView;
                searchView.b0("50625416", false);
                this.searchView.setOnQueryTextListener(this.onQueryTextListener);
                this.searchView.setOnCloseListener(this.onCloseListener);
                this.searchView.setOnSearchClickListener(this.onSearchClickListener);
                this.searchView.setInputType(1);
            }
            return true;
        }
        menu.findItem(R.id.filter).setVisible(false);
        menu.findItem(R.id.filter_all).setVisible(false);
        menu.findItem(R.id.filter_with_balance_request).setVisible(false);
        menu.findItem(R.id.filter_without_balance_request).setVisible(false);
        menu.findItem(R.id.filter_all_chip).setChecked(false);
        menu.findItem(R.id.filter_all_chip).setVisible(false);
        menu.findItem(R.id.filter_only_chip).setVisible(false);
        menu.findItem(R.id.filter_only_dg).setVisible(false);
        menu.findItem(R.id.filter_only_tag_plus).setVisible(false);
        MenuItem menuItem3 = this.MysearchView;
        if (menuItem3 != null) {
            SearchView searchView2 = (SearchView) menuItem3.getActionView();
            this.searchView = searchView2;
            searchView2.setQueryHint(getString(R.string.hint_search_cards));
            this.searchView.setOnQueryTextListener(this.onQueryTextListener);
            this.searchView.setOnCloseListener(this.onCloseListener);
            this.searchView.setOnSearchClickListener(this.onSearchClickListener);
            this.searchView.setInputType(1);
        }
        return true;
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

    @Override // company.codeman.efectivale.navigations.home.HomeView
    public void onSuccessSignout(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            EfectivaleApplication.d().e().a("KEY_DATA_USER");
            this.preferencesHelper.a("KEY_CARD_TYPES");
            this.preferencesHelper.a("KEY_LAST_SPINNER_POS");
            AdministratorCardsModel.getInstance().setGetCardsResponse(null);
            Intent intent = new Intent(this, (Class<?>) AccessActivity.class);
            intent.addFlags(268468224);
            startActivity(intent);
            finish();
            return;
        }
        new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    public void showAddCard() {
        this.ivAddCard.setVisibility(0);
    }

    @Override // company.codeman.efectivale.navigations.home.HomeView
    public void showLoading(boolean z6) {
        String string = getString(R.string.loading_wait_moment);
        if (z6) {
            string = getString(R.string.closing_session);
        }
        this.progressDialog = DialogBuilder.e(string, this, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public HomeModel createPresentationModel() {
        return HomeModel.getInstance();
    }
}
