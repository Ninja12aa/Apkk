package O3;

import android.R;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f4987a = {R.attr.maxWidth, R.attr.maxHeight, R.attr.elevation, com.linn.datcel.R.attr.backgroundTint, com.linn.datcel.R.attr.behavior_draggable, com.linn.datcel.R.attr.behavior_expandedOffset, com.linn.datcel.R.attr.behavior_fitToContents, com.linn.datcel.R.attr.behavior_halfExpandedRatio, com.linn.datcel.R.attr.behavior_hideable, com.linn.datcel.R.attr.behavior_peekHeight, com.linn.datcel.R.attr.behavior_saveFlags, com.linn.datcel.R.attr.behavior_significantVelocityThreshold, com.linn.datcel.R.attr.behavior_skipCollapsed, com.linn.datcel.R.attr.gestureInsetBottomIgnored, com.linn.datcel.R.attr.marginLeftSystemWindowInsets, com.linn.datcel.R.attr.marginRightSystemWindowInsets, com.linn.datcel.R.attr.marginTopSystemWindowInsets, com.linn.datcel.R.attr.paddingBottomSystemWindowInsets, com.linn.datcel.R.attr.paddingLeftSystemWindowInsets, com.linn.datcel.R.attr.paddingRightSystemWindowInsets, com.linn.datcel.R.attr.paddingTopSystemWindowInsets, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay, com.linn.datcel.R.attr.shouldRemoveExpandedCorners};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f4988b = {com.linn.datcel.R.attr.carousel_alignment};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f4989c = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, com.linn.datcel.R.attr.checkedIcon, com.linn.datcel.R.attr.checkedIconEnabled, com.linn.datcel.R.attr.checkedIconTint, com.linn.datcel.R.attr.checkedIconVisible, com.linn.datcel.R.attr.chipBackgroundColor, com.linn.datcel.R.attr.chipCornerRadius, com.linn.datcel.R.attr.chipEndPadding, com.linn.datcel.R.attr.chipIcon, com.linn.datcel.R.attr.chipIconEnabled, com.linn.datcel.R.attr.chipIconSize, com.linn.datcel.R.attr.chipIconTint, com.linn.datcel.R.attr.chipIconVisible, com.linn.datcel.R.attr.chipMinHeight, com.linn.datcel.R.attr.chipMinTouchTargetSize, com.linn.datcel.R.attr.chipStartPadding, com.linn.datcel.R.attr.chipStrokeColor, com.linn.datcel.R.attr.chipStrokeWidth, com.linn.datcel.R.attr.chipSurfaceColor, com.linn.datcel.R.attr.closeIcon, com.linn.datcel.R.attr.closeIconEnabled, com.linn.datcel.R.attr.closeIconEndPadding, com.linn.datcel.R.attr.closeIconSize, com.linn.datcel.R.attr.closeIconStartPadding, com.linn.datcel.R.attr.closeIconTint, com.linn.datcel.R.attr.closeIconVisible, com.linn.datcel.R.attr.ensureMinTouchTargetSize, com.linn.datcel.R.attr.hideMotionSpec, com.linn.datcel.R.attr.iconEndPadding, com.linn.datcel.R.attr.iconStartPadding, com.linn.datcel.R.attr.rippleColor, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay, com.linn.datcel.R.attr.showMotionSpec, com.linn.datcel.R.attr.textEndPadding, com.linn.datcel.R.attr.textStartPadding};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f4990d = {com.linn.datcel.R.attr.clockFaceBackgroundColor, com.linn.datcel.R.attr.clockNumberTextColor};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f4991e = {com.linn.datcel.R.attr.clockHandColor, com.linn.datcel.R.attr.materialCircleRadius, com.linn.datcel.R.attr.selectorSize};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f4992f = {com.linn.datcel.R.attr.behavior_autoHide, com.linn.datcel.R.attr.behavior_autoShrink};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f4993g = {com.linn.datcel.R.attr.behavior_autoHide};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f4994h = {R.attr.foreground, R.attr.foregroundGravity, com.linn.datcel.R.attr.foregroundInsidePadding};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f4995i = {R.attr.inputType, R.attr.popupElevation, com.linn.datcel.R.attr.dropDownBackgroundTint, com.linn.datcel.R.attr.simpleItemLayout, com.linn.datcel.R.attr.simpleItemSelectedColor, com.linn.datcel.R.attr.simpleItemSelectedRippleColor, com.linn.datcel.R.attr.simpleItems};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f4996j = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, com.linn.datcel.R.attr.backgroundTint, com.linn.datcel.R.attr.backgroundTintMode, com.linn.datcel.R.attr.cornerRadius, com.linn.datcel.R.attr.elevation, com.linn.datcel.R.attr.icon, com.linn.datcel.R.attr.iconGravity, com.linn.datcel.R.attr.iconPadding, com.linn.datcel.R.attr.iconSize, com.linn.datcel.R.attr.iconTint, com.linn.datcel.R.attr.iconTintMode, com.linn.datcel.R.attr.rippleColor, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay, com.linn.datcel.R.attr.strokeColor, com.linn.datcel.R.attr.strokeWidth, com.linn.datcel.R.attr.toggleCheckedStateOnClick};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f4997k = {R.attr.enabled, com.linn.datcel.R.attr.checkedButton, com.linn.datcel.R.attr.selectionRequired, com.linn.datcel.R.attr.singleSelection};
    public static final int[] l = {R.attr.windowFullscreen, com.linn.datcel.R.attr.backgroundTint, com.linn.datcel.R.attr.dayInvalidStyle, com.linn.datcel.R.attr.daySelectedStyle, com.linn.datcel.R.attr.dayStyle, com.linn.datcel.R.attr.dayTodayStyle, com.linn.datcel.R.attr.nestedScrollable, com.linn.datcel.R.attr.rangeFillColor, com.linn.datcel.R.attr.yearSelectedStyle, com.linn.datcel.R.attr.yearStyle, com.linn.datcel.R.attr.yearTodayStyle};
    public static final int[] m = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, com.linn.datcel.R.attr.itemFillColor, com.linn.datcel.R.attr.itemShapeAppearance, com.linn.datcel.R.attr.itemShapeAppearanceOverlay, com.linn.datcel.R.attr.itemStrokeColor, com.linn.datcel.R.attr.itemStrokeWidth, com.linn.datcel.R.attr.itemTextColor};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f4998n = {R.attr.button, com.linn.datcel.R.attr.buttonCompat, com.linn.datcel.R.attr.buttonIcon, com.linn.datcel.R.attr.buttonIconTint, com.linn.datcel.R.attr.buttonIconTintMode, com.linn.datcel.R.attr.buttonTint, com.linn.datcel.R.attr.centerIfNoTextEnabled, com.linn.datcel.R.attr.checkedState, com.linn.datcel.R.attr.errorAccessibilityLabel, com.linn.datcel.R.attr.errorShown, com.linn.datcel.R.attr.useMaterialThemeColors};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f4999o = {com.linn.datcel.R.attr.buttonTint, com.linn.datcel.R.attr.useMaterialThemeColors};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f5000p = {com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f5001q = {R.attr.letterSpacing, R.attr.lineHeight, com.linn.datcel.R.attr.lineHeight};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f5002r = {R.attr.textAppearance, R.attr.lineHeight, com.linn.datcel.R.attr.lineHeight};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f5003s = {com.linn.datcel.R.attr.logoAdjustViewBounds, com.linn.datcel.R.attr.logoScaleType, com.linn.datcel.R.attr.navigationIconTint, com.linn.datcel.R.attr.subtitleCentered, com.linn.datcel.R.attr.titleCentered};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f5004t = {com.linn.datcel.R.attr.materialCircleRadius};

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f5005u = {com.linn.datcel.R.attr.behavior_overlapTop};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f5006v = {com.linn.datcel.R.attr.cornerFamily, com.linn.datcel.R.attr.cornerFamilyBottomLeft, com.linn.datcel.R.attr.cornerFamilyBottomRight, com.linn.datcel.R.attr.cornerFamilyTopLeft, com.linn.datcel.R.attr.cornerFamilyTopRight, com.linn.datcel.R.attr.cornerSize, com.linn.datcel.R.attr.cornerSizeBottomLeft, com.linn.datcel.R.attr.cornerSizeBottomRight, com.linn.datcel.R.attr.cornerSizeTopLeft, com.linn.datcel.R.attr.cornerSizeTopRight};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f5007w = {R.attr.maxWidth, R.attr.maxHeight, R.attr.elevation, com.linn.datcel.R.attr.backgroundTint, com.linn.datcel.R.attr.behavior_draggable, com.linn.datcel.R.attr.coplanarSiblingViewId, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f5008x = {R.attr.maxWidth, com.linn.datcel.R.attr.actionTextColorAlpha, com.linn.datcel.R.attr.animationMode, com.linn.datcel.R.attr.backgroundOverlayColorAlpha, com.linn.datcel.R.attr.backgroundTint, com.linn.datcel.R.attr.backgroundTintMode, com.linn.datcel.R.attr.elevation, com.linn.datcel.R.attr.maxActionInlineWidth, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f5009y = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.linn.datcel.R.attr.fontFamily, com.linn.datcel.R.attr.fontVariationSettings, com.linn.datcel.R.attr.textAllCaps, com.linn.datcel.R.attr.textLocale};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f5010z = {com.linn.datcel.R.attr.textInputLayoutFocusedRectEnabled};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f4985A = {R.attr.enabled, R.attr.textColorHint, R.attr.maxWidth, R.attr.minWidth, R.attr.hint, R.attr.maxEms, R.attr.minEms, com.linn.datcel.R.attr.boxBackgroundColor, com.linn.datcel.R.attr.boxBackgroundMode, com.linn.datcel.R.attr.boxCollapsedPaddingTop, com.linn.datcel.R.attr.boxCornerRadiusBottomEnd, com.linn.datcel.R.attr.boxCornerRadiusBottomStart, com.linn.datcel.R.attr.boxCornerRadiusTopEnd, com.linn.datcel.R.attr.boxCornerRadiusTopStart, com.linn.datcel.R.attr.boxStrokeColor, com.linn.datcel.R.attr.boxStrokeErrorColor, com.linn.datcel.R.attr.boxStrokeWidth, com.linn.datcel.R.attr.boxStrokeWidthFocused, com.linn.datcel.R.attr.counterEnabled, com.linn.datcel.R.attr.counterMaxLength, com.linn.datcel.R.attr.counterOverflowTextAppearance, com.linn.datcel.R.attr.counterOverflowTextColor, com.linn.datcel.R.attr.counterTextAppearance, com.linn.datcel.R.attr.counterTextColor, com.linn.datcel.R.attr.cursorColor, com.linn.datcel.R.attr.cursorErrorColor, com.linn.datcel.R.attr.endIconCheckable, com.linn.datcel.R.attr.endIconContentDescription, com.linn.datcel.R.attr.endIconDrawable, com.linn.datcel.R.attr.endIconMinSize, com.linn.datcel.R.attr.endIconMode, com.linn.datcel.R.attr.endIconScaleType, com.linn.datcel.R.attr.endIconTint, com.linn.datcel.R.attr.endIconTintMode, com.linn.datcel.R.attr.errorAccessibilityLiveRegion, com.linn.datcel.R.attr.errorContentDescription, com.linn.datcel.R.attr.errorEnabled, com.linn.datcel.R.attr.errorIconDrawable, com.linn.datcel.R.attr.errorIconTint, com.linn.datcel.R.attr.errorIconTintMode, com.linn.datcel.R.attr.errorTextAppearance, com.linn.datcel.R.attr.errorTextColor, com.linn.datcel.R.attr.expandedHintEnabled, com.linn.datcel.R.attr.helperText, com.linn.datcel.R.attr.helperTextEnabled, com.linn.datcel.R.attr.helperTextTextAppearance, com.linn.datcel.R.attr.helperTextTextColor, com.linn.datcel.R.attr.hintAnimationEnabled, com.linn.datcel.R.attr.hintEnabled, com.linn.datcel.R.attr.hintTextAppearance, com.linn.datcel.R.attr.hintTextColor, com.linn.datcel.R.attr.passwordToggleContentDescription, com.linn.datcel.R.attr.passwordToggleDrawable, com.linn.datcel.R.attr.passwordToggleEnabled, com.linn.datcel.R.attr.passwordToggleTint, com.linn.datcel.R.attr.passwordToggleTintMode, com.linn.datcel.R.attr.placeholderText, com.linn.datcel.R.attr.placeholderTextAppearance, com.linn.datcel.R.attr.placeholderTextColor, com.linn.datcel.R.attr.prefixText, com.linn.datcel.R.attr.prefixTextAppearance, com.linn.datcel.R.attr.prefixTextColor, com.linn.datcel.R.attr.shapeAppearance, com.linn.datcel.R.attr.shapeAppearanceOverlay, com.linn.datcel.R.attr.startIconCheckable, com.linn.datcel.R.attr.startIconContentDescription, com.linn.datcel.R.attr.startIconDrawable, com.linn.datcel.R.attr.startIconMinSize, com.linn.datcel.R.attr.startIconScaleType, com.linn.datcel.R.attr.startIconTint, com.linn.datcel.R.attr.startIconTintMode, com.linn.datcel.R.attr.suffixText, com.linn.datcel.R.attr.suffixTextAppearance, com.linn.datcel.R.attr.suffixTextColor};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f4986B = {R.attr.textAppearance, com.linn.datcel.R.attr.enforceMaterialTheme, com.linn.datcel.R.attr.enforceTextAppearance};
}
