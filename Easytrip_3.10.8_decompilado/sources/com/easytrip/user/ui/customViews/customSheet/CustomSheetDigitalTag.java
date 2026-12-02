package com.easytrip.user.ui.customViews.customSheet;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.R;
import com.easytrip.user.cases.tagDetail.TagDetailViewModel;
import com.easytrip.user.cases.tagDetail.TagDetailViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.TagDetailData;
import com.easytrip.user.core.models.TagDetailResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.LayoutCustomSheetDigitalTagBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.maxkeppeler.sheets.core.Sheet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: CustomSheetDigitalTag.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0002J8\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0002\b\u0019¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0003J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020%H\u0016J\u0018\u0010&\u001a\u00020\u00112\u0010\u0010'\u001a\f\u0012\u0004\u0012\u00020\u00110(j\u0002`)J(\u0010&\u001a\u00020\u00112\b\b\u0001\u0010*\u001a\u00020\u00162\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010(j\u0004\u0018\u0001`)J&\u0010&\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00032\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010(j\u0004\u0018\u0001`)J\u0006\u0010,\u001a\u00020\u0011J\u001a\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J8\u00101\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0002\b\u0019¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetDigitalTag;", "Lcom/maxkeppeler/sheets/core/Sheet;", "tagPan", "", "(Ljava/lang/String;)V", "binding", "Lcom/easytrip/user/databinding/LayoutCustomSheetDigitalTagBinding;", "dialogTag", "getDialogTag", "()Ljava/lang/String;", "tagDetailViewModel", "Lcom/easytrip/user/cases/tagDetail/TagDetailViewModel;", "getTagDetailViewModel", "()Lcom/easytrip/user/cases/tagDetail/TagDetailViewModel;", "tagDetailViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "build", "ctx", "Landroid/content/Context;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", "func", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetDigitalTag;", "convert", "Landroid/graphics/Bitmap;", "base64Str", "endLoadingBehavior", "getBase64", "dataAPI", "initView", "tagDetailData", "Lcom/easytrip/user/core/models/TagDetailData;", "onCreateLayoutView", "Landroid/view/View;", "onPositive", "positiveListener", "Lkotlin/Function0;", "Lcom/easytrip/user/ui/customViews/customSheet/PositiveListenerTooltipDigitalTag;", "positiveRes", "positiveText", "onPositiveInVisible", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "Landroid/os/Bundle;", "show", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomSheetDigitalTag extends Sheet {
    private LayoutCustomSheetDigitalTagBinding binding;
    private final String dialogTag;

    /* renamed from: tagDetailViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagDetailViewModel;
    private final String tagPan;

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment
    public String getDialogTag() {
        return this.dialogTag;
    }

    private final TagDetailViewModel getTagDetailViewModel() {
        return (TagDetailViewModel) this.tagDetailViewModel.getValue();
    }

    public final void onPositive(Function0<Unit> positiveListener) {
        Intrinsics.checkNotNullParameter(positiveListener, "positiveListener");
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetDigitalTag customSheetDigitalTag, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        customSheetDigitalTag.onPositive(i, (Function0<Unit>) function0);
    }

    public final void onPositive(int positiveRes, Function0<Unit> positiveListener) {
        setPositiveText(getWindowContext().getString(positiveRes));
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetDigitalTag customSheetDigitalTag, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        customSheetDigitalTag.onPositive(str, (Function0<Unit>) function0);
    }

    public final void onPositive(String positiveText, Function0<Unit> positiveListener) {
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        setPositiveText(positiveText);
        setPositiveListener(positiveListener);
    }

    public final void onPositiveInVisible() {
        setPositiveText("");
    }

    @Override // com.maxkeppeler.sheets.core.Sheet
    public View onCreateLayoutView() {
        LayoutCustomSheetDigitalTagBinding inflate = LayoutCustomSheetDigitalTagBinding.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        View root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View r3, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super.onViewCreated(r3, savedInstanceState);
        getTagDetailViewModel().getTagDetail();
        getTagDetailViewModel().getTagDetailResource().observe(getViewLifecycleOwner(), new CustomSheetDigitalTagKt$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends TagDetailResponse>>, Unit>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$onViewCreated$1

            /* compiled from: CustomSheetDigitalTag.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends TagDetailResponse>> event) {
                invoke2((Event<Resource<TagDetailResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<TagDetailResponse>> event) {
                LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding;
                TagDetailData data;
                Resource<TagDetailResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    CustomSheetDigitalTag customSheetDigitalTag = CustomSheetDigitalTag.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        customSheetDigitalTag.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        customSheetDigitalTag.endLoadingBehavior();
                        layoutCustomSheetDigitalTagBinding = customSheetDigitalTag.binding;
                        if (layoutCustomSheetDigitalTagBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            layoutCustomSheetDigitalTagBinding = null;
                        }
                        TextView textView = layoutCustomSheetDigitalTagBinding.txtTagPan;
                        String msg = contentIfNotHandled.getMsg();
                        textView.setText((msg == null || msg.length() == 0) ? customSheetDigitalTag.getString(R.string.error_request) : contentIfNotHandled.getMsg());
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    customSheetDigitalTag.endLoadingBehavior();
                    TagDetailResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    customSheetDigitalTag.initView(data);
                    FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(customSheetDigitalTag.requireContext());
                    Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                    ParametersBuilder parametersBuilder = new ParametersBuilder();
                    parametersBuilder.param("tag_digital_show", "Se mostró un tag digital");
                    firebaseAnalytics.logEvent("tag_digital_show", parametersBuilder.getZza());
                }
            }
        }));
    }

    public final void initView(TagDetailData tagDetailData) {
        String image = tagDetailData.getImage();
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding = null;
        if (image != null && image.length() != 0) {
            String base64 = getBase64(tagDetailData.getImage());
            LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding2 = this.binding;
            if (layoutCustomSheetDigitalTagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutCustomSheetDigitalTagBinding2 = null;
            }
            layoutCustomSheetDigitalTagBinding2.imgBarCode.setImageBitmap(convert(base64));
            LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding3 = this.binding;
            if (layoutCustomSheetDigitalTagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutCustomSheetDigitalTagBinding3 = null;
            }
            layoutCustomSheetDigitalTagBinding3.txtTagPan.setText(tagDetailData.getTagPan());
            LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding4 = this.binding;
            if (layoutCustomSheetDigitalTagBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                layoutCustomSheetDigitalTagBinding = layoutCustomSheetDigitalTagBinding4;
            }
            layoutCustomSheetDigitalTagBinding.txtVehicleAlias.setText(tagDetailData.getVehicleAlias());
            return;
        }
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding5 = this.binding;
        if (layoutCustomSheetDigitalTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding5 = null;
        }
        layoutCustomSheetDigitalTagBinding5.txtTagPan.setText("");
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding6 = this.binding;
        if (layoutCustomSheetDigitalTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutCustomSheetDigitalTagBinding = layoutCustomSheetDigitalTagBinding6;
        }
        layoutCustomSheetDigitalTagBinding.txtVehicleAlias.setText("");
    }

    private final String getBase64(String dataAPI) {
        String str = (String) StringsKt.split$default((CharSequence) dataAPI, new String[]{LogWriteConstants.SPLIT}, false, 0, 6, (Object) null).get(1);
        String str2 = str;
        return (str2 == null || str2.length() == 0) ? "" : str;
    }

    public final Bitmap convert(String base64Str) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(base64Str, "base64Str");
        String substring = base64Str.substring(StringsKt.indexOf$default((CharSequence) base64Str, LogWriteConstants.SPLIT, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        byte[] decode = Base64.decode(substring, 0);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public final void endLoadingBehavior() {
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding = this.binding;
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding2 = null;
        if (layoutCustomSheetDigitalTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding = null;
        }
        layoutCustomSheetDigitalTagBinding.loader.setVisibility(8);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding3 = this.binding;
        if (layoutCustomSheetDigitalTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding3 = null;
        }
        layoutCustomSheetDigitalTagBinding3.auxLinear.setVisibility(0);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding4 = this.binding;
        if (layoutCustomSheetDigitalTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding4 = null;
        }
        layoutCustomSheetDigitalTagBinding4.txtTagPan.setVisibility(0);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding5 = this.binding;
        if (layoutCustomSheetDigitalTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutCustomSheetDigitalTagBinding2 = layoutCustomSheetDigitalTagBinding5;
        }
        layoutCustomSheetDigitalTagBinding2.txtVehicleAlias.setVisibility(0);
    }

    public final void beginLoadingBehavior() {
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding = this.binding;
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding2 = null;
        if (layoutCustomSheetDigitalTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding = null;
        }
        layoutCustomSheetDigitalTagBinding.loader.setVisibility(0);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding3 = this.binding;
        if (layoutCustomSheetDigitalTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding3 = null;
        }
        layoutCustomSheetDigitalTagBinding3.auxLinear.setVisibility(4);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding4 = this.binding;
        if (layoutCustomSheetDigitalTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetDigitalTagBinding4 = null;
        }
        layoutCustomSheetDigitalTagBinding4.txtTagPan.setVisibility(4);
        LayoutCustomSheetDigitalTagBinding layoutCustomSheetDigitalTagBinding5 = this.binding;
        if (layoutCustomSheetDigitalTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutCustomSheetDigitalTagBinding2 = layoutCustomSheetDigitalTagBinding5;
        }
        layoutCustomSheetDigitalTagBinding2.txtVehicleAlias.setVisibility(4);
    }

    public static /* synthetic */ CustomSheetDigitalTag build$default(CustomSheetDigitalTag customSheetDigitalTag, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetDigitalTag.build(context, num, function1);
    }

    public final CustomSheetDigitalTag build(Context ctx, Integer r3, Function1<? super CustomSheetDigitalTag, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        return this;
    }

    public static /* synthetic */ CustomSheetDigitalTag show$default(CustomSheetDigitalTag customSheetDigitalTag, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetDigitalTag.show(context, num, function1);
    }

    public final CustomSheetDigitalTag show(Context ctx, Integer r3, Function1<? super CustomSheetDigitalTag, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        show();
        return this;
    }

    public CustomSheetDigitalTag(String tagPan) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        this.tagPan = tagPan;
        this.dialogTag = "CustomSheet";
        final CustomSheetDigitalTag customSheetDigitalTag = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$tagDetailViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                String str;
                Context requireContext = CustomSheetDigitalTag.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                TokenManager tokenManager = new TokenManager(requireContext);
                str = CustomSheetDigitalTag.this.tagPan;
                return new TagDetailViewModelFactory(tokenManager, str);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function03 = null;
        this.tagDetailViewModel = FragmentViewModelLazyKt.createViewModelLazy(customSheetDigitalTag, Reflection.getOrCreateKotlinClass(TagDetailViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(Lazy.this);
                return m3794viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function04 = Function0.this;
                if (function04 != null && (creationExtras = (CreationExtras) function04.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function0);
    }
}
