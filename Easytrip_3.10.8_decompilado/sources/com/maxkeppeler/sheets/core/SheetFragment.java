package com.maxkeppeler.sheets.core;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceFragmentCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.maxkeppeler.sheets.core.utils.DisplayExtKt;
import com.maxkeppeler.sheets.core.utils.Theme;
import com.maxkeppeler.sheets.core.utils.ThemeExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SheetFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 L2\u00020\u0001:\u0001LB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020\bJ\u0010\u0010/\u001a\u00020,2\b\b\u0001\u00101\u001a\u00020\u0004J\u000e\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020\u0019J\u000e\u0010\n\u001a\u00020,2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020\bJ\u0010\u00104\u001a\u00020,2\b\b\u0001\u00106\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020,2\u0006\u0010\u0018\u001a\u00020\u0019J\b\u00107\u001a\u00020,H\u0002J\u0006\u00108\u001a\u00020\u0004J\u0006\u00109\u001a\u00020\bJ\b\u0010:\u001a\u00020\u0004H\u0016J\u0012\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u00020,H\u0016J\b\u0010@\u001a\u00020,H\u0016J\u001a\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020C2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u000e\u0010\u001a\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\u0004J\u0018\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0016J\u0018\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020<2\u0006\u0010E\u001a\u00020\u0004H\u0016J\u0010\u0010I\u001a\u00020,2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010J\u001a\u00020,2\u0006\u0010B\u001a\u00020CH\u0002J\u0006\u0010K\u001a\u00020,J\u000e\u0010E\u001a\u00020,2\u0006\u0010E\u001a\u00020\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u0006\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u0006\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000eR\u001a\u0010&\u001a\u00020'X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006M"}, d2 = {"Lcom/maxkeppeler/sheets/core/SheetFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "behavior", "", "borderStrokeColor", "Ljava/lang/Integer;", "borderStrokeWidthDp", "", "Ljava/lang/Float;", "cornerFamily", "getCornerFamily", "()Ljava/lang/Integer;", "setCornerFamily", "(Ljava/lang/Integer;)V", "cornerRadiusDp", "getCornerRadiusDp", "()Ljava/lang/Float;", "setCornerRadiusDp", "(Ljava/lang/Float;)V", "dialogTag", "", "getDialogTag", "()Ljava/lang/String;", "draggable", "", "peekHeight", "sheetStyle", "Lcom/maxkeppeler/sheets/core/SheetStyle;", "getSheetStyle", "()Lcom/maxkeppeler/sheets/core/SheetStyle;", "setSheetStyle", "(Lcom/maxkeppeler/sheets/core/SheetStyle;)V", "sheetTheme", "Lcom/maxkeppeler/sheets/core/utils/Theme;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "getWidth", "setWidth", "windowContext", "Landroid/content/Context;", "getWindowContext", "()Landroid/content/Context;", "setWindowContext", "(Landroid/content/Context;)V", "", "borderColor", "strokeColor", "borderWidth", "strokeWidthDp", "strokeWidthDpRes", "cancelableOutside", "cancelable", "cornerRadius", "cornerRadiusInDp", "cornerRadiusInDpRes", "fixDecoderViewPadding", "getActualCornerFamily", "getActualCornerRadius", "getTheme", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onStart", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "setStyle", AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE, "theme", "setupDialog", "dialog", "setupSheetBackground", "setupSheetBehavior", "show", "Companion", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public abstract class SheetFragment extends DialogFragment {
    public static final int DEFAULT_CORNER_FAMILY = 0;
    public static final float DEFAULT_CORNER_RADIUS = 16.0f;
    private Integer borderStrokeColor;
    private Float borderStrokeWidthDp;
    private Integer cornerFamily;
    private Float cornerRadiusDp;
    private int peekHeight;
    private Integer width;
    public Context windowContext;
    private final String dialogTag = "SheetFragment";
    private SheetStyle sheetStyle = SheetStyle.BOTTOM_SHEET;
    private Theme sheetTheme = Theme.BOTTOM_SHEET_DAY;
    private boolean draggable = true;
    private int behavior = 3;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SheetStyle.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[SheetStyle.BOTTOM_SHEET.ordinal()] = 1;
            int[] iArr2 = new int[SheetStyle.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[SheetStyle.BOTTOM_SHEET.ordinal()] = 1;
            int[] iArr3 = new int[SheetStyle.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[SheetStyle.BOTTOM_SHEET.ordinal()] = 1;
        }
    }

    public String getDialogTag() {
        return this.dialogTag;
    }

    public Context getWindowContext() {
        Context context = this.windowContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowContext");
        }
        return context;
    }

    public void setWindowContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.windowContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SheetStyle getSheetStyle() {
        return this.sheetStyle;
    }

    protected final void setSheetStyle(SheetStyle sheetStyle) {
        Intrinsics.checkNotNullParameter(sheetStyle, "<set-?>");
        this.sheetStyle = sheetStyle;
    }

    protected final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setWidth(Integer num) {
        this.width = num;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Integer getCornerFamily() {
        return this.cornerFamily;
    }

    protected final void setCornerFamily(Integer num) {
        this.cornerFamily = num;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Float getCornerRadiusDp() {
        return this.cornerRadiusDp;
    }

    protected final void setCornerRadiusDp(Float f) {
        this.cornerRadiusDp = f;
    }

    public final void style(SheetStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.sheetStyle = style;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setStyle(int style, int theme) {
        Theme.Companion companion = Theme.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        Theme inferTheme = companion.inferTheme(requireContext, this.sheetStyle);
        this.sheetTheme = inferTheme;
        super.setStyle(style, inferTheme.getStyleRes());
    }

    public final void cancelableOutside(boolean cancelable) {
        setCancelable(cancelable);
    }

    public final void draggable(boolean draggable) {
        this.draggable = draggable;
    }

    public final void behavior(int behavior) {
        this.behavior = behavior;
    }

    public final void peekHeight(int peekHeight) {
        this.peekHeight = peekHeight;
    }

    public final void cornerFamily(int cornerFamily) {
        this.cornerFamily = Integer.valueOf(cornerFamily);
    }

    public final void cornerRadius(float cornerRadiusInDp) {
        this.cornerRadiusDp = Float.valueOf(cornerRadiusInDp);
    }

    public final void cornerRadius(int cornerRadiusInDpRes) {
        this.cornerRadiusDp = Float.valueOf(getWindowContext().getResources().getDimension(cornerRadiusInDpRes));
    }

    public final void borderWidth(float strokeWidthDp) {
        this.borderStrokeWidthDp = Float.valueOf(strokeWidthDp);
    }

    public final void borderWidth(int strokeWidthDpRes) {
        this.borderStrokeWidthDp = Float.valueOf(getWindowContext().getResources().getDimension(strokeWidthDpRes));
    }

    public final void borderColor(int strokeColor) {
        this.borderStrokeColor = Integer.valueOf(strokeColor);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        Theme.Companion companion = Theme.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        Theme inferTheme = companion.inferTheme(requireContext, this.sheetStyle);
        this.sheetTheme = inferTheme;
        return inferTheme.getStyleRes();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupSheetBehavior(view);
        setupSheetBackground(view);
    }

    private final void setupSheetBehavior(View view) {
        if (this.sheetStyle == SheetStyle.DIALOG) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new SheetFragment$setupSheetBehavior$1(this, view));
    }

    public final int getActualCornerFamily() {
        Integer num = this.cornerFamily;
        if (num == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
            num = ThemeExtKt.getCornerFamily(requireContext);
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final float getActualCornerRadius() {
        Float cornerRadius;
        Float f = this.cornerRadiusDp;
        if (f != null) {
            cornerRadius = Float.valueOf(DisplayExtKt.toDp(f.floatValue()));
        } else {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
            cornerRadius = ThemeExtKt.getCornerRadius(requireContext);
        }
        return cornerRadius != null ? cornerRadius.floatValue() : DisplayExtKt.toDp(16.0f);
    }

    private final void setupSheetBackground(View view) {
        int primaryColor;
        Dialog dialog;
        Window window;
        View decorView;
        if (this.sheetStyle == SheetStyle.DIALOG && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setBackgroundColor(0);
        }
        int actualCornerFamily = getActualCornerFamily();
        float actualCornerRadius = getActualCornerRadius();
        ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel().toBuilder();
        if (WhenMappings.$EnumSwitchMapping$0[this.sheetStyle.ordinal()] == 1) {
            builder.setTopRightCorner(actualCornerFamily, actualCornerRadius);
            builder.setTopLeftCorner(actualCornerFamily, actualCornerRadius);
        } else {
            builder.setAllCorners(actualCornerFamily, actualCornerRadius);
        }
        ShapeAppearanceModel build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "ShapeAppearanceModel().t…      }\n        }.build()");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(build);
        Float f = this.borderStrokeWidthDp;
        if (f != null) {
            float floatValue = f.floatValue();
            float dp = DisplayExtKt.toDp(floatValue);
            Integer num = this.borderStrokeColor;
            if (num != null) {
                primaryColor = num.intValue();
            } else {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
                primaryColor = ThemeExtKt.getPrimaryColor(requireContext);
            }
            materialShapeDrawable.setStroke(dp, primaryColor);
            materialShapeDrawable.setPadding(DisplayExtKt.getDp(floatValue), DisplayExtKt.getDp(floatValue), DisplayExtKt.getDp(floatValue), DisplayExtKt.getDp(floatValue));
        }
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext()");
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(ThemeExtKt.getBottomSheetBackgroundColor(requireContext2, this.sheetTheme.getStyleRes())));
        view.setBackground(materialShapeDrawable);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (WhenMappings.$EnumSwitchMapping$1[this.sheetStyle.ordinal()] == 1) {
            return new BottomSheetDialog(requireContext(), getTheme());
        }
        return new Dialog(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (WhenMappings.$EnumSwitchMapping$2[this.sheetStyle.ordinal()] != 1) {
            if (style == 1 || style == 2) {
                dialog.requestWindowFeature(1);
                return;
            } else {
                if (style != 3) {
                    return;
                }
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
                dialog.requestWindowFeature(1);
                return;
            }
        }
        AppCompatDialog appCompatDialog = (AppCompatDialog) dialog;
        if (style == 1 || style == 2) {
            appCompatDialog.supportRequestWindowFeature(1);
        } else {
            if (style != 3) {
                return;
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.addFlags(24);
            }
            appCompatDialog.supportRequestWindowFeature(1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        fixDecoderViewPadding();
    }

    private final void fixDecoderViewPadding() {
        Dialog dialog;
        Window window;
        View decorView;
        if (this.sheetStyle != SheetStyle.DIALOG || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || decorView.getPaddingStart() != 0) {
            return;
        }
        decorView.setPadding(DisplayExtKt.toDp(16), 0, DisplayExtKt.toDp(16), 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        Window window2;
        super.onResume();
        if (this.sheetStyle == SheetStyle.DIALOG) {
            Dialog dialog = getDialog();
            if (dialog == null || (window2 = dialog.getWindow()) == null) {
                return;
            }
            Integer num = this.width;
            window2.setLayout(num != null ? num.intValue() : -1, -2);
            return;
        }
        Integer num2 = this.width;
        if (num2 != null) {
            int intValue = num2.intValue();
            Dialog dialog2 = getDialog();
            if (dialog2 == null || (window = dialog2.getWindow()) == null) {
                return;
            }
            window.setLayout(intValue, -1);
        }
    }

    public final void show() {
        Object windowContext = getWindowContext();
        if (windowContext instanceof FragmentActivity) {
            show(((FragmentActivity) windowContext).getSupportFragmentManager(), getDialogTag());
            return;
        }
        if (windowContext instanceof AppCompatActivity) {
            show(((AppCompatActivity) windowContext).getSupportFragmentManager(), getDialogTag());
            return;
        }
        if (windowContext instanceof Fragment) {
            show(((Fragment) windowContext).getChildFragmentManager(), getDialogTag());
        } else {
            if (windowContext instanceof PreferenceFragmentCompat) {
                show(((PreferenceFragmentCompat) windowContext).getChildFragmentManager(), getDialogTag());
                return;
            }
            throw new IllegalStateException("Context (" + getWindowContext() + ") has no window attached.");
        }
    }
}
