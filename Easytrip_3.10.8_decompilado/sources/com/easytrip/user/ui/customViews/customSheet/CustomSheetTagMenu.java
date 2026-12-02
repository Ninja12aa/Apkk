package com.easytrip.user.ui.customViews.customSheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.easytrip.user.R;
import com.easytrip.user.databinding.LayoutSheetCustomTagMenuBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.maxkeppeler.sheets.core.Sheet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomSheetTagMenu.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bk\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\rB\u0005¢\u0006\u0002\u0010\u000eJ8\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0002\b\u001c¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00072\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\"J(\u0010 \u001a\u00020\u00072\b\b\u0001\u0010#\u001a\u00020\u00192\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\"J&\u0010 \u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00122\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\"J\u0006\u0010%\u001a\u00020\u0007J\u001a\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J8\u0010*\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0002\b\u001c¢\u0006\u0002\u0010\u001dR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetTagMenu;", "Lcom/maxkeppeler/sheets/core/Sheet;", "tagActived", "", "isTagIndividual", "actionlimitTag", "Lkotlin/Function0;", "", "actionDigitalTag", "actionEditTag", "actionActiveTag", "actionDeactiveTag", "actionCancelTag", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "()V", "binding", "Lcom/easytrip/user/databinding/LayoutSheetCustomTagMenuBinding;", "dialogTag", "", "getDialogTag", "()Ljava/lang/String;", "build", "ctx", "Landroid/content/Context;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", "func", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lcom/easytrip/user/ui/customViews/customSheet/CustomSheetTagMenu;", "onCreateLayoutView", "Landroid/view/View;", "onPositive", "positiveListener", "Lcom/easytrip/user/ui/customViews/customSheet/PositiveListenerTagMenu;", "positiveRes", "positiveText", "onPositiveInVisible", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "Landroid/os/Bundle;", "show", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomSheetTagMenu extends Sheet {
    private Function0<Unit> actionActiveTag;
    private Function0<Unit> actionCancelTag;
    private Function0<Unit> actionDeactiveTag;
    private Function0<Unit> actionDigitalTag;
    private Function0<Unit> actionEditTag;
    private Function0<Unit> actionlimitTag;
    private LayoutSheetCustomTagMenuBinding binding;
    private final String dialogTag;
    private boolean isTagIndividual;
    private boolean tagActived;

    public CustomSheetTagMenu() {
        this.dialogTag = "CustomSheet";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSheetTagMenu(boolean z, boolean z2, Function0<Unit> actionlimitTag, Function0<Unit> actionDigitalTag, Function0<Unit> actionEditTag, Function0<Unit> actionActiveTag, Function0<Unit> actionDeactiveTag, Function0<Unit> actionCancelTag) {
        this();
        Intrinsics.checkNotNullParameter(actionlimitTag, "actionlimitTag");
        Intrinsics.checkNotNullParameter(actionDigitalTag, "actionDigitalTag");
        Intrinsics.checkNotNullParameter(actionEditTag, "actionEditTag");
        Intrinsics.checkNotNullParameter(actionActiveTag, "actionActiveTag");
        Intrinsics.checkNotNullParameter(actionDeactiveTag, "actionDeactiveTag");
        Intrinsics.checkNotNullParameter(actionCancelTag, "actionCancelTag");
        this.tagActived = z;
        this.isTagIndividual = z2;
        this.actionlimitTag = actionlimitTag;
        this.actionDigitalTag = actionDigitalTag;
        this.actionEditTag = actionEditTag;
        this.actionActiveTag = actionActiveTag;
        this.actionDeactiveTag = actionDeactiveTag;
        this.actionCancelTag = actionCancelTag;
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
    public static /* synthetic */ void onPositive$default(CustomSheetTagMenu customSheetTagMenu, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        customSheetTagMenu.onPositive(i, (Function0<Unit>) function0);
    }

    public final void onPositive(int positiveRes, Function0<Unit> positiveListener) {
        setPositiveText(getWindowContext().getString(positiveRes));
        setPositiveListener(positiveListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onPositive$default(CustomSheetTagMenu customSheetTagMenu, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        customSheetTagMenu.onPositive(str, (Function0<Unit>) function0);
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
        LayoutSheetCustomTagMenuBinding inflate = LayoutSheetCustomTagMenuBinding.inflate(LayoutInflater.from(getActivity()));
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        View root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.maxkeppeler.sheets.core.Sheet, com.maxkeppeler.sheets.core.SheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding = null;
        if (!this.tagActived) {
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding2 = this.binding;
            if (layoutSheetCustomTagMenuBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding2 = null;
            }
            layoutSheetCustomTagMenuBinding2.txtActiveDeactivateTag.setText(getString(R.string.message_bottom_sheet_tags_active_tag));
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding3 = this.binding;
            if (layoutSheetCustomTagMenuBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding3 = null;
            }
            layoutSheetCustomTagMenuBinding3.txtActiveDeactivateTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CustomSheetTagMenu.onViewCreated$lambda$2(CustomSheetTagMenu.this, view2);
                }
            });
        } else {
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding4 = this.binding;
            if (layoutSheetCustomTagMenuBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding4 = null;
            }
            layoutSheetCustomTagMenuBinding4.txtActiveDeactivateTag.setText(getString(R.string.message_bottom_sheet_tags_desactive_tag));
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding5 = this.binding;
            if (layoutSheetCustomTagMenuBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding5 = null;
            }
            layoutSheetCustomTagMenuBinding5.txtActiveDeactivateTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CustomSheetTagMenu.onViewCreated$lambda$4(CustomSheetTagMenu.this, view2);
                }
            });
        }
        if (this.isTagIndividual) {
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding6 = this.binding;
            if (layoutSheetCustomTagMenuBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding6 = null;
            }
            layoutSheetCustomTagMenuBinding6.txtLimitTag.setVisibility(8);
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding7 = this.binding;
            if (layoutSheetCustomTagMenuBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding7 = null;
            }
            layoutSheetCustomTagMenuBinding7.auxLineLimitTag.setVisibility(8);
        } else {
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding8 = this.binding;
            if (layoutSheetCustomTagMenuBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding8 = null;
            }
            layoutSheetCustomTagMenuBinding8.txtLimitTag.setVisibility(0);
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding9 = this.binding;
            if (layoutSheetCustomTagMenuBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding9 = null;
            }
            layoutSheetCustomTagMenuBinding9.auxLineLimitTag.setVisibility(0);
            LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding10 = this.binding;
            if (layoutSheetCustomTagMenuBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSheetCustomTagMenuBinding10 = null;
            }
            layoutSheetCustomTagMenuBinding10.txtLimitTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CustomSheetTagMenu.onViewCreated$lambda$6(CustomSheetTagMenu.this, view2);
                }
            });
        }
        LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding11 = this.binding;
        if (layoutSheetCustomTagMenuBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSheetCustomTagMenuBinding11 = null;
        }
        layoutSheetCustomTagMenuBinding11.txtDigitalTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CustomSheetTagMenu.onViewCreated$lambda$8(CustomSheetTagMenu.this, view2);
            }
        });
        LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding12 = this.binding;
        if (layoutSheetCustomTagMenuBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSheetCustomTagMenuBinding12 = null;
        }
        layoutSheetCustomTagMenuBinding12.txtEditTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CustomSheetTagMenu.onViewCreated$lambda$10(CustomSheetTagMenu.this, view2);
            }
        });
        LayoutSheetCustomTagMenuBinding layoutSheetCustomTagMenuBinding13 = this.binding;
        if (layoutSheetCustomTagMenuBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSheetCustomTagMenuBinding = layoutSheetCustomTagMenuBinding13;
        }
        layoutSheetCustomTagMenuBinding.txtTagCancel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CustomSheetTagMenu.onViewCreated$lambda$12(CustomSheetTagMenu.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionActiveTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionDeactiveTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionlimitTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionDigitalTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$10(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionEditTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$12(CustomSheetTagMenu this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionCancelTag;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.dismiss();
    }

    public static /* synthetic */ CustomSheetTagMenu build$default(CustomSheetTagMenu customSheetTagMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetTagMenu.build(context, num, function1);
    }

    public final CustomSheetTagMenu build(Context ctx, Integer width, Function1<? super CustomSheetTagMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(width);
        func.invoke(this);
        return this;
    }

    public static /* synthetic */ CustomSheetTagMenu show$default(CustomSheetTagMenu customSheetTagMenu, Context context, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return customSheetTagMenu.show(context, num, function1);
    }

    public final CustomSheetTagMenu show(Context ctx, Integer width, Function1<? super CustomSheetTagMenu, Unit> func) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(func, "func");
        setWindowContext(ctx);
        setWidth(width);
        func.invoke(this);
        show();
        return this;
    }
}
