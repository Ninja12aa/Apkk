package company.codeman.efectivale.navigations.home.mycardsfragment.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.CvvManagementActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvViewModel;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsActivity;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ViewPagerAdapterCards extends androidx.viewpager.widget.a {
    private final Context context;
    private transient DataCards currentCard;
    private List<DataCards> dataCardsList;
    private boolean forceHideNewCard = false;
    private DialogBuilder.AlertAction alertActionPermission = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.ViewPagerAdapterCards.2
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
            ActivityCompat.r((Activity) ViewPagerAdapterCards.this.context, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"NonConstantResourceId"})
    /* loaded from: classes.dex */
    public static class ViewHolder {

        @BindView
        EfectivaleButton btnEfectiMaps;

        @BindView
        EfectivaleButton btnManage;

        @BindView
        ImageView ivCard;

        @BindView
        LinearLayout llCardData;

        @BindView
        LinearLayout llContainerBalance;

        @BindView
        LinearLayout llContainerCardNumber;

        @BindView
        LinearLayout llOptionCard;

        @BindView
        LinearLayout llVerCVV;

        @BindView
        RelativeLayout rlButtomEfectiMaps;

        @BindView
        EfectivaleTextView tvBalance;

        @BindView
        EfectivaleTextView tvCardNumber;

        @BindView
        EfectivaleTextView tvStatusCancel;

        @BindView
        EfectivaleTextView tvVerCVV;

        @BindView
        EfectivaleTextView txtlblCard;

        public ViewHolder(View view) {
            ButterKnife.b(this, view);
            this.llContainerBalance.getVisibility();
            this.llContainerBalance.setVisibility(8);
            this.llContainerBalance.getVisibility();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class ViewHolder_ViewBinding implements Unbinder {
        private ViewHolder target;

        @UiThread
        public ViewHolder_ViewBinding(ViewHolder viewHolder, View view) {
            this.target = viewHolder;
            viewHolder.ivCard = (ImageView) n0.a.c(view, R.id.img_card, "field 'ivCard'", ImageView.class);
            viewHolder.tvBalance = (EfectivaleTextView) n0.a.c(view, R.id.tv_balance_controlado, "field 'tvBalance'", EfectivaleTextView.class);
            viewHolder.txtlblCard = (EfectivaleTextView) n0.a.c(view, R.id.txtlblcardview, "field 'txtlblCard'", EfectivaleTextView.class);
            viewHolder.tvCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_number_card, "field 'tvCardNumber'", EfectivaleTextView.class);
            viewHolder.btnManage = (EfectivaleButton) n0.a.c(view, R.id.btn_manage, "field 'btnManage'", EfectivaleButton.class);
            viewHolder.btnEfectiMaps = (EfectivaleButton) n0.a.c(view, R.id.btn_efecti_maps, "field 'btnEfectiMaps'", EfectivaleButton.class);
            viewHolder.rlButtomEfectiMaps = (RelativeLayout) n0.a.c(view, R.id.rl_button_efectimaps, "field 'rlButtomEfectiMaps'", RelativeLayout.class);
            viewHolder.llOptionCard = (LinearLayout) n0.a.c(view, R.id.ll_option_card, "field 'llOptionCard'", LinearLayout.class);
            viewHolder.tvStatusCancel = (EfectivaleTextView) n0.a.c(view, R.id.tv_status_cancel, "field 'tvStatusCancel'", EfectivaleTextView.class);
            viewHolder.llCardData = (LinearLayout) n0.a.c(view, R.id.ll_card_data, "field 'llCardData'", LinearLayout.class);
            viewHolder.llVerCVV = (LinearLayout) n0.a.c(view, R.id.ll_ver_cvv, "field 'llVerCVV'", LinearLayout.class);
            viewHolder.tvVerCVV = (EfectivaleTextView) n0.a.c(view, R.id.tv_ver_cvv, "field 'tvVerCVV'", EfectivaleTextView.class);
            viewHolder.llContainerCardNumber = (LinearLayout) n0.a.c(view, R.id.ll_container_card_number, "field 'llContainerCardNumber'", LinearLayout.class);
            viewHolder.llContainerBalance = (LinearLayout) n0.a.c(view, R.id.ll_container_balance_controlado, "field 'llContainerBalance'", LinearLayout.class);
        }

        @CallSuper
        public void unbind() {
            ViewHolder viewHolder = this.target;
            if (viewHolder != null) {
                this.target = null;
                viewHolder.ivCard = null;
                viewHolder.tvBalance = null;
                viewHolder.txtlblCard = null;
                viewHolder.tvCardNumber = null;
                viewHolder.btnManage = null;
                viewHolder.btnEfectiMaps = null;
                viewHolder.rlButtomEfectiMaps = null;
                viewHolder.llOptionCard = null;
                viewHolder.tvStatusCancel = null;
                viewHolder.llCardData = null;
                viewHolder.llVerCVV = null;
                viewHolder.tvVerCVV = null;
                viewHolder.llContainerCardNumber = null;
                viewHolder.llContainerBalance = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    public ViewPagerAdapterCards(Context context, List<DataCards> list) {
        this.context = context;
        this.dataCardsList = new ArrayList(list);
    }

    private boolean cardToMaps(int i6) {
        if (i6 != 2 && i6 != 3 && i6 != 7 && i6 != 8) {
            return false;
        }
        return true;
    }

    private int drawableCard(int i6, int i7) {
        switch (i6) {
            case 2:
                if (i7 == 1) {
                    return 2131231031;
                }
                return 2131231032;
            case 3:
                if (i7 == 1) {
                    return 2131231052;
                }
                return 2131231053;
            case 4:
                if (i7 == 1) {
                    return 2131230900;
                }
                return R.drawable.efc_despensa_block;
            case 5:
                if (i7 == 1) {
                    return 2131231048;
                }
                return 2131231049;
            case 6:
                if (i7 == 1) {
                    return 2131230902;
                }
                return 2131230903;
            case 7:
                if (i7 == 1) {
                    return 2131231034;
                }
                return 2131231035;
            case 8:
                if (i7 == 1) {
                    return 2131231042;
                }
                return 2131231043;
            default:
                return 2131231057;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$instantiateItem$0(DataCards dataCards, View view) {
        VerCvvViewModel.getInstance().setDataCards(dataCards);
        Intent intent = new Intent(this.context, (Class<?>) CvvManagementActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_DATA_CARD_MANAGEMENT", dataCards);
        intent.putExtras(bundle);
        this.context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$instantiateItem$1(DataCards dataCards, View view) {
        Intent intent = new Intent(this.context, (Class<?>) CardManagementActivity.class);
        intent.putExtra("ARG_DATA_CARD_MANAGEMENT", dataCards);
        this.context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$instantiateItem$2(DataCards dataCards, View view) {
        this.currentCard = dataCards;
        if (dataCards.getCardType() == 4) {
            DialogBuilder.a(this.context.getString(R.string.dialog_working), this.context.getString(R.string.action_accept), this.context, true);
        } else if (checkPermission()) {
            viewEfectiMaps();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$instantiateItem$3(DataCards dataCards, View view) {
        VerCvvViewModel.getInstance().setDataCards(dataCards);
        Intent intent = new Intent(this.context, (Class<?>) CvvManagementActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_DATA_CARD_MANAGEMENT", dataCards);
        intent.putExtras(bundle);
        this.context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$instantiateItem$4(final ViewHolder viewHolder, View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewHolder.ivCard, "scaleX", 1.0f, 0.0f);
        final ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewHolder.ivCard, "scaleX", 0.0f, 1.0f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.ViewPagerAdapterCards.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (viewHolder.ivCard.getDrawable().getConstantState() == ViewPagerAdapterCards.this.context.getResources().getDrawable(2131231034).getConstantState()) {
                    viewHolder.ivCard.setImageResource(2131231038);
                } else {
                    viewHolder.ivCard.setImageResource(2131231034);
                }
                ofFloat2.start();
            }
        });
        ofFloat.start();
    }

    private int pxFromDp(Context context, float f6) {
        return (int) (f6 * context.getResources().getDisplayMetrics().density);
    }

    public boolean checkPermission() {
        if (ContextCompat.a(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return true;
        }
        DialogBuilder.g(this.context.getString(R.string.dialog_location_permissions), this.context.getString(R.string.action_accept), this.context.getString(R.string.action_cancel), this.context, false, this.alertActionPermission);
        return false;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i6, Object obj) {
        viewGroup.removeView((RelativeLayout) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.dataCardsList.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i6) {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.item_cards, viewGroup, false);
        final ViewHolder viewHolder = new ViewHolder(inflate);
        final DataCards dataCards = this.dataCardsList.get(i6);
        this.currentCard = dataCards;
        viewHolder.ivCard.setImageResource(drawableCard(dataCards.getCardType(), dataCards.getStatus()));
        viewHolder.tvCardNumber.setText(String.format(this.context.getString(R.string.format_mask_card), dataCards.getMaskCard()));
        viewHolder.llContainerBalance.setVisibility(8);
        viewHolder.tvBalance.setText("");
        if (this.forceHideNewCard) {
            viewHolder.llContainerBalance.setVisibility(8);
            Log.i("app-dev", "escondo saldo");
        } else if (!dataCards.getHideBalance()) {
            viewHolder.tvBalance.setText(String.format(this.context.getString(R.string.currency_mx_entero_posivite), Float.valueOf(dataCards.getBalance())));
            viewHolder.llContainerBalance.setVisibility(0);
            Log.i("app-dev", "Muestro saldo");
        } else {
            viewHolder.llContainerBalance.setVisibility(8);
            Log.i("app-dev", "escondo saldo 2");
        }
        if ((dataCards.getCardType() == 5 || dataCards.getCardType() == 6 || dataCards.getCardType() == 7) && dataCards.getStatus() != 3 && dataCards.getStatus() != 4 && dataCards.getStatus() != 5 && dataCards.getStatus() != 2) {
            if (dataCards.getCardType() == 7) {
                viewHolder.tvVerCVV.setText("VER TARJETA");
            }
        } else {
            viewHolder.llVerCVV.setVisibility(8);
            viewHolder.rlButtomEfectiMaps.setVisibility(8);
        }
        viewHolder.tvVerCVV.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewPagerAdapterCards.this.lambda$instantiateItem$0(dataCards, view);
            }
        });
        viewHolder.btnManage.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewPagerAdapterCards.this.lambda$instantiateItem$1(dataCards, view);
            }
        });
        if (cardToMaps(dataCards.getCardType())) {
            viewHolder.rlButtomEfectiMaps.setVisibility(0);
            viewHolder.btnEfectiMaps.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPagerAdapterCards.this.lambda$instantiateItem$2(dataCards, view);
                }
            });
        } else if (dataCards.getStatus() != 3 && dataCards.getStatus() != 2 && dataCards.getStatus() != 4 && dataCards.getStatus() != 5) {
            viewHolder.llVerCVV.setVisibility(8);
            viewHolder.btnEfectiMaps.setText("VER CVV");
            viewHolder.btnEfectiMaps.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPagerAdapterCards.this.lambda$instantiateItem$3(dataCards, view);
                }
            });
        }
        if (dataCards.getCardType() == 7 && dataCards.getStatus() != 3 && dataCards.getStatus() != 2 && dataCards.getStatus() != 4 && dataCards.getStatus() != 5) {
            viewHolder.ivCard.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPagerAdapterCards.this.lambda$instantiateItem$4(viewHolder, view);
                }
            });
        }
        if (dataCards.getCardType() != 5 && dataCards.getCardType() != 4 && dataCards.getCardType() != 6) {
            viewHolder.rlButtomEfectiMaps.setVisibility(0);
        }
        if (this.currentCard.getCardType() == 8 && dataCards.getStatus() == 5) {
            viewHolder.tvStatusCancel.setVisibility(0);
            viewHolder.tvStatusCancel.setText("SUSPENDIDO");
        } else if (this.currentCard.getCardType() == 8 && dataCards.getStatus() == 4) {
            viewHolder.tvStatusCancel.setVisibility(0);
            viewHolder.tvStatusCancel.setText("BLOQUEADO");
        } else if (dataCards.getStatus() == 3) {
            viewHolder.tvStatusCancel.setVisibility(0);
            if (this.currentCard.getCardType() == 8) {
                viewHolder.tvStatusCancel.setText("CANCELADO");
            }
            if (dataCards.getCardType() != 4 && dataCards.getCardType() != 6 && dataCards.getCardType() != 5 && dataCards.getCardType() != 3 && dataCards.getCardType() != 7 && dataCards.getCardType() != 8) {
                viewHolder.btnManage.setVisibility(8);
            } else {
                ((LinearLayout.LayoutParams) viewHolder.llCardData.getLayoutParams()).setMargins(0, 0, 0, pxFromDp(this.context, 10.0f));
                ((LinearLayout.LayoutParams) viewHolder.llOptionCard.getLayoutParams()).setMargins(pxFromDp(this.context, 20.0f), 0, pxFromDp(this.context, 20.0f), pxFromDp(this.context, 10.0f));
                viewHolder.btnManage.setVisibility(0);
            }
            viewHolder.btnEfectiMaps.setVisibility(8);
            viewHolder.rlButtomEfectiMaps.setVisibility(8);
        } else {
            viewHolder.tvStatusCancel.setVisibility(8);
            viewHolder.btnManage.setVisibility(0);
            viewHolder.btnEfectiMaps.setVisibility(0);
        }
        if (dataCards.getCardType() == 8) {
            viewHolder.txtlblCard.setText("Número de Efectitag");
            viewHolder.tvCardNumber.setText(String.format(this.context.getString(R.string.format_mask_card), dataCards.getMaskCardTag()));
        }
        viewGroup.addView(inflate);
        return inflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public void update(List<DataCards> list) {
        this.forceHideNewCard = EfectivaleApplication.d().e().d("KEY_ADD_NEW_CARD");
        Log.i("add-tag", "update forceHideNewCard: " + this.forceHideNewCard + " hago update");
        this.dataCardsList.clear();
        this.dataCardsList.addAll(list);
        if (this.forceHideNewCard) {
            EfectivaleApplication.d().e().k("KEY_ADD_NEW_CARD", false);
        }
        notifyDataSetChanged();
    }

    public void viewEfectiMaps() {
        Intent intent = new Intent(this.context, (Class<?>) EfectiMapsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_DATA_CARD_MANAGEMENT", this.currentCard);
        intent.putExtras(bundle);
        this.context.startActivity(intent);
    }
}
