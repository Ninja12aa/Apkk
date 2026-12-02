package com.easytrip.user.ui.customViews.customSheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.databinding.LayoutCustomSheetInstalattionsBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.maxkeppeler.sheets.core.Sheet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomGenericTooltipSheetInstalattion.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J8\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00112\u0010\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\u00110\u0018j\u0002`\u0019J(\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u001a\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019J&\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00032\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019J\u0006\u0010\u001c\u001a\u00020\u0011J\u001a\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J8\u0010!\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomGenericTooltipSheetInstalattion;", "Lcom/maxkeppeler/sheets/core/Sheet;", "imageUrl", "", "(Ljava/lang/String;)V", "_binding", "Lcom/easytrip/user/databinding/LayoutCustomSheetInstalattionsBinding;", "dialogTag", "getDialogTag", "()Ljava/lang/String;", "build", "ctx", "Landroid/content/Context;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", "func", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lcom/easytrip/user/ui/customViews/customSheet/CustomGenericTooltipSheetInstalattion;", "onCreateLayoutView", "Landroid/view/View;", "onPositive", "positiveListenerGenericTooltip", "Lkotlin/Function0;", "Lcom/easytrip/user/ui/customViews/customSheet/PositiveListenerGenericTooltipInstalattion;", "positiveRes", "positiveText", "onPositiveInVisible", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "Landroid/os/Bundle;", "show", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomGenericTooltipSheetInstalattion extends Sheet {
    private LayoutCustomSheetInstalattionsBinding _binding;
    private final String dialogTag;
    private final String imageUrl;

    public CustomGenericTooltipSheetInstalattion(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.imageUrl = imageUrl;
        this.dialogTag = "CustomSheet";
    }

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment
    public String getDialogTag() {
        return this.dialogTag;
    }

    public final void onPositive(Function0<Unit> positiveListenerGenericTooltip) {
        Intrinsics.checkNotNullParameter(positiveListenerGenericTooltip, "positiveListenerGenericTooltip");
        setPositiveListener(positiveListenerGenericTooltip);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomGenericTooltipSheetInstalattion customGenericTooltipSheetInstalattion, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        customGenericTooltipSheetInstalattion.onPositive(i, (Function0<Unit>) function0);
    }

    public final void onPositive(int positiveRes, Function0<Unit> positiveListenerGenericTooltip) {
        setPositiveText(getWindowContext().getString(positiveRes));
        setPositiveListener(positiveListenerGenericTooltip);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomGenericTooltipSheetInstalattion customGenericTooltipSheetInstalattion, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        customGenericTooltipSheetInstalattion.onPositive(str, (Function0<Unit>) function0);
    }

    public final void onPositive(String positiveText, Function0<Unit> positiveListenerGenericTooltip) {
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        setPositiveText(positiveText);
        setPositiveListener(positiveListenerGenericTooltip);
    }

    public final void onPositiveInVisible() {
        setPositiveText("");
    }

    @Override // com.maxkeppeler.sheets.core.Sheet
    public View onCreateLayoutView() {
        LayoutCustomSheetInstalattionsBinding inflate = LayoutCustomSheetInstalattionsBinding.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNull(inflate);
        this._binding = inflate;
        View root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View r2, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super.onViewCreated(r2, savedInstanceState);
        RequestBuilder<Drawable> load = Glide.with(requireContext()).load(this.imageUrl);
        LayoutCustomSheetInstalattionsBinding layoutCustomSheetInstalattionsBinding = this._binding;
        if (layoutCustomSheetInstalattionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            layoutCustomSheetInstalattionsBinding = null;
        }
        load.into(layoutCustomSheetInstalattionsBinding.ivZoomInstalattion);
    }

    public static /* synthetic */ CustomGenericTooltipSheetInstalattion build$default(CustomGenericTooltipSheetInstalattion customGenericTooltipSheetInstalattion, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customGenericTooltipSheetInstalattion.build(context, num, function1);
    }

    public final CustomGenericTooltipSheetInstalattion build(Context ctx, Integer r3, Function1<? super CustomGenericTooltipSheetInstalattion, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        return this;
    }

    public static /* synthetic */ CustomGenericTooltipSheetInstalattion show$default(CustomGenericTooltipSheetInstalattion customGenericTooltipSheetInstalattion, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customGenericTooltipSheetInstalattion.show(context, num, function1);
    }

    public final CustomGenericTooltipSheetInstalattion show(Context ctx, Integer r3, Function1<? super CustomGenericTooltipSheetInstalattion, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        show();
        return this;
    }
}
