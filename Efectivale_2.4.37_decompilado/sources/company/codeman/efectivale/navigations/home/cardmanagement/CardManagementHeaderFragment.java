package company.codeman.efectivale.navigations.home.cardmanagement;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementHeaderFragment extends BaseFragmentMVP<CardManagementModel, CardManagementView, CardManagementPresenter> {

    @BindView
    View brillo;
    protected DataCards dataCards;

    @BindView
    ImageView imgCard;
    private boolean isBlocked = false;

    @BindView
    EfectivaleTextView lblCardNumber;

    @BindView
    EfectivaleTextView tvCardBlocked;

    @BindView
    EfectivaleTextView tvTitleManage;

    @BindView
    EfectivaleTextView tvUserName;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.imgCard, "scaleX", 1.0f, 0.0f);
        final ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.imgCard, "scaleX", 0.0f, 1.0f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (CardManagementHeaderFragment.this.imgCard.getDrawable().getConstantState() == ((BaseFragmentMVP) CardManagementHeaderFragment.this).context.getResources().getDrawable(2131231036).getConstantState()) {
                    CardManagementHeaderFragment.this.imgCard.setImageResource(2131231039);
                } else {
                    CardManagementHeaderFragment.this.imgCard.setImageResource(2131231036);
                }
                ofFloat2.start();
            }
        });
        ofFloat.start();
    }

    private void setCardBlock(int i6, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            this.tvCardBlocked.setVisibility(8);
                            return;
                        }
                        if (i7 == 8) {
                            this.tvCardBlocked.setText("SUSPENDIDO");
                        }
                        this.tvCardBlocked.setVisibility(0);
                        this.isBlocked = true;
                        return;
                    }
                    if (i7 == 8) {
                        this.tvCardBlocked.setText("BLOQUEADO");
                    }
                    this.tvCardBlocked.setVisibility(0);
                    this.isBlocked = true;
                    return;
                }
                this.tvCardBlocked.setVisibility(0);
                this.isBlocked = true;
                return;
            }
            if (i7 == 8) {
                this.tvCardBlocked.setText("INACTIVO");
            }
            this.tvCardBlocked.setVisibility(0);
            this.isBlocked = true;
            return;
        }
        this.tvCardBlocked.setVisibility(8);
        this.isBlocked = false;
    }

    private void setCardImage(int i6) {
        switch (i6) {
            case 2:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131231033);
                    return;
                } else {
                    this.imgCard.setImageResource(2131231041);
                    return;
                }
            case 3:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131231054);
                    return;
                } else {
                    this.imgCard.setImageResource(2131231055);
                    return;
                }
            case 4:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(R.drawable.efc_despensa_block);
                    return;
                } else {
                    this.imgCard.setImageResource(2131230900);
                    return;
                }
            case 5:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131231050);
                    return;
                } else {
                    this.imgCard.setImageResource(2131231051);
                    return;
                }
            case 6:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131230903);
                    return;
                } else {
                    this.imgCard.setImageResource(2131230902);
                    return;
                }
            case 7:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131231037);
                    return;
                } else {
                    this.imgCard.setImageResource(2131231036);
                    return;
                }
            case 8:
                if (this.isBlocked) {
                    this.imgCard.setImageResource(2131231045);
                    return;
                } else {
                    this.imgCard.setImageResource(2131231044);
                    return;
                }
            default:
                return;
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.header_card_administration;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (CardManagementModel.getInstance().getDataCards() != null) {
            this.imgCard.setOnTouchListener(new View.OnTouchListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment.1
                final float maxRotation = 15.0f;

                /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
                
                    if (r1 != 3) goto L12;
                 */
                @Override // android.view.View.OnTouchListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    float width = view2.getWidth() / 2.0f;
                    float height = view2.getHeight() / 2.0f;
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action != 2) {
                            }
                        }
                        view2.animate().rotationX(0.0f).rotationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                        CardManagementHeaderFragment.this.brillo.animate().alpha(0.0f).setDuration(300L).start();
                        return true;
                    }
                    float x6 = motionEvent.getX() - width;
                    float y6 = motionEvent.getY() - height;
                    float max = Math.max(-1.0f, Math.min(1.0f, x6 / width));
                    float f6 = -Math.max(-1.0f, Math.min(1.0f, y6 / height));
                    view2.setRotationX(15.0f * f6);
                    view2.setRotationY(max * 15.0f);
                    view2.setScaleX(0.97f);
                    view2.setScaleY(0.97f);
                    CardManagementHeaderFragment.this.brillo.setAlpha(0.35f);
                    CardManagementHeaderFragment.this.brillo.setTranslationX((-max) * 40.0f);
                    CardManagementHeaderFragment.this.brillo.setTranslationY(f6 * 40.0f);
                    return true;
                }
            });
            DataCards dataCards = CardManagementModel.getInstance().getDataCards();
            this.dataCards = dataCards;
            setDataCard(dataCards.getStatus(), this.dataCards.getCardType());
            if (this.dataCards.getCardType() != 8) {
                this.lblCardNumber.setText(String.format(getString(R.string.format_mask_card), this.dataCards.getMaskCard()));
            } else {
                this.lblCardNumber.setText(String.format(getString(R.string.format_mask_card), this.dataCards.getMaskCardTag()));
            }
            if (this.dataCards.getCardType() == 7 && this.dataCards.getStatus() != 3 && this.dataCards.getStatus() != 2) {
                this.imgCard.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CardManagementHeaderFragment.this.lambda$initView$0(view2);
                    }
                });
            }
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    public void setDataCard(int i6, int i7) {
        CardManagementModel.getInstance().getDataCards().setStatus(i6);
        setCardBlock(i6, i7);
        setCardImage(i7);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public CardManagementModel createPresentationModel() {
        return CardManagementModel.getInstance();
    }
}
