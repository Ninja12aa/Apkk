package com.maxkeppeler.sheets.core.views;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.framework.common.EmuiUtil;
import com.maxkeppeler.sheets.core.utils.DisplayExtKt;
import com.maxkeppeler.sheets.core.utils.ThemeExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SheetsButtonToggleGroup.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010:\u001a\u00020*H\u0002J\b\u0010;\u001a\u00020*H\u0002J\u001e\u0010(\u001a\u00020*2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0)j\u0002`+J\u0014\u0010,\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-J\u0018\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020?H\u0002J\u000e\u0010@\u001a\u00020*2\u0006\u0010'\u001a\u00020\u0007R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b%\u0010\u0016R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*\u0018\u00010)j\u0004\u0018\u0001`+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b0\u0010\u0016R\u000e\u00102\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u00106R\u001b\u00107\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b8\u0010\u0016¨\u0006A"}, d2 = {"Lcom/maxkeppeler/sheets/core/views/SheetButtonToggleGroup;", "Landroid/widget/HorizontalScrollView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "BG_STATES", "", "", "getBG_STATES", "()[[I", "[[I", "RIPPLE_STATES", "STROKE_COLORS", "STROKE_STATES", "TEXT_COLORS", "TEXT_STATES", "backgroundColor", "getBackgroundColor", "()I", "backgroundColor$delegate", "Lkotlin/Lazy;", "bgColors", "getBgColors", "()[I", "buttonTextBaseColor", "getButtonTextBaseColor", "buttonTextBaseColor$delegate", "buttons", "", "Lcom/google/android/material/button/MaterialButton;", "group", "Lcom/google/android/material/button/MaterialButtonToggleGroup;", "highlightColor", "getHighlightColor", "highlightColor$delegate", FirebaseAnalytics.Param.INDEX, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "Lcom/maxkeppeler/sheets/core/views/ButtonToggleGroupSelectionListener;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "", "", "primaryColor", EmuiUtil.GET_PRIMARY_COLOR, "primaryColor$delegate", "rippleColors", "scrollListener", "Lcom/google/android/material/button/MaterialButtonToggleGroup$OnButtonCheckedListener;", "selectedIndex", "Ljava/lang/Integer;", "strokeBaseColor", "getStrokeBaseColor", "strokeBaseColor$delegate", "addAutoScrollIfNecessary", "createButtons", "select", "i", "isChecked", "", "selected", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class SheetButtonToggleGroup extends HorizontalScrollView {
    private final int[][] BG_STATES;
    private final int[][] RIPPLE_STATES;
    private final int[] STROKE_COLORS;
    private final int[][] STROKE_STATES;
    private final int[] TEXT_COLORS;
    private final int[][] TEXT_STATES;

    /* renamed from: backgroundColor$delegate, reason: from kotlin metadata */
    private final Lazy backgroundColor;
    private final int[] bgColors;

    /* renamed from: buttonTextBaseColor$delegate, reason: from kotlin metadata */
    private final Lazy buttonTextBaseColor;
    private List<MaterialButton> buttons;
    private MaterialButtonToggleGroup group;

    /* renamed from: highlightColor$delegate, reason: from kotlin metadata */
    private final Lazy highlightColor;
    private int index;
    private Function1<? super Integer, Unit> listener;
    private List<String> options;

    /* renamed from: primaryColor$delegate, reason: from kotlin metadata */
    private final Lazy primaryColor;
    private final int[] rippleColors;
    private final MaterialButtonToggleGroup.OnButtonCheckedListener scrollListener;
    private Integer selectedIndex;

    /* renamed from: strokeBaseColor$delegate, reason: from kotlin metadata */
    private final Lazy strokeBaseColor;

    public SheetButtonToggleGroup(Context context) {
        this(context, null, 0, 6, null);
    }

    public SheetButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final int getBackgroundColor() {
        return ((Number) this.backgroundColor.getValue()).intValue();
    }

    private final int getButtonTextBaseColor() {
        return ((Number) this.buttonTextBaseColor.getValue()).intValue();
    }

    private final int getHighlightColor() {
        return ((Number) this.highlightColor.getValue()).intValue();
    }

    private final int getPrimaryColor() {
        return ((Number) this.primaryColor.getValue()).intValue();
    }

    private final int getStrokeBaseColor() {
        return ((Number) this.strokeBaseColor.getValue()).intValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SheetButtonToggleGroup(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? R.attr.horizontalScrollViewStyle : i);
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetButtonToggleGroup(final Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.options = CollectionsKt.emptyList();
        this.buttons = new ArrayList();
        final MaterialButtonToggleGroup materialButtonToggleGroup = new MaterialButtonToggleGroup(ctx);
        materialButtonToggleGroup.setSingleSelection(false);
        materialButtonToggleGroup.setClipToPadding(false);
        materialButtonToggleGroup.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$$special$$inlined$apply$lambda$1
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup2, int i2, boolean z) {
                this.select(materialButtonToggleGroup2.indexOfChild((MaterialButton) MaterialButtonToggleGroup.this.findViewById(i2)), z);
            }
        });
        Unit unit = Unit.INSTANCE;
        this.group = materialButtonToggleGroup;
        this.primaryColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$primaryColor$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                Context context = SheetButtonToggleGroup.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                return ThemeExtKt.getPrimaryColor(context);
            }
        });
        this.highlightColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$highlightColor$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return ThemeExtKt.getHighlightColor(ctx);
            }
        });
        this.buttonTextBaseColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$buttonTextBaseColor$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return ThemeExtKt.colorOfAttr(ctx, com.maxkeppeler.sheets.R.attr.colorOnSurface);
            }
        });
        this.backgroundColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$backgroundColor$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return ThemeExtKt.colorOfAttr(ctx, R.attr.colorBackground);
            }
        });
        this.strokeBaseColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$strokeBaseColor$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return ThemeExtKt.colorOfAttr(ctx, com.maxkeppeler.sheets.R.attr.colorOnSurface);
            }
        });
        this.TEXT_STATES = new int[][]{new int[]{R.attr.state_enabled, R.attr.state_checkable, R.attr.state_checked}, new int[]{R.attr.state_enabled, R.attr.state_checkable, -16842912}, new int[]{R.attr.state_enabled}, new int[0]};
        this.TEXT_COLORS = new int[]{getPrimaryColor(), ThemeExtKt.withAlpha(getButtonTextBaseColor(), 0.6f), getPrimaryColor(), ThemeExtKt.withAlpha(getButtonTextBaseColor(), 0.38f)};
        this.STROKE_STATES = new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}};
        this.STROKE_COLORS = new int[]{getPrimaryColor(), ThemeExtKt.withAlpha(getStrokeBaseColor(), 0.12f)};
        this.RIPPLE_STATES = new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused, R.attr.state_hovered}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_hovered}, new int[]{0}};
        this.rippleColors = new int[]{getHighlightColor(), getHighlightColor(), getHighlightColor(), getHighlightColor(), 0};
        this.BG_STATES = new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}};
        this.bgColors = new int[]{getHighlightColor(), 0};
        setClipToPadding(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.group);
        this.scrollListener = new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$scrollListener$1
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup2, int i2, boolean z) {
                List list;
                int indexOfChild = materialButtonToggleGroup2.indexOfChild((MaterialButton) SheetButtonToggleGroup.this.findViewById(i2));
                list = SheetButtonToggleGroup.this.buttons;
                List subList = list.subList(0, indexOfChild);
                MaterialButton materialButton = (MaterialButton) CollectionsKt.lastOrNull(subList);
                int width = materialButton != null ? materialButton.getWidth() : 0;
                Iterator it = subList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    i3 += ((MaterialButton) it.next()).getWidth();
                }
                SheetButtonToggleGroup.this.smoothScrollTo((int) (i3 - (width * 1.5d)), 0);
            }
        };
    }

    public final int[][] getBG_STATES() {
        return this.BG_STATES;
    }

    public final int[] getBgColors() {
        return this.bgColors;
    }

    public final void listener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void selected(int index) {
        this.selectedIndex = Integer.valueOf(index);
    }

    public final void options(List<String> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        createButtons();
    }

    private final void createButtons() {
        int i = 0;
        for (Object obj : this.options) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            MaterialButton materialButton = new MaterialButton(getContext(), null, com.maxkeppeler.sheets.R.attr.materialButtonOutlinedStyle);
            materialButton.setText(str);
            materialButton.setTag(str + i);
            materialButton.setMinWidth(0);
            materialButton.setMinimumWidth(DisplayExtKt.toDp(16));
            ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel().toBuilder();
            builder.setAllCorners(0, DisplayExtKt.getDp(8));
            Unit unit = Unit.INSTANCE;
            materialButton.setShapeAppearanceModel(builder.build());
            materialButton.setTextColor(new ColorStateList(this.TEXT_STATES, this.TEXT_COLORS));
            materialButton.setStrokeColor(new ColorStateList(this.STROKE_STATES, this.STROKE_COLORS));
            materialButton.setRippleColor(new ColorStateList(this.RIPPLE_STATES, this.rippleColors));
            materialButton.setBackgroundTintList(new ColorStateList(this.BG_STATES, this.bgColors));
            this.buttons.add(materialButton);
            this.group.addView(materialButton);
            i = i2;
        }
        addAutoScrollIfNecessary();
        Integer num = this.selectedIndex;
        if (num != null) {
            this.buttons.get(num.intValue()).setChecked(true);
        }
    }

    private final void addAutoScrollIfNecessary() {
        post(new Runnable() { // from class: com.maxkeppeler.sheets.core.views.SheetButtonToggleGroup$addAutoScrollIfNecessary$1
            @Override // java.lang.Runnable
            public final void run() {
                MaterialButtonToggleGroup materialButtonToggleGroup;
                MaterialButtonToggleGroup materialButtonToggleGroup2;
                MaterialButtonToggleGroup.OnButtonCheckedListener onButtonCheckedListener;
                MaterialButtonToggleGroup materialButtonToggleGroup3;
                MaterialButtonToggleGroup.OnButtonCheckedListener onButtonCheckedListener2;
                materialButtonToggleGroup = SheetButtonToggleGroup.this.group;
                if (materialButtonToggleGroup.getWidth() > SheetButtonToggleGroup.this.getWidth()) {
                    materialButtonToggleGroup3 = SheetButtonToggleGroup.this.group;
                    onButtonCheckedListener2 = SheetButtonToggleGroup.this.scrollListener;
                    materialButtonToggleGroup3.addOnButtonCheckedListener(onButtonCheckedListener2);
                } else {
                    materialButtonToggleGroup2 = SheetButtonToggleGroup.this.group;
                    onButtonCheckedListener = SheetButtonToggleGroup.this.scrollListener;
                    materialButtonToggleGroup2.removeOnButtonCheckedListener(onButtonCheckedListener);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void select(int i, boolean isChecked) {
        int i2 = this.index;
        if (i2 == i || !isChecked) {
            this.buttons.get(i2).setChecked(true);
            return;
        }
        this.index = i;
        Function1<? super Integer, Unit> function1 = this.listener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        this.buttons.get(i2).setChecked(false);
    }
}
