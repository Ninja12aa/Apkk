package company.codeman.efectivale.navigations.home.mycardsfragment;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import com.google.android.material.appbar.AppBarLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.CustomWebView;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.ui.EfectivaleViewPager;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyCardFragment_ViewBinding implements Unbinder {
    private MyCardFragment target;

    @UiThread
    public MyCardFragment_ViewBinding(MyCardFragment myCardFragment, View view) {
        this.target = myCardFragment;
        myCardFragment.vpCards = (EfectivaleViewPager) n0.a.c(view, R.id.vp_cards, "field 'vpCards'", EfectivaleViewPager.class);
        myCardFragment.llIndicators = (LinearLayout) n0.a.c(view, R.id.ll_indicator, "field 'llIndicators'", LinearLayout.class);
        myCardFragment.rvDataCard = (RecyclerView) n0.a.c(view, R.id.rv_data_card, "field 'rvDataCard'", RecyclerView.class);
        myCardFragment.llDataCards = (LinearLayout) n0.a.c(view, R.id.ll_data_cards, "field 'llDataCards'", LinearLayout.class);
        myCardFragment.rlDataTerminos = (RelativeLayout) n0.a.c(view, R.id.rl_data_terminos, "field 'rlDataTerminos'", RelativeLayout.class);
        myCardFragment.popupScrollTerminos = (ScrollView) n0.a.c(view, R.id.popup_scroll_terminos, "field 'popupScrollTerminos'", ScrollView.class);
        myCardFragment.llDataTerminosWelcome = (RelativeLayout) n0.a.c(view, R.id.ll_data_terminos_welcome, "field 'llDataTerminosWelcome'", RelativeLayout.class);
        myCardFragment.imageBienvenida = (AppCompatImageView) n0.a.c(view, R.id.image_bienvenida, "field 'imageBienvenida'", AppCompatImageView.class);
        myCardFragment.rdRadioAcepto = (RadioButton) n0.a.c(view, R.id.radioAcepto, "field 'rdRadioAcepto'", RadioButton.class);
        myCardFragment.rdRadioNoAcepto = (RadioButton) n0.a.c(view, R.id.radioNoAcepto, "field 'rdRadioNoAcepto'", RadioButton.class);
        myCardFragment.tvTextNoAcepto = (EfectivaleTextView) n0.a.c(view, R.id.tv_text_no_acepto, "field 'tvTextNoAcepto'", EfectivaleTextView.class);
        myCardFragment.pdfViewTerminos = (CustomWebView) n0.a.c(view, R.id.webViewTerminos, "field 'pdfViewTerminos'", CustomWebView.class);
        myCardFragment.llDataCardsEmpty = (LinearLayout) n0.a.c(view, R.id.ll_data_empty_cards, "field 'llDataCardsEmpty'", LinearLayout.class);
        myCardFragment.btnAddCard = (Button) n0.a.c(view, R.id.btn_add_new_card, "field 'btnAddCard'", Button.class);
        myCardFragment.btnContinueTerminos = (Button) n0.a.c(view, R.id.btn_terminos_continuar, "field 'btnContinueTerminos'", Button.class);
        myCardFragment.btnCerrarBienvenida = (Button) n0.a.c(view, R.id.btn_cerrar_bienvenida, "field 'btnCerrarBienvenida'", Button.class);
        myCardFragment.rlMovementsFill = (RelativeLayout) n0.a.c(view, R.id.rl_movements_fill, "field 'rlMovementsFill'", RelativeLayout.class);
        myCardFragment.rlMovementsEmpty = (RelativeLayout) n0.a.c(view, R.id.rl_movements_empty, "field 'rlMovementsEmpty'", RelativeLayout.class);
        myCardFragment.swipeRefreshLayout = (SwipeRefreshLayout) n0.a.c(view, R.id.swipe_container, "field 'swipeRefreshLayout'", SwipeRefreshLayout.class);
        myCardFragment.img_encabezado_invitacion = (AppCompatImageView) n0.a.c(view, R.id.imgEncabezadoInvitacion, "field 'img_encabezado_invitacion'", AppCompatImageView.class);
        myCardFragment.imgFab = (ImageView) n0.a.c(view, R.id.fab, "field 'imgFab'", ImageView.class);
        myCardFragment.imgTitleWhatsapp = (EfectivaleTextView) n0.a.c(view, R.id.img_title_whatsapp, "field 'imgTitleWhatsapp'", EfectivaleTextView.class);
        myCardFragment.PopupContainer = (FrameLayout) n0.a.c(view, R.id.popup_container, "field 'PopupContainer'", FrameLayout.class);
        myCardFragment.PopupCloseButton = (ImageView) n0.a.c(view, R.id.popup_close_button, "field 'PopupCloseButton'", ImageView.class);
        myCardFragment.appbarLayout = (AppBarLayout) n0.a.c(view, R.id.appbar_layout, "field 'appbarLayout'", AppBarLayout.class);
        myCardFragment.viewPagerPromociones = (ViewPager2) n0.a.c(view, R.id.viewpager_promociones, "field 'viewPagerPromociones'", ViewPager2.class);
        myCardFragment.carouselIndicator = (LinearLayout) n0.a.c(view, R.id.carousel_indicator, "field 'carouselIndicator'", LinearLayout.class);
        myCardFragment.bannerFijo = (LinearLayout) n0.a.c(view, R.id.banner_fijo, "field 'bannerFijo'", LinearLayout.class);
        myCardFragment.rlbottomFixedBarContainer = (RelativeLayout) n0.a.c(view, R.id.rl_bottom_fixed_bar_container, "field 'rlbottomFixedBarContainer'", RelativeLayout.class);
        myCardFragment.bottomFixedBarContainer = (FrameLayout) n0.a.c(view, R.id.bottom_fixed_bar_container, "field 'bottomFixedBarContainer'", FrameLayout.class);
        myCardFragment.tvAllPromosTitle = (TextView) n0.a.c(view, R.id.tv_all_promos_title, "field 'tvAllPromosTitle'", TextView.class);
        myCardFragment.btnViewAllPromos = (LinearLayout) n0.a.c(view, R.id.btn_view_all_promos_layout, "field 'btnViewAllPromos'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        MyCardFragment myCardFragment = this.target;
        if (myCardFragment != null) {
            this.target = null;
            myCardFragment.vpCards = null;
            myCardFragment.llIndicators = null;
            myCardFragment.rvDataCard = null;
            myCardFragment.llDataCards = null;
            myCardFragment.rlDataTerminos = null;
            myCardFragment.popupScrollTerminos = null;
            myCardFragment.llDataTerminosWelcome = null;
            myCardFragment.imageBienvenida = null;
            myCardFragment.rdRadioAcepto = null;
            myCardFragment.rdRadioNoAcepto = null;
            myCardFragment.tvTextNoAcepto = null;
            myCardFragment.pdfViewTerminos = null;
            myCardFragment.llDataCardsEmpty = null;
            myCardFragment.btnAddCard = null;
            myCardFragment.btnContinueTerminos = null;
            myCardFragment.btnCerrarBienvenida = null;
            myCardFragment.rlMovementsFill = null;
            myCardFragment.rlMovementsEmpty = null;
            myCardFragment.swipeRefreshLayout = null;
            myCardFragment.img_encabezado_invitacion = null;
            myCardFragment.imgFab = null;
            myCardFragment.imgTitleWhatsapp = null;
            myCardFragment.PopupContainer = null;
            myCardFragment.PopupCloseButton = null;
            myCardFragment.appbarLayout = null;
            myCardFragment.viewPagerPromociones = null;
            myCardFragment.carouselIndicator = null;
            myCardFragment.bannerFijo = null;
            myCardFragment.rlbottomFixedBarContainer = null;
            myCardFragment.bottomFixedBarContainer = null;
            myCardFragment.tvAllPromosTitle = null;
            myCardFragment.btnViewAllPromos = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
