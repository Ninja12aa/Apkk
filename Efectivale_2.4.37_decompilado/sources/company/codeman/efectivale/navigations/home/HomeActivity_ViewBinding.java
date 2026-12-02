package company.codeman.efectivale.navigations.home;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.drawerlayout.widget.DrawerLayout;
import butterknife.Unbinder;
import com.google.android.material.navigation.NavigationView;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class HomeActivity_ViewBinding implements Unbinder {
    private HomeActivity target;

    @UiThread
    public HomeActivity_ViewBinding(HomeActivity homeActivity) {
        this(homeActivity, homeActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        HomeActivity homeActivity = this.target;
        if (homeActivity != null) {
            this.target = null;
            homeActivity.drawerLayout = null;
            homeActivity.navigationView = null;
            homeActivity.btnMenuLateral = null;
            homeActivity.ivAddCard = null;
            homeActivity.llCardNav = null;
            homeActivity.ivCardNav = null;
            homeActivity.tvCardNav = null;
            homeActivity.llProfileNav = null;
            homeActivity.ivProfileNav = null;
            homeActivity.tvProfileNav = null;
            homeActivity.llExitNav = null;
            homeActivity.ivExitNav = null;
            homeActivity.tvExitNav = null;
            homeActivity.llAboutNav = null;
            homeActivity.ivAboutNav = null;
            homeActivity.tvAboutNav = null;
            homeActivity.llContacNav = null;
            homeActivity.ivContactNav = null;
            homeActivity.tvContactNav = null;
            homeActivity.tvNoticePrivacy = null;
            homeActivity.tvTerminosCondiciones = null;
            homeActivity.tvCurrentVersion = null;
            homeActivity.spinnerCardTypeAdmin = null;
            homeActivity.ivImagotipoHome = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public HomeActivity_ViewBinding(HomeActivity homeActivity, View view) {
        this.target = homeActivity;
        homeActivity.drawerLayout = (DrawerLayout) n0.a.c(view, R.id.drawer_layout, "field 'drawerLayout'", DrawerLayout.class);
        homeActivity.navigationView = (NavigationView) n0.a.c(view, R.id.nav_view, "field 'navigationView'", NavigationView.class);
        homeActivity.btnMenuLateral = (ImageView) n0.a.c(view, R.id.lateral_menu, "field 'btnMenuLateral'", ImageView.class);
        homeActivity.ivAddCard = (ImageView) n0.a.c(view, R.id.iv_add_card, "field 'ivAddCard'", ImageView.class);
        homeActivity.llCardNav = (LinearLayout) n0.a.c(view, R.id.ll_card_nav, "field 'llCardNav'", LinearLayout.class);
        homeActivity.ivCardNav = (ImageView) n0.a.c(view, R.id.iv_card_nav, "field 'ivCardNav'", ImageView.class);
        homeActivity.tvCardNav = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_nav, "field 'tvCardNav'", EfectivaleTextView.class);
        homeActivity.llProfileNav = (LinearLayout) n0.a.c(view, R.id.ll_profile_nav, "field 'llProfileNav'", LinearLayout.class);
        homeActivity.ivProfileNav = (ImageView) n0.a.c(view, R.id.iv_profile_nav, "field 'ivProfileNav'", ImageView.class);
        homeActivity.tvProfileNav = (EfectivaleTextView) n0.a.c(view, R.id.tv_profile_nav, "field 'tvProfileNav'", EfectivaleTextView.class);
        homeActivity.llExitNav = (LinearLayout) n0.a.c(view, R.id.ll_exit_nav, "field 'llExitNav'", LinearLayout.class);
        homeActivity.ivExitNav = (ImageView) n0.a.c(view, R.id.iv_exit_nav, "field 'ivExitNav'", ImageView.class);
        homeActivity.tvExitNav = (EfectivaleTextView) n0.a.c(view, R.id.tv_exit_nav, "field 'tvExitNav'", EfectivaleTextView.class);
        homeActivity.llAboutNav = (LinearLayout) n0.a.c(view, R.id.ll_about_nav, "field 'llAboutNav'", LinearLayout.class);
        homeActivity.ivAboutNav = (ImageView) n0.a.c(view, R.id.iv_about_nav, "field 'ivAboutNav'", ImageView.class);
        homeActivity.tvAboutNav = (EfectivaleTextView) n0.a.c(view, R.id.tv_about_nav, "field 'tvAboutNav'", EfectivaleTextView.class);
        homeActivity.llContacNav = (LinearLayout) n0.a.c(view, R.id.ll_contact_nav, "field 'llContacNav'", LinearLayout.class);
        homeActivity.ivContactNav = (ImageView) n0.a.c(view, R.id.iv_contact_nav, "field 'ivContactNav'", ImageView.class);
        homeActivity.tvContactNav = (EfectivaleTextView) n0.a.c(view, R.id.tv_contact_nav, "field 'tvContactNav'", EfectivaleTextView.class);
        homeActivity.tvNoticePrivacy = (EfectivaleTextView) n0.a.c(view, R.id.tv_notice_privacy, "field 'tvNoticePrivacy'", EfectivaleTextView.class);
        homeActivity.tvTerminosCondiciones = (EfectivaleTextView) n0.a.c(view, R.id.tv_terminos_condiciones, "field 'tvTerminosCondiciones'", EfectivaleTextView.class);
        homeActivity.tvCurrentVersion = (EfectivaleTextView) n0.a.c(view, R.id.tv_current_version, "field 'tvCurrentVersion'", EfectivaleTextView.class);
        homeActivity.spinnerCardTypeAdmin = (Spinner) n0.a.c(view, R.id.spinner_card_type_admin, "field 'spinnerCardTypeAdmin'", Spinner.class);
        homeActivity.ivImagotipoHome = (ImageView) n0.a.c(view, R.id.iv_imagotipo_home, "field 'ivImagotipoHome'", ImageView.class);
    }
}
