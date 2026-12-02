package company.codeman.efectivale.navigations.home.mycardsfragment;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.BannerPromocionesAdapter;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.RecyclerViewAdapterDataCard;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.ViewPagerAdapterCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.OnClickCameraListener;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones;
import company.codeman.efectivale.navigations.home.mycardsfragment.promociones.AllPromotionsActivity;
import company.codeman.efectivale.ui.CustomWebView;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.ui.EfectivaleViewPager;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyCardFragment extends BaseFragmentMVP<MyCardModel, MyCardView, MyCardPresenter> implements MyCardView, OnClickCameraListener, BannerPromocionesAdapter.OnPromocionClickListener {
    private static final String PREF_KEY_PROMO_ACTIVE = "PREF_KEY_PROMO_ACTIVE";
    private static final Log log = LogFactory.getLog(MyCardFragment.class);

    @BindView
    ImageView PopupCloseButton;

    @BindView
    FrameLayout PopupContainer;
    private ViewPagerAdapterCards adapterCards;
    private RecyclerViewAdapterDataCard adapterDataCard;
    private FirebaseAnalytics analytics;

    @BindView
    AppBarLayout appbarLayout;
    private Runnable autoScrollRunnable;

    @BindView
    LinearLayout bannerFijo;

    @BindView
    FrameLayout bottomFixedBarContainer;

    @BindView
    Button btnAddCard;

    @BindView
    Button btnCerrarBienvenida;

    @BindView
    Button btnContinueTerminos;

    @BindView
    LinearLayout btnViewAllPromos;

    @BindView
    LinearLayout carouselIndicator;
    private int curretCard;
    private ImageView[] dots;

    @BindView
    AppCompatImageView imageBienvenida;

    @BindView
    ImageView imgFab;

    @BindView
    EfectivaleTextView imgTitleWhatsapp;

    @BindView
    AppCompatImageView img_encabezado_invitacion;
    private boolean isRefresh;

    @BindView
    LinearLayout llDataCards;

    @BindView
    LinearLayout llDataCardsEmpty;

    @BindView
    RelativeLayout llDataTerminosWelcome;

    @BindView
    LinearLayout llIndicators;

    @BindView
    CustomWebView pdfViewTerminos;

    @BindView
    ScrollView popupScrollTerminos;
    private ProgressDialog progressDialog;

    @BindView
    RadioButton rdRadioAcepto;

    @BindView
    RadioButton rdRadioNoAcepto;

    @BindView
    RelativeLayout rlDataTerminos;

    @BindView
    RelativeLayout rlMovementsEmpty;

    @BindView
    RelativeLayout rlMovementsFill;

    @BindView
    RelativeLayout rlbottomFixedBarContainer;

    @BindView
    RecyclerView rvDataCard;

    @BindView
    SwipeRefreshLayout swipeRefreshLayout;
    private List<DataTransactionsCard> transactions;

    @BindView
    TextView tvAllPromosTitle;

    @BindView
    EfectivaleTextView tvTextNoAcepto;
    private int typeCard;

    @BindView
    ViewPager2 viewPagerPromociones;

    @BindView
    EfectivaleViewPager vpCards;
    int windowheight;
    int windowwidth;
    private boolean isProgramShowing = false;
    private int previousPosition = 0;
    private boolean cambioProgramatico = false;
    DataCards dtCard = null;
    private int muestraMSG = 1;
    int tipoPrograma = 0;
    private final int AUTO_PROMO_SCROLL_TIME = 4000;
    private int currentPromoPosition = 0;
    private Handler autoScrollHandler = new Handler();
    private final View.OnTouchListener whatsappTouchListener = new View.OnTouchListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.2
        float startX;

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    return false;
                }
                if (motionEvent.getX() - this.startX > 100.0f) {
                    MyCardFragment.this.hideFloatingViews();
                } else {
                    MyCardFragment.this.openWhatsApp();
                }
                return true;
            }
            this.startX = motionEvent.getX();
            return true;
        }
    };
    private List<ImageView> indicatorViews = new ArrayList();
    private int previousPromoPosition = 0;
    private ViewPager.OnPageChangeListener viewPagerListener = new ViewPager.OnPageChangeListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.7
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i6) {
            MyCardFragment.this.swipeRefreshLayout.setEnabled(true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i6, float f6, int i7) {
            if (i7 > 0) {
                MyCardFragment.this.swipeRefreshLayout.setEnabled(false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i6) {
            MyCardFragment myCardFragment = MyCardFragment.this;
            myCardFragment.dtCard = ((MyCardPresenter) myCardFragment.getPresenter()).getPresentationModel().getDataCardsList().get(i6);
            if (MyCardFragment.this.dots != null && MyCardFragment.this.dots.length > i6) {
                if (MyCardFragment.this.previousPosition < MyCardFragment.this.dots.length) {
                    MyCardFragment.this.dots[MyCardFragment.this.previousPosition].setImageResource(2131230998);
                }
                MyCardFragment.this.dots[i6].setImageResource(2131230925);
            }
            MyCardFragment.this.previousPosition = i6;
            MyCardFragment myCardFragment2 = MyCardFragment.this;
            myCardFragment2.typeCard = myCardFragment2.dtCard.getCardType();
            MyCardFragment myCardFragment3 = MyCardFragment.this;
            myCardFragment3.curretCard = Integer.parseInt(myCardFragment3.dtCard.getIdCard());
            if (!MyCardFragment.this.cambioProgramatico) {
                ((MyCardPresenter) MyCardFragment.this.getPresenter()).getBalanceInfo(false, MyCardFragment.this.curretCard, false);
            }
            MyCardFragment myCardFragment4 = MyCardFragment.this;
            myCardFragment4.showPromotions(1, myCardFragment4.dtCard);
        }
    };
    private SwipeRefreshLayout.OnRefreshListener onRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.b
        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public final void a() {
            MyCardFragment.this.lambda$new$6();
        }
    };
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MyCardFragment.this.lambda$new$7(view);
        }
    };

    private void animateBannerSlideDown() {
        if (this.bannerFijo.getVisibility() == 0 && this.bannerFijo.getAlpha() == 1.0f) {
            return;
        }
        this.bannerFijo.setVisibility(0);
        this.bannerFijo.setAlpha(0.0f);
        this.bannerFijo.setTranslationY(-150.0f);
        this.bannerFijo.animate().translationY(0.0f).alpha(1.0f).setDuration(800L).start();
    }

    private void animateBannerSlideUp() {
        this.bannerFijo.animate().translationY(-getBannerHeightPx()).alpha(0.0f).setDuration(400L).withEndAction(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.h
            @Override // java.lang.Runnable
            public final void run() {
                MyCardFragment.this.lambda$animateBannerSlideUp$4();
            }
        }).start();
    }

    private void animateBottomBarSlideDown() {
        this.bottomFixedBarContainer.animate().translationY(getBottomBarHeightPx()).setDuration(400L).withEndAction(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.a
            @Override // java.lang.Runnable
            public final void run() {
                MyCardFragment.this.lambda$animateBottomBarSlideDown$5();
            }
        }).start();
    }

    private void animateBottomBarSlideUp() {
        this.bottomFixedBarContainer.setVisibility(0);
        this.bottomFixedBarContainer.animate().translationY(0.0f).setDuration(400L).start();
    }

    private void animateContentDown() {
        int bannerHeightPx = getBannerHeightPx();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.llDataCards.getLayoutParams();
        this.llDataCards.setVisibility(0);
        marginLayoutParams.topMargin = 0;
        this.llDataCards.setTranslationY(0.0f);
        this.llDataCards.animate().translationY(bannerHeightPx).setDuration(800L).setInterpolator(new DecelerateInterpolator()).start();
    }

    private void animateContentUp() {
        this.llDataCards.animate().translationY(0.0f).setDuration(400L).start();
    }

    private void animateViewOut(final View view) {
        if (view.getVisibility() == 8) {
            return;
        }
        view.animate().translationX(view.getWidth() + 200.0f).alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.d
            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }).start();
    }

    private void applyPromoVisibility(boolean z6) {
        if (z6) {
            this.llDataCards.setVisibility(8);
            this.llDataCardsEmpty.setVisibility(8);
            this.llDataTerminosWelcome.setVisibility(8);
            this.rlDataTerminos.setVisibility(0);
            ScrollView scrollView = this.popupScrollTerminos;
            if (scrollView != null) {
                scrollView.setVisibility(0);
            }
            this.swipeRefreshLayout.setEnabled(false);
            this.rlbottomFixedBarContainer.setVisibility(8);
            return;
        }
        this.rlDataTerminos.setVisibility(8);
        ScrollView scrollView2 = this.popupScrollTerminos;
        if (scrollView2 != null) {
            scrollView2.setVisibility(8);
        }
        this.swipeRefreshLayout.setEnabled(true);
        ViewPagerAdapterCards viewPagerAdapterCards = this.adapterCards;
        if (viewPagerAdapterCards != null && viewPagerAdapterCards.getCount() > 0) {
            this.llDataCards.setVisibility(0);
            this.llDataCardsEmpty.setVisibility(8);
        } else {
            this.llDataCardsEmpty.setVisibility(0);
        }
    }

    private int getBannerHeightPx() {
        return (int) (getResources().getDisplayMetrics().density * 0.0f);
    }

    private int getBottomBarHeightPx() {
        return (int) (getResources().getDisplayMetrics().density * 65.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideFloatingViews() {
        animateViewOut(this.imgFab);
        animateViewOut(this.imgTitleWhatsapp);
    }

    private void hidePromotionsUI() {
        stopAutoScroll();
        animateBannerSlideUp();
        animateContentUp();
        animateBottomBarSlideDown();
        this.appbarLayout.setVisibility(8);
        this.rlbottomFixedBarContainer.setVisibility(8);
        this.btnViewAllPromos.setVisibility(8);
        ViewPager2 viewPager2 = this.viewPagerPromociones;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
    }

    private void hideTerminosPromo() {
        this.isProgramShowing = false;
        requireContext().getSharedPreferences("app_prefs", 0).edit().putBoolean(PREF_KEY_PROMO_ACTIVE, false).apply();
        applyPromoVisibility(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateBannerSlideUp$4() {
        this.bannerFijo.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateBottomBarSlideDown$5() {
        this.bottomFixedBarContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$6() {
        List<DataCards> dataCardsList = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList();
        int i6 = this.curretCard;
        if (i6 == 0) {
            if (dataCardsList != null && !dataCardsList.isEmpty()) {
                i6 = Integer.parseInt(dataCardsList.get(0).getIdCard());
                this.curretCard = i6;
            } else {
                this.swipeRefreshLayout.setRefreshing(false);
                android.util.Log.w("MyCardFragment", "No hay tarjetas para refrescar");
                return;
            }
        }
        ((MyCardPresenter) getPresenter()).getBalanceInfo(true, i6, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$7(View view) {
        switch (view.getId()) {
            case R.id.btn_add_new_card /* 2131361914 */:
                getActivity().startActivityForResult(new Intent(getActivity(), (Class<?>) AddNewCardActivity.class), 10001);
                return;
            case R.id.btn_cerrar_bienvenida /* 2131361934 */:
                showMyCarsWidgets();
                this.popupScrollTerminos.setVisibility(8);
                this.llDataTerminosWelcome.setVisibility(8);
                showPromotions(1, ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition));
                return;
            case R.id.btn_terminos_continuar /* 2131361958 */:
                ((MyCardPresenter) getPresenter()).aceptaProgramaLealtadDP(this.tipoPrograma, this.dtCard.getCardType(), EfectivaleApplication.d().c().getIdUser(), this.dtCard.getIdCard(), this.dtCard.getCardNumber(), this.rdRadioAcepto.isChecked());
                return;
            case R.id.btn_view_all_promos_layout /* 2131361960 */:
                Intent intent = new Intent(this.context, (Class<?>) AllPromotionsActivity.class);
                intent.putExtra("ARG_DATA_CARD_MANAGEMENT", this.dtCard);
                this.context.startActivity(intent);
                return;
            case R.id.popup_close_button /* 2131362584 */:
                this.PopupContainer.setVisibility(8);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSuccessGetBalanceInfo$1() {
        this.popupScrollTerminos.fullScroll(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSuccessGetBalanceInfo$2() {
        this.popupScrollTerminos.fullScroll(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSuccessGetBalanceInfo$3() {
        this.popupScrollTerminos.fullScroll(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openWhatsApp() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://api.whatsapp.com/send/?phone=525580469640&text&type=phone_number&app_absent=0"));
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            DialogBuilder.a("No se encontró una aplicación para abrir WhatsApp.", getString(R.string.action_accept), getContext(), true);
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void quitarTarjetaDesvinculada() {
        int i6;
        List<DataCards> dataCardsList = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList();
        if (dataCardsList != null && !dataCardsList.isEmpty()) {
            DataCards dataCards = this.dtCard;
            if (dataCards != null && dataCards.getIdCard() != null) {
                i6 = ((MyCardPresenter) getPresenter()).getIndexOf(dataCardsList, this.dtCard.getIdCard());
            } else {
                i6 = -1;
            }
            if (i6 == -1) {
                i6 = Math.min(this.previousPosition, dataCardsList.size() - 1);
            }
            dataCardsList.remove(i6);
            if (dataCardsList.isEmpty()) {
                this.previousPosition = 0;
                this.curretCard = 0;
                this.dtCard = null;
                return;
            } else {
                int min = Math.min(i6, dataCardsList.size() - 1);
                this.previousPosition = min;
                DataCards dataCards2 = dataCardsList.get(min);
                this.dtCard = dataCards2;
                this.curretCard = Integer.parseInt(dataCards2.getIdCard());
                return;
            }
        }
        this.curretCard = 0;
    }

    private void setUiPageViewController(int i6) {
        this.llIndicators.removeAllViewsInLayout();
        this.dots = new ImageView[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            this.dots[i7] = new ImageView(getActivity());
            this.dots[i7].setImageDrawable(getResources().getDrawable(2131230998));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(12, 0, 12, 0);
            this.llIndicators.addView(this.dots[i7], layoutParams);
        }
        if (i6 > 1) {
            this.dots[0].setImageDrawable(getResources().getDrawable(2131230998));
        } else {
            this.dots[0].setImageDrawable(getResources().getDrawable(2131230925));
        }
    }

    private void setupAutoScrollRunnable() {
        this.autoScrollRunnable = new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager2 viewPager2 = MyCardFragment.this.viewPagerPromociones;
                if (viewPager2 == null || viewPager2.getAdapter() == null) {
                    MyCardFragment.this.stopAutoScroll();
                    return;
                }
                int itemCount = MyCardFragment.this.viewPagerPromociones.getAdapter().getItemCount();
                if (itemCount <= 0) {
                    MyCardFragment.this.stopAutoScroll();
                    return;
                }
                if (MyCardFragment.this.currentPromoPosition >= Math.min(itemCount, 5) - 1) {
                    MyCardFragment.this.currentPromoPosition = 0;
                } else {
                    MyCardFragment.this.currentPromoPosition++;
                }
                MyCardFragment myCardFragment = MyCardFragment.this;
                myCardFragment.viewPagerPromociones.j(myCardFragment.currentPromoPosition, true);
                MyCardFragment.this.autoScrollHandler.postDelayed(this, 4000L);
            }
        };
    }

    private void setupIndicators(int i6) {
        this.carouselIndicator.removeAllViews();
        this.indicatorViews.clear();
        for (int i7 = 0; i7 < i6 && i7 != 5; i7++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.boton_redondo_blanco);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) getResources().getDimension(R.dimen.font_size_carrusell_indicator), (int) getResources().getDimension(R.dimen.font_size_carrusell_indicator));
            layoutParams.setMargins(8, 0, 8, 0);
            imageView.setLayoutParams(layoutParams);
            this.indicatorViews.add(imageView);
            this.carouselIndicator.addView(imageView);
        }
        if (!this.indicatorViews.isEmpty()) {
            this.indicatorViews.get(0).setImageResource(R.drawable.boton_redondo_rojo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPromotions(int i6, DataCards dataCards) {
        EfectivaleApplication.d().c().getIdUser();
        if (dataCards == null) {
            hidePromotionsUI();
            return;
        }
        try {
            List<Promociones> promociones = dataCards.getPromociones();
            if (promociones != null && !promociones.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i7 = 0; i7 < promociones.size() && i7 != 5; i7++) {
                    arrayList.add(promociones.get(i7));
                    arrayList2.add(promociones.get(i7).getImagen());
                }
                this.viewPagerPromociones.setAdapter(new BannerPromocionesAdapter(arrayList, this, this.analytics));
                setupIndicators(arrayList2.size());
                this.appbarLayout.setVisibility(0);
                this.rlbottomFixedBarContainer.setVisibility(0);
                animateBannerSlideDown();
                animateContentDown();
                this.tvAllPromosTitle.setText("Mis Promociones(" + promociones.size() + ")");
                animateBottomBarSlideUp();
                this.btnViewAllPromos.setVisibility(0);
                return;
            }
            hidePromotionsUI();
        } catch (Exception e6) {
            android.util.Log.e("Promos", "Exception: " + e6.getMessage());
            hidePromotionsUI();
        }
    }

    private void showTerminosPromo() {
        this.isProgramShowing = true;
        requireContext().getSharedPreferences("app_prefs", 0).edit().putBoolean(PREF_KEY_PROMO_ACTIVE, true).apply();
        applyPromoVisibility(true);
    }

    private void startAutoScroll() {
        if (this.viewPagerPromociones.getAdapter() != null && this.viewPagerPromociones.getAdapter().getItemCount() > 1) {
            this.autoScrollHandler.postDelayed(this.autoScrollRunnable, 4000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAutoScroll() {
        Runnable runnable;
        Handler handler = this.autoScrollHandler;
        if (handler != null && (runnable = this.autoScrollRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIndicatorColor(int i6) {
        if (this.indicatorViews.isEmpty()) {
            return;
        }
        if (this.previousPromoPosition < this.indicatorViews.size()) {
            this.indicatorViews.get(this.previousPromoPosition).setImageResource(R.drawable.boton_redondo_blanco);
        }
        this.indicatorViews.get(i6).setImageResource(R.drawable.boton_redondo_rojo);
        this.previousPromoPosition = i6;
    }

    public void clearPromoState() {
        requireContext().getSharedPreferences("app_prefs", 0).edit().remove(PREF_KEY_PROMO_ACTIVE).apply();
        applyPromoVisibility(false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.beans.OnClickCameraListener
    public void clickCamera(int i6) {
        Intent intent = new Intent(getActivity(), (Class<?>) AttachProofActivity.class);
        intent.putExtra("ARG_ID_TRANSACTION_SEND", i6);
        getActivity().startActivityForResult(intent, 10003);
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_my_cards;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void hideLoadingRefresh() {
        this.swipeRefreshLayout.setRefreshing(false);
    }

    public void hideMyCarsWidgets() {
        this.llDataCards.setVisibility(8);
        this.rlbottomFixedBarContainer.setVisibility(8);
        this.imgFab.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (getContext() != null) {
            this.analytics = FirebaseAnalytics.getInstance(requireContext());
        }
        hideTerminosPromo();
        ViewPagerAdapterCards viewPagerAdapterCards = new ViewPagerAdapterCards(getActivity(), new ArrayList());
        this.adapterCards = viewPagerAdapterCards;
        this.vpCards.setAdapter(viewPagerAdapterCards);
        this.vpCards.setCurrentItem(0);
        this.vpCards.b(this.viewPagerListener);
        this.adapterDataCard = new RecyclerViewAdapterDataCard(getActivity(), new ArrayList(), this);
        this.rvDataCard.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.rvDataCard.setNestedScrollingEnabled(true);
        this.rvDataCard.setHasFixedSize(false);
        this.rvDataCard.setAdapter(this.adapterDataCard);
        this.btnAddCard.setOnClickListener(this.onClickListener);
        this.btnContinueTerminos.setOnClickListener(this.onClickListener);
        this.btnCerrarBienvenida.setOnClickListener(this.onClickListener);
        this.PopupCloseButton.setOnClickListener(this.onClickListener);
        this.swipeRefreshLayout.setOnRefreshListener(this.onRefreshListener);
        this.btnViewAllPromos.setOnClickListener(this.onClickListener);
        setupAutoScrollRunnable();
        this.viewPagerPromociones.g(new ViewPager2.i() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.1
            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void onPageSelected(int i6) {
                super.onPageSelected(i6);
                MyCardFragment.this.autoScrollHandler.removeCallbacks(MyCardFragment.this.autoScrollRunnable);
                MyCardFragment.this.autoScrollHandler.postDelayed(MyCardFragment.this.autoScrollRunnable, 4000L);
                MyCardFragment.this.currentPromoPosition = i6;
                MyCardFragment.this.updateIndicatorColor(i6);
            }
        });
        this.imgFab.setOnTouchListener(this.whatsappTouchListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        if (i6 != 10001) {
            if (i6 != 10003) {
                List<Fragment> w02 = getChildFragmentManager().w0();
                if (w02 != null) {
                    for (Fragment fragment : w02) {
                        if (fragment != null) {
                            fragment.onActivityResult(i6, i7, intent);
                        }
                    }
                }
                super.onActivityResult(i6, i7, intent);
                return;
            }
            if (i7 == -1) {
                int i8 = intent.getExtras().getInt("ARG_ID_TRANSACTION_SEND");
                for (DataTransactionsCard dataTransactionsCard : this.transactions) {
                    if (dataTransactionsCard.getIdTransaction() == i8) {
                        dataTransactionsCard.setStatus(1);
                        this.adapterDataCard.update(this.transactions, this.typeCard);
                    }
                }
                return;
            }
            return;
        }
        if (i7 == -1) {
            AddCardResponse.BodyDataAddCard data = ((AddCardResponse) intent.getParcelableExtra("ARG_DATA_NEW_CARD")).getData();
            List<DataCards> dataCardsList = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList();
            if (dataCardsList == null) {
                dataCardsList = new ArrayList<>();
                ((MyCardPresenter) getPresenter()).getPresentationModel().setDataCardsList(dataCardsList);
            }
            dataCardsList.add(data);
            int size = dataCardsList.size() - 1;
            this.previousPosition = size;
            this.cambioProgramatico = true;
            this.adapterCards.update(dataCardsList);
            setUiPageViewController(dataCardsList.size());
            this.vpCards.setAdapter(this.adapterCards);
            this.vpCards.K(size, false);
            this.cambioProgramatico = false;
            showLoading();
            this.dtCard = data;
            if (data.getIdCard() != null && !this.dtCard.getIdCard().isEmpty()) {
                this.curretCard = Integer.parseInt(this.dtCard.getIdCard());
            }
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onErrorAceptaPrograma(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onErrorGetBalanceInfo(BalanceInfoResponse balanceInfoResponse, String str) {
        if (balanceInfoResponse != null) {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(balanceInfoResponse.getCodeResponse()), balanceInfoResponse.getMessage());
        } else {
            DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onErrorGetTransactions(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
        this.rlMovementsEmpty.setVisibility(0);
        this.rlMovementsFill.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.autoScrollHandler.removeCallbacks(this.autoScrollRunnable);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.adapter.BannerPromocionesAdapter.OnPromocionClickListener
    public void onPromocionClick(String str, int i6) {
        if (str != null && !str.isEmpty()) {
            try {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return;
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(getContext(), "No se pudo abrir el enlace.", 0).show();
                return;
            }
        }
        Toast.makeText(getContext(), "Promoción sin enlace disponible.", 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 1) {
            List<Fragment> w02 = getChildFragmentManager().w0();
            if (w02 != null) {
                for (Fragment fragment : w02) {
                    if (fragment != null) {
                        fragment.onRequestPermissionsResult(i6, strArr, iArr);
                    }
                }
            }
            super.onRequestPermissionsResult(i6, strArr, iArr);
            return;
        }
        this.adapterCards.viewEfectiMaps();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        boolean d6 = EfectivaleApplication.d().e().d("KEY_UPDATE_CARD");
        boolean d7 = EfectivaleApplication.d().e().d("KEY_UNASSIGN_CARD");
        if (d6 || d7) {
            EfectivaleApplication.d().e().k("KEY_UPDATE_CARD", false);
            if (d7) {
                EfectivaleApplication.d().e().k("KEY_UNASSIGN_CARD", false);
                quitarTarjetaDesvinculada();
            }
            ((MyCardPresenter) getPresenter()).getBalanceInfo(false, this.curretCard, true);
        }
        startAutoScroll();
        boolean z6 = requireContext().getSharedPreferences("app_prefs", 0).getBoolean(PREF_KEY_PROMO_ACTIVE, false);
        if (z6 || this.isProgramShowing) {
            applyPromoVisibility(true);
        }
        android.util.Log.i("guardando", "isPromoActive: " + z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onSuccessAceptaPrograma(CheckCredentialsResponse checkCredentialsResponse) {
        if (checkCredentialsResponse.getCodeResponse() == 10) {
            this.llDataTerminosWelcome.setVisibility(0);
            this.popupScrollTerminos.setVisibility(8);
            hideMyCarsWidgets();
            int i6 = this.tipoPrograma;
            if (i6 == 2) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraPrograma(false);
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setTienePrograma(true);
            } else if (i6 == 3) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraProtect(false);
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setTieneProtect(true);
            } else if (i6 == 4) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraGadgets(false);
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setTieneGadgets(true);
            }
        } else if (checkCredentialsResponse.getCodeResponse() != 11 && checkCredentialsResponse.getCodeResponse() != 12) {
            DialogBuilder.a(checkCredentialsResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
            hideTerminosPromo();
            this.popupScrollTerminos.setVisibility(8);
            showMyCarsWidgets();
        } else {
            hideTerminosPromo();
            this.popupScrollTerminos.setVisibility(8);
            showMyCarsWidgets();
            int i7 = this.tipoPrograma;
            if (i7 == 2) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraPrograma(false);
            } else if (i7 == 3) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraProtect(false);
            } else if (i7 == 4) {
                ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).setMuestraGadgets(false);
            }
        }
        hideLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onSuccessGetBalanceInfo(List<DataCards> list) {
        List<DataCards> dataCardsList = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList();
        if (dataCardsList != null && !dataCardsList.isEmpty() && list != null) {
            for (DataCards dataCards : list) {
                Iterator<DataCards> it = dataCardsList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        DataCards next = it.next();
                        if (dataCards.getIdCard() != null && dataCards.getIdCard().equals(next.getIdCard())) {
                            if (dataCards.getCardNumber() == null || dataCards.getCardNumber().isEmpty()) {
                                dataCards.setCardNumber(next.getCardNumber());
                            }
                        }
                    }
                }
            }
        }
        ((MyCardPresenter) getPresenter()).getPresentationModel().setDataCardsList(list);
        this.cambioProgramatico = true;
        this.adapterCards.update(list);
        this.cambioProgramatico = false;
        clearPromoState();
        this.rlDataTerminos.setVisibility(8);
        ScrollView scrollView = this.popupScrollTerminos;
        if (scrollView != null) {
            scrollView.setVisibility(8);
        }
        if (list != null && !list.isEmpty()) {
            setUiPageViewController(list.size());
            if (this.previousPosition >= list.size()) {
                this.previousPosition = Math.max(0, list.size() - 1);
            }
            this.cambioProgramatico = true;
            this.vpCards.K(this.previousPosition, false);
            this.cambioProgramatico = false;
            if (list.get(this.previousPosition).getIdCard() != null) {
                this.curretCard = Integer.parseInt(list.get(this.previousPosition).getIdCard());
            }
            ((MyCardPresenter) getPresenter()).getTransactions(false, String.valueOf(list.get(this.previousPosition).getIdCard()));
            this.dtCard = list.get(this.previousPosition);
            if (this.isRefresh) {
                ImageView[] imageViewArr = this.dots;
                if (imageViewArr != null && imageViewArr.length > 0) {
                    imageViewArr[0].setImageDrawable(ContextCompat.e(getContext(), 2131230998));
                    this.dots[this.previousPosition].setImageDrawable(ContextCompat.e(getContext(), 2131230925));
                }
                this.isRefresh = false;
            } else {
                ImageView[] imageViewArr2 = this.dots;
                if (imageViewArr2 != null) {
                    int length = imageViewArr2.length;
                    int i6 = this.previousPosition;
                    if (length > i6) {
                        imageViewArr2[i6].setImageDrawable(ContextCompat.e(getContext(), 2131230925));
                    }
                }
            }
            if (this.imgFab.getVisibility() == 8) {
                this.imgFab.setVisibility(0);
                this.imgFab.setAlpha(0.0f);
                this.imgFab.setTranslationX(r14.getWidth() + 200.0f);
                this.imgFab.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).start();
            }
            String str = "";
            if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).isMuestraProtect()) {
                this.tipoPrograma = 3;
                this.imageBienvenida.setImageResource(R.drawable.bienvenida_protect_dp);
                this.imgFab.setVisibility(8);
                if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 6) {
                    str = "encabezado_protect_dp" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getInvitacionProtect();
                } else if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 4) {
                    str = "encabezado_protect_dp" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getInvitacionProtect();
                }
                int identifier = getResources().getIdentifier(str, "drawable", getActivity().getPackageName());
                if (identifier != 0) {
                    this.img_encabezado_invitacion.setImageDrawable(ContextCompat.e(getContext(), identifier));
                } else {
                    android.util.Log.e("ImageError", "No se encontró el recurso llamado: " + str);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    this.rdRadioAcepto.setJustificationMode(1);
                    this.rdRadioNoAcepto.setJustificationMode(1);
                    this.tvTextNoAcepto.setText("Al seleccionar esta opción, rechazas los beneficios ofrecidos por Efectivale Protect. En caso de dudas o aclaraciones relacionados a los Términos y Condiciones de Uso presentados previamente, no dudes en ponerse en contacto con el equipo de Atención a Clientes al teléfono 55 5980 6965 en donde un experto te atenderá con gusto.");
                    String precioProtect = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getPrecioProtect();
                    final String precioLetraProtect = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getPrecioLetraProtect();
                    WebSettings settings = this.pdfViewTerminos.getSettings();
                    settings.setJavaScriptEnabled(true);
                    settings.setUseWideViewPort(true);
                    settings.setLoadWithOverviewMode(true);
                    settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
                    this.pdfViewTerminos.setHorizontalScrollBarEnabled(false);
                    final String format = String.format(Locale.US, "%.2f", Double.valueOf(Double.parseDouble(precioProtect)));
                    final String substring = format.substring(format.indexOf(".") + 1);
                    this.pdfViewTerminos.setWebViewClient(new WebViewClient() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.4
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView, String str2) {
                            MyCardFragment.this.pdfViewTerminos.evaluateJavascript("document.getElementsByTagName('precio')[0].innerText = '$" + format + "';document.getElementsByTagName('precio-letra')[0].innerText = '" + precioLetraProtect + "';document.getElementsByTagName('precio-cent')[0].innerText = '" + substring + "';", null);
                        }
                    });
                    this.pdfViewTerminos.loadUrl("file:///android_asset/terminos_efectivale_protect.html");
                }
                showTerminosPromo();
                this.rdRadioAcepto.setChecked(true);
                this.popupScrollTerminos.post(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        MyCardFragment.this.lambda$onSuccessGetBalanceInfo$1();
                    }
                });
            } else if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).isMuestraPrograma()) {
                this.tipoPrograma = 2;
                this.isProgramShowing = true;
                this.imageBienvenida.setImageResource(R.drawable.bienvenida_despensa_plus);
                this.imgFab.setVisibility(8);
                if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 6) {
                    str = "encabezado_programalealtad_dp" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getEncabezadoPromo();
                } else if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 4) {
                    str = "encabezado_programalealtad_banda" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getEncabezadoPromo();
                }
                int identifier2 = getResources().getIdentifier(str, "drawable", getActivity().getPackageName());
                if (identifier2 != 0) {
                    this.img_encabezado_invitacion.setImageDrawable(ContextCompat.e(getContext(), identifier2));
                } else {
                    android.util.Log.e("ImageError", "No se encontró el recurso llamado: " + str);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    this.rdRadioAcepto.setJustificationMode(1);
                    this.rdRadioNoAcepto.setJustificationMode(1);
                    this.tvTextNoAcepto.setText("Al seleccionar esta opción, rechazas los beneficios ofrecidos por Efecti Va Contigo. En caso de dudas o aclaraciones relacionados a los Términos y Condiciones de Uso presentados previamente, no dudes en ponerse en contacto con el equipo de Atención a Clientes al teléfono 55 5980 6965 en donde un experto te atenderá con gusto.");
                    String programaPrecio = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getProgramaPrecio();
                    final String programaPrecioLetra = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getProgramaPrecioLetra();
                    WebSettings settings2 = this.pdfViewTerminos.getSettings();
                    settings2.setJavaScriptEnabled(true);
                    settings2.setUseWideViewPort(true);
                    settings2.setLoadWithOverviewMode(true);
                    settings2.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
                    this.pdfViewTerminos.setHorizontalScrollBarEnabled(false);
                    final String format2 = String.format(Locale.US, "%.2f", Double.valueOf(Double.parseDouble(programaPrecio)));
                    final String substring2 = format2.substring(format2.indexOf(".") + 1);
                    this.pdfViewTerminos.setWebViewClient(new WebViewClient() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.5
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView, String str2) {
                            MyCardFragment.this.pdfViewTerminos.evaluateJavascript("document.getElementsByTagName('precio')[0].innerText = '$" + format2 + "';document.getElementsByTagName('precio-letra')[0].innerText = '" + programaPrecioLetra + "';document.getElementsByTagName('precio-cent')[0].innerText = '" + substring2 + "';", null);
                        }
                    });
                    this.pdfViewTerminos.loadUrl("file:///android_asset/terminos_programa_lealtad.html");
                }
                showTerminosPromo();
                this.rdRadioAcepto.setChecked(true);
                this.popupScrollTerminos.post(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        MyCardFragment.this.lambda$onSuccessGetBalanceInfo$2();
                    }
                });
            } else if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).isMuestraGadgets()) {
                this.tipoPrograma = 4;
                this.imageBienvenida.setImageResource(R.drawable.bienvenida_gadgets_dp);
                this.imgFab.setVisibility(8);
                if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 6) {
                    str = "encabezado_gadgets_dp" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getInvitacionGadgets();
                } else if (((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getCardType() == 4) {
                    str = "encabezado_gadgets_dp" + ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getInvitacionGadgets();
                }
                int identifier3 = getResources().getIdentifier(str, "drawable", getActivity().getPackageName());
                if (identifier3 != 0) {
                    this.img_encabezado_invitacion.setImageDrawable(ContextCompat.e(getContext(), identifier3));
                } else {
                    android.util.Log.e("ImageError", "No se encontró el recurso llamado: " + str);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    this.rdRadioAcepto.setJustificationMode(1);
                    this.rdRadioNoAcepto.setJustificationMode(1);
                    this.tvTextNoAcepto.setText("Al seleccionar esta opción, rechazas los beneficios ofrecidos por Efectivale Gadgets. En caso de dudas o aclaraciones relacionados a los Términos y Condiciones de Uso presentados previamente, no dudes en ponerse en contacto con el equipo de Atención a Clientes al teléfono 55 5241 9960 en donde un experto te atenderá con gusto.");
                    String precioGadgets = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getPrecioGadgets();
                    final String precioLetraGadgets = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition).getPrecioLetraGadgets();
                    WebSettings settings3 = this.pdfViewTerminos.getSettings();
                    settings3.setJavaScriptEnabled(true);
                    settings3.setUseWideViewPort(true);
                    settings3.setLoadWithOverviewMode(true);
                    settings3.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
                    this.pdfViewTerminos.setHorizontalScrollBarEnabled(false);
                    final String format3 = String.format(Locale.US, "%.2f", Double.valueOf(Double.parseDouble(precioGadgets)));
                    final String substring3 = format3.substring(format3.indexOf(".") + 1);
                    this.pdfViewTerminos.setWebViewClient(new WebViewClient() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment.6
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView, String str2) {
                            MyCardFragment.this.pdfViewTerminos.evaluateJavascript("document.getElementsByTagName('precio')[0].innerText = '$" + format3 + "';document.getElementsByTagName('precio-letra')[0].innerText = '" + precioLetraGadgets + "';document.getElementsByTagName('precio-cent')[0].innerText = '" + substring3 + "';", null);
                        }
                    });
                    this.pdfViewTerminos.loadUrl("file:///android_asset/terminos_efectivale_gadgets.html");
                }
                showTerminosPromo();
                this.rdRadioAcepto.setChecked(true);
                this.popupScrollTerminos.post(new Runnable() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        MyCardFragment.this.lambda$onSuccessGetBalanceInfo$3();
                    }
                });
            } else {
                hideTerminosPromo();
                showMyCarsWidgets();
            }
        } else {
            this.llDataCards.setVisibility(8);
            this.llDataCardsEmpty.setVisibility(0);
            this.swipeRefreshLayout.setRefreshing(false);
            this.swipeRefreshLayout.setEnabled(false);
        }
        if (!((MyCardPresenter) getPresenter()).cargandoMovimientos()) {
            hideLoading();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void onSuccessGetTransactions(TransactionsResponse transactionsResponse) {
        if (transactionsResponse.getCodeResponse() == 0) {
            if (transactionsResponse.getData().getTransactions().size() > 0) {
                this.rlMovementsFill.setVisibility(0);
                this.rlMovementsEmpty.setVisibility(8);
                this.transactions = new ArrayList();
                this.transactions = transactionsResponse.getData().getTransactions();
                if (this.typeCard == 0) {
                    this.typeCard = ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(0).getCardType();
                }
                this.adapterDataCard.update(this.transactions, this.typeCard);
                return;
            }
            this.rlMovementsEmpty.setVisibility(0);
            this.rlMovementsFill.setVisibility(8);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(transactionsResponse.getCodeResponse()), transactionsResponse.getMessage());
        this.rlMovementsEmpty.setVisibility(0);
        this.rlMovementsFill.setVisibility(8);
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    public void setPreviousPosition() {
        this.previousPosition = 0;
        ImageView[] imageViewArr = this.dots;
        if (imageViewArr != null && imageViewArr.length > 0) {
            imageViewArr[0].setImageResource(2131230925);
        } else {
            android.util.Log.w("MyCardFragment", "Intentamos setear posición pero el arreglo de dots está vacío.");
        }
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            return;
        }
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getContext(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.MyCardView
    public void showLoadingRefresh() {
        this.isRefresh = true;
        this.swipeRefreshLayout.setRefreshing(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showMyCarsWidgets() {
        this.swipeRefreshLayout.setEnabled(true);
        this.swipeRefreshLayout.setOnRefreshListener(this.onRefreshListener);
        this.llDataCardsEmpty.setVisibility(8);
        this.llDataCards.setVisibility(0);
        this.imgFab.setVisibility(0);
        showPromotions(1, ((MyCardPresenter) getPresenter()).getPresentationModel().getDataCardsList().get(this.previousPosition));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public MyCardModel createPresentationModel() {
        return new MyCardModel();
    }
}
