package com.easytrip.user.ui.customViews.customSheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.easytrip.user.databinding.LayoutCustomSheetRechargeConfigMenuBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.maxkeppeler.sheets.core.Sheet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomSheetTwoOptionsMenu.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\tJ8\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0010\u0010\u001c\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u001dJ(\u0010\u001b\u001a\u00020\u00062\b\b\u0001\u0010\u001e\u001a\u00020\u00132\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u001dJ&\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00032\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u001dJ\u0006\u0010 \u001a\u00020\u0006J\u001a\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J8\u0010%\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetTwoOptionsMenu;", "Lcom/maxkeppeler/sheets/core/Sheet;", "firstMessage", "", "firstAction", "Lkotlin/Function0;", "", "secondMessage", "secondAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "binding", "Lcom/easytrip/user/databinding/LayoutCustomSheetRechargeConfigMenuBinding;", "dialogTag", "getDialogTag", "()Ljava/lang/String;", "build", "ctx", "Landroid/content/Context;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", "func", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetTwoOptionsMenu;", "onCreateLayoutView", "Landroid/view/View;", "onDestroyView", "onPositive", "positiveListener", "Lcom/easytrip/user/ui/customViews/customSheet/PositiveListenerTwoOptionsMenu;", "positiveRes", "positiveText", "onPositiveInVisible", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "Landroid/os/Bundle;", "show", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomSheetTwoOptionsMenu extends Sheet {
    private LayoutCustomSheetRechargeConfigMenuBinding binding;
    private final String dialogTag;
    private final Function0<Unit> firstAction;
    private final String firstMessage;
    private final Function0<Unit> secondAction;
    private final String secondMessage;

    public CustomSheetTwoOptionsMenu(String firstMessage, Function0<Unit> firstAction, String secondMessage, Function0<Unit> secondAction) {
        Intrinsics.checkNotNullParameter(firstMessage, "firstMessage");
        Intrinsics.checkNotNullParameter(firstAction, "firstAction");
        Intrinsics.checkNotNullParameter(secondMessage, "secondMessage");
        Intrinsics.checkNotNullParameter(secondAction, "secondAction");
        this.firstMessage = firstMessage;
        this.firstAction = firstAction;
        this.secondMessage = secondMessage;
        this.secondAction = secondAction;
        this.dialogTag = "CustomSheet";
    }

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment
    public String getDialogTag() {
        return this.dialogTag;
    }

    public final void onPositive(Function0<Unit> positiveListener) {
        Intrinsics.checkNotNullParameter(positiveListener, "positiveListener");
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetTwoOptionsMenu customSheetTwoOptionsMenu, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        customSheetTwoOptionsMenu.onPositive(i, (Function0<Unit>) function0);
    }

    public final void onPositive(int positiveRes, Function0<Unit> positiveListener) {
        setPositiveText(getWindowContext().getString(positiveRes));
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetTwoOptionsMenu customSheetTwoOptionsMenu, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        customSheetTwoOptionsMenu.onPositive(str, (Function0<Unit>) function0);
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
        LayoutCustomSheetRechargeConfigMenuBinding inflate = LayoutCustomSheetRechargeConfigMenuBinding.inflate(LayoutInflater.from(getActivity()));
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
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding = this.binding;
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding2 = null;
        if (layoutCustomSheetRechargeConfigMenuBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetRechargeConfigMenuBinding = null;
        }
        layoutCustomSheetRechargeConfigMenuBinding.txtRechargeConfigLabel.setText(this.firstMessage);
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding3 = this.binding;
        if (layoutCustomSheetRechargeConfigMenuBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetRechargeConfigMenuBinding3 = null;
        }
        layoutCustomSheetRechargeConfigMenuBinding3.txtRechargeConfigLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTwoOptionsMenu$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomSheetTwoOptionsMenu.onViewCreated$lambda$1(CustomSheetTwoOptionsMenu.this, view);
            }
        });
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding4 = this.binding;
        if (layoutCustomSheetRechargeConfigMenuBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetRechargeConfigMenuBinding4 = null;
        }
        layoutCustomSheetRechargeConfigMenuBinding4.txtCancelRechargeConfigLabel.setText(this.secondMessage);
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding5 = this.binding;
        if (layoutCustomSheetRechargeConfigMenuBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutCustomSheetRechargeConfigMenuBinding2 = layoutCustomSheetRechargeConfigMenuBinding5;
        }
        layoutCustomSheetRechargeConfigMenuBinding2.txtCancelRechargeConfigLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTwoOptionsMenu$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomSheetTwoOptionsMenu.onViewCreated$lambda$2(CustomSheetTwoOptionsMenu.this, view);
            }
        });
    }

    public static final void onViewCreated$lambda$1(CustomSheetTwoOptionsMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.firstAction.invoke();
        this$0.dismiss();
    }

    public static final void onViewCreated$lambda$2(CustomSheetTwoOptionsMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.secondAction.invoke();
        this$0.dismiss();
    }

    public static /* synthetic */ CustomSheetTwoOptionsMenu build$default(CustomSheetTwoOptionsMenu customSheetTwoOptionsMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetTwoOptionsMenu.build(context, num, function1);
    }

    public final CustomSheetTwoOptionsMenu build(Context ctx, Integer r3, Function1<? super CustomSheetTwoOptionsMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        return this;
    }

    public static /* synthetic */ CustomSheetTwoOptionsMenu show$default(CustomSheetTwoOptionsMenu customSheetTwoOptionsMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetTwoOptionsMenu.show(context, num, function1);
    }

    public final CustomSheetTwoOptionsMenu show(Context ctx, Integer r3, Function1<? super CustomSheetTwoOptionsMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        show();
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding = this.binding;
        if (layoutCustomSheetRechargeConfigMenuBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutCustomSheetRechargeConfigMenuBinding = null;
        }
        layoutCustomSheetRechargeConfigMenuBinding.unbind();
    }
}
