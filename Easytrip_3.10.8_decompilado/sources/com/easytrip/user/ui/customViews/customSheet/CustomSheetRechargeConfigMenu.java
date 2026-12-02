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

/* compiled from: CustomSheetRechargeConfigMenu.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J8\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00042\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u001aJ(\u0010\u0018\u001a\u00020\u00042\b\b\u0001\u0010\u001b\u001a\u00020\u00112\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u001aJ&\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\n2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u001aJ\u0006\u0010\u001d\u001a\u00020\u0004J\u001a\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J8\u0010\"\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0015R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetRechargeConfigMenu;", "Lcom/maxkeppeler/sheets/core/Sheet;", "actionRechargeConfig", "Lkotlin/Function0;", "", "actionCancelRechargeConfig", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "binding", "Lcom/easytrip/user/databinding/LayoutCustomSheetRechargeConfigMenuBinding;", "dialogTag", "", "getDialogTag", "()Ljava/lang/String;", "build", "ctx", "Landroid/content/Context;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", "func", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetRechargeConfigMenu;", "onCreateLayoutView", "Landroid/view/View;", "onPositive", "positiveListener", "Lcom/easytrip/user/ui/customViews/customSheet/PositiveListenerRechargeConfigMenu;", "positiveRes", "positiveText", "onPositiveInVisible", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "Landroid/os/Bundle;", "show", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomSheetRechargeConfigMenu extends Sheet {
    private final Function0<Unit> actionCancelRechargeConfig;
    private final Function0<Unit> actionRechargeConfig;
    private LayoutCustomSheetRechargeConfigMenuBinding binding;
    private final String dialogTag;

    public CustomSheetRechargeConfigMenu(Function0<Unit> actionRechargeConfig, Function0<Unit> actionCancelRechargeConfig) {
        Intrinsics.checkNotNullParameter(actionRechargeConfig, "actionRechargeConfig");
        Intrinsics.checkNotNullParameter(actionCancelRechargeConfig, "actionCancelRechargeConfig");
        this.actionRechargeConfig = actionRechargeConfig;
        this.actionCancelRechargeConfig = actionCancelRechargeConfig;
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
    public static /* synthetic */ void onPositive$default(CustomSheetRechargeConfigMenu customSheetRechargeConfigMenu, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        customSheetRechargeConfigMenu.onPositive(i, (Function0<Unit>) function0);
    }

    public final void onPositive(int positiveRes, Function0<Unit> positiveListener) {
        setPositiveText(getWindowContext().getString(positiveRes));
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetRechargeConfigMenu customSheetRechargeConfigMenu, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        customSheetRechargeConfigMenu.onPositive(str, (Function0<Unit>) function0);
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
        layoutCustomSheetRechargeConfigMenuBinding.txtRechargeConfigLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetRechargeConfigMenu$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomSheetRechargeConfigMenu.onViewCreated$lambda$1(CustomSheetRechargeConfigMenu.this, view);
            }
        });
        LayoutCustomSheetRechargeConfigMenuBinding layoutCustomSheetRechargeConfigMenuBinding3 = this.binding;
        if (layoutCustomSheetRechargeConfigMenuBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutCustomSheetRechargeConfigMenuBinding2 = layoutCustomSheetRechargeConfigMenuBinding3;
        }
        layoutCustomSheetRechargeConfigMenuBinding2.txtCancelRechargeConfigLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetRechargeConfigMenu$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomSheetRechargeConfigMenu.onViewCreated$lambda$2(CustomSheetRechargeConfigMenu.this, view);
            }
        });
    }

    public static final void onViewCreated$lambda$1(CustomSheetRechargeConfigMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.actionRechargeConfig.invoke();
        this$0.dismiss();
    }

    public static final void onViewCreated$lambda$2(CustomSheetRechargeConfigMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.actionCancelRechargeConfig.invoke();
        this$0.dismiss();
    }

    public static /* synthetic */ CustomSheetRechargeConfigMenu build$default(CustomSheetRechargeConfigMenu customSheetRechargeConfigMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetRechargeConfigMenu.build(context, num, function1);
    }

    public final CustomSheetRechargeConfigMenu build(Context ctx, Integer r3, Function1<? super CustomSheetRechargeConfigMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        return this;
    }

    public static /* synthetic */ CustomSheetRechargeConfigMenu show$default(CustomSheetRechargeConfigMenu customSheetRechargeConfigMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetRechargeConfigMenu.show(context, num, function1);
    }

    public final CustomSheetRechargeConfigMenu show(Context ctx, Integer r3, Function1<? super CustomSheetRechargeConfigMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(r3);
        func.invoke(this);
        show();
        return this;
    }
}
