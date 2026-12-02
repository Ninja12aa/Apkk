package com.easytrip.user.ui.fragments.onboarding;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.databinding.FragmentAccountTypeBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountTypeFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J(\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/onboarding/AccountTypeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAccountTypeBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reSizeImageView", "resourceID", "", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "imageView", "Landroid/widget/ImageView;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccountTypeFragment extends BaseFragment {
    private FragmentAccountTypeBinding _binding;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Registro tipo de cuenta");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_account_type, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAccountTypeBinding fragmentAccountTypeBinding = (FragmentAccountTypeBinding) inflate;
        this._binding = fragmentAccountTypeBinding;
        if (fragmentAccountTypeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAccountTypeBinding = null;
        }
        return fragmentAccountTypeBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentAccountTypeBinding fragmentAccountTypeBinding = this._binding;
        FragmentAccountTypeBinding fragmentAccountTypeBinding2 = null;
        if (fragmentAccountTypeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAccountTypeBinding = null;
        }
        ImageView imgHeader = fragmentAccountTypeBinding.imgHeader;
        Intrinsics.checkNotNullExpressionValue(imgHeader, "imgHeader");
        reSizeImageView(R.drawable.header_login, 562, 210, imgHeader);
        FragmentAccountTypeBinding fragmentAccountTypeBinding3 = this._binding;
        if (fragmentAccountTypeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAccountTypeBinding3 = null;
        }
        fragmentAccountTypeBinding3.cardPersonalAccount.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.AccountTypeFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountTypeFragment.onViewCreated$lambda$1(AccountTypeFragment.this, view2);
            }
        });
        FragmentAccountTypeBinding fragmentAccountTypeBinding4 = this._binding;
        if (fragmentAccountTypeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAccountTypeBinding2 = fragmentAccountTypeBinding4;
        }
        fragmentAccountTypeBinding2.cardCorporateAccount.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.AccountTypeFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountTypeFragment.onViewCreated$lambda$2(AccountTypeFragment.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(AccountTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(AccountTypeFragmentDirections.INSTANCE.actionAccountTypeFragmentToRegisterFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(final AccountTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.alert_easytrip_register_corporative_account);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showConfirmDialog(string, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.AccountTypeFragment$onViewCreated$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    AccountTypeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.URL_API_REGISTER_CORPORATE)));
                } catch (Exception unused) {
                    AccountTypeFragment accountTypeFragment = AccountTypeFragment.this;
                    String string2 = accountTypeFragment.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    accountTypeFragment.showError(string2);
                }
            }
        });
    }

    private final void reSizeImageView(int resourceID, int width, int height, ImageView imageView) {
        try {
            Glide.with(this).asBitmap().load(Integer.valueOf(resourceID)).dontAnimate().override(width, height).error(R.drawable.ic_image_info).into(imageView);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with(this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            FragmentAccountTypeBinding fragmentAccountTypeBinding = this._binding;
            if (fragmentAccountTypeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentAccountTypeBinding = null;
            }
            dontAnimate.into(fragmentAccountTypeBinding.imgHeader);
        }
    }
}
