package com.easytrip.user.ui.fragments.home.mytrips;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.models.mytrips.AccountPassage;
import com.easytrip.user.core.models.mytrips.TagItemObject;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.databinding.FragmentSingleMyTripsBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerDisputeReasons;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleMyTripsFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/SingleMyTripsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerDisputeReasons;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentSingleMyTripsBinding;", "accountPassage", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "initView", "", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reloadScreenMyTrips", "showAlertForDisputeReasons", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SingleMyTripsFragment extends BaseFragment implements View.OnClickListener, IListenerDisputeReasons {
    private FragmentSingleMyTripsBinding _binding;
    private AccountPassage accountPassage;

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerDisputeReasons
    public void reloadScreenMyTrips() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountPassage = (AccountPassage) requireArguments().get("accountPassage");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Detalle del viaje");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_single_my_trips, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding = (FragmentSingleMyTripsBinding) inflate;
        this._binding = fragmentSingleMyTripsBinding;
        if (fragmentSingleMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleMyTripsBinding = null;
        }
        return fragmentSingleMyTripsBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding = this._binding;
        if (fragmentSingleMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleMyTripsBinding = null;
        }
        fragmentSingleMyTripsBinding.tvDontRecognizeTrip.setOnClickListener(this);
        initView();
    }

    public final void initView() {
        TagItemObject tagItem;
        TagItemObject tagItem2;
        AccountPassage accountPassage = this.accountPassage;
        if (accountPassage != null) {
            String vehicleAlias = (accountPassage == null || (tagItem2 = accountPassage.getTagItem()) == null) ? null : tagItem2.getVehicleAlias();
            if (vehicleAlias == null || vehicleAlias.length() == 0) {
                FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding = this._binding;
                if (fragmentSingleMyTripsBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentSingleMyTripsBinding = null;
                }
                fragmentSingleMyTripsBinding.tvNameTrip.setText("Tag cancelado");
            } else {
                FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding2 = this._binding;
                if (fragmentSingleMyTripsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentSingleMyTripsBinding2 = null;
                }
                TextView textView = fragmentSingleMyTripsBinding2.tvNameTrip;
                AccountPassage accountPassage2 = this.accountPassage;
                textView.setText((accountPassage2 == null || (tagItem = accountPassage2.getTagItem()) == null) ? null : tagItem.getVehicleAlias());
            }
            FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding3 = this._binding;
            if (fragmentSingleMyTripsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleMyTripsBinding3 = null;
            }
            TextView textView2 = fragmentSingleMyTripsBinding3.tvDescriptionCruze;
            AccountPassage accountPassage3 = this.accountPassage;
            textView2.setText(accountPassage3 != null ? accountPassage3.getPlaza() : null);
            FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding4 = this._binding;
            if (fragmentSingleMyTripsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleMyTripsBinding4 = null;
            }
            TextView textView3 = fragmentSingleMyTripsBinding4.tvDescriptionDate;
            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
            AccountPassage accountPassage4 = this.accountPassage;
            Intrinsics.checkNotNull(accountPassage4);
            textView3.setText(companion.convertStringToDateWithDayAndMonth(accountPassage4.getPassageTime()));
            FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding5 = this._binding;
            if (fragmentSingleMyTripsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleMyTripsBinding5 = null;
            }
            TextView textView4 = fragmentSingleMyTripsBinding5.tvDescriptionAmount;
            EasytripUtils.Companion companion2 = EasytripUtils.INSTANCE;
            AccountPassage accountPassage5 = this.accountPassage;
            Intrinsics.checkNotNull(accountPassage5);
            textView4.setText(companion2.convertToMoneyFormat(String.valueOf(accountPassage5.getAmount() / 100)));
            FragmentSingleMyTripsBinding fragmentSingleMyTripsBinding6 = this._binding;
            if (fragmentSingleMyTripsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleMyTripsBinding6 = null;
            }
            TextView textView5 = fragmentSingleMyTripsBinding6.tvDescriptionCategory;
            AccountPassage accountPassage6 = this.accountPassage;
            textView5.setText(accountPassage6 != null ? accountPassage6.getFinalClassDesc() : null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        AccountPassage accountPassage;
        Intrinsics.checkNotNull(p0);
        if (p0.getId() != R.id.tvDontRecognizeTrip || (accountPassage = this.accountPassage) == null) {
            return;
        }
        showAlertForDisputeReasons(accountPassage);
    }

    private final void showAlertForDisputeReasons(AccountPassage accountPassage) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.OBJECT_MY_TRIP, accountPassage);
        DisputeReasonsFragment disputeReasonsFragment = new DisputeReasonsFragment(this);
        disputeReasonsFragment.setArguments(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            disputeReasonsFragment.show(activity.getSupportFragmentManager(), "disputeReasonsFragmentDialog");
        }
    }
}
