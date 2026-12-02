package com.easytrip.user.ui.fragments.home.myTags;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.tags.TagsFormState;
import com.easytrip.user.cases.tags.TagsViewModel;
import com.easytrip.user.cases.tags.TagsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.databinding.FragmentFilterMyTagsBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: FilterMyTagsFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/FilterMyTagsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentFilterMyTagsBinding;", "tagsViewModel", "Lcom/easytrip/user/cases/tags/TagsViewModel;", "getTagsViewModel", "()Lcom/easytrip/user/cases/tags/TagsViewModel;", "tagsViewModel$delegate", "Lkotlin/Lazy;", "onClick", "", "p0", "Landroid/view/View;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FilterMyTagsFragment extends BaseFragment implements View.OnClickListener {
    private FragmentFilterMyTagsBinding _binding;

    /* renamed from: tagsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagsViewModel;

    private final TagsViewModel getTagsViewModel() {
        return (TagsViewModel) this.tagsViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_filter_my_tags, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding = (FragmentFilterMyTagsBinding) inflate;
        this._binding = fragmentFilterMyTagsBinding;
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding2 = null;
        if (fragmentFilterMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterMyTagsBinding = null;
        }
        fragmentFilterMyTagsBinding.setLifecycleOwner(this);
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding3 = this._binding;
        if (fragmentFilterMyTagsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterMyTagsBinding3 = null;
        }
        fragmentFilterMyTagsBinding3.setViewModel(getTagsViewModel());
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding4 = this._binding;
        if (fragmentFilterMyTagsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterMyTagsBinding2 = fragmentFilterMyTagsBinding4;
        }
        View root = fragmentFilterMyTagsBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding = this._binding;
        if (fragmentFilterMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterMyTagsBinding = null;
        }
        fragmentFilterMyTagsBinding.btnFilterMyTrips.setOnClickListener(this);
        getTagsViewModel().getTagsForm().observe(getViewLifecycleOwner(), new FilterMyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<TagsFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.FilterMyTagsFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TagsFormState tagsFormState) {
                invoke2(tagsFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TagsFormState tagsFormState) {
                FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding2;
                fragmentFilterMyTagsBinding2 = FilterMyTagsFragment.this._binding;
                if (fragmentFilterMyTagsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentFilterMyTagsBinding2 = null;
                }
                fragmentFilterMyTagsBinding2.btnFilterMyTrips.setEnabled(tagsFormState.isDataValid());
            }
        }));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        Intrinsics.checkNotNull(p0);
        int id = p0.getId();
        FragmentFilterMyTagsBinding fragmentFilterMyTagsBinding = this._binding;
        if (fragmentFilterMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterMyTagsBinding = null;
        }
        if (id == fragmentFilterMyTagsBinding.btnFilterMyTrips.getId()) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            new TokenManager(requireContext).saveStringDataInPreferences(Constants.KEY_VALUE_FILTER_MY_TAGS, getTagsViewModel().getQ());
            FragmentKt.findNavController(this).popBackStack();
        }
    }

    public FilterMyTagsFragment() {
        final FilterMyTagsFragment filterMyTagsFragment = this;
        final Function0 function0 = null;
        this.tagsViewModel = FragmentViewModelLazyKt.createViewModelLazy(filterMyTagsFragment, Reflection.getOrCreateKotlinClass(TagsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.FilterMyTagsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.FilterMyTagsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? filterMyTagsFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.FilterMyTagsFragment$tagsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = FilterMyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new TagsViewModelFactory(new TokenManager(requireContext));
            }
        });
    }
}
