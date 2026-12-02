package com.swmansion.gesturehandler.react;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;

/* loaded from: classes2.dex */
public class RNGestureHandlerButtonViewManager extends ViewGroupManager<ButtonViewGroup> {
    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerButton";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ButtonViewGroup extends ViewGroup {
        public static final String SELECTABLE_ITEM_BACKGROUND = "selectableItemBackground";
        public static final String SELECTABLE_ITEM_BACKGROUND_BORDERLESS = "selectableItemBackgroundBorderless";
        static ButtonViewGroup sResponder;
        int mBackgroundColor;
        float mBorderRadius;
        long mLastEventTime;
        boolean mNeedBackgroundUpdate;
        Integer mRippleColor;
        Integer mRippleRadius;
        boolean mUseBorderless;
        boolean mUseForeground;
        static TypedValue sResolveOutValue = new TypedValue();
        static View.OnClickListener sDummyClickListener = new View.OnClickListener() { // from class: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        };

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDrawableHotspotChanged(float x, float y) {
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int l, int t, int r, int b) {
        }

        public ButtonViewGroup(Context context) {
            super(context);
            this.mBackgroundColor = 0;
            this.mUseForeground = false;
            this.mUseBorderless = false;
            this.mBorderRadius = 0.0f;
            this.mNeedBackgroundUpdate = false;
            this.mLastEventTime = 0L;
            setOnClickListener(sDummyClickListener);
            setClickable(true);
            setFocusable(true);
            this.mNeedBackgroundUpdate = true;
        }

        @Override // android.view.View
        public void setBackgroundColor(int color) {
            this.mBackgroundColor = color;
            this.mNeedBackgroundUpdate = true;
        }

        public void setRippleColor(Integer color) {
            this.mRippleColor = color;
            this.mNeedBackgroundUpdate = true;
        }

        public void setRippleRadius(Integer radius) {
            this.mRippleRadius = radius;
            this.mNeedBackgroundUpdate = true;
        }

        public void setBorderRadius(float borderRadius) {
            this.mBorderRadius = borderRadius * getResources().getDisplayMetrics().density;
            this.mNeedBackgroundUpdate = true;
        }

        private Drawable applyRippleEffectWhenNeeded(Drawable selectable) {
            Integer num;
            if (this.mRippleColor != null && Build.VERSION.SDK_INT >= 21 && (selectable instanceof RippleDrawable)) {
                ((RippleDrawable) selectable).setColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}}, new int[]{this.mRippleColor.intValue()}));
            }
            if (Build.VERSION.SDK_INT >= 23 && (num = this.mRippleRadius) != null && (selectable instanceof RippleDrawable)) {
                ((RippleDrawable) selectable).setRadius((int) PixelUtil.toPixelFromDIP(num.intValue()));
            }
            return selectable;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent ev) {
            if (super.onInterceptTouchEvent(ev)) {
                return true;
            }
            onTouchEvent(ev);
            return isPressed();
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            long eventTime = event.getEventTime();
            long j = this.mLastEventTime;
            if (j == eventTime && j != 0) {
                return false;
            }
            this.mLastEventTime = eventTime;
            return super.onTouchEvent(event);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateBackground() {
            if (this.mNeedBackgroundUpdate) {
                this.mNeedBackgroundUpdate = false;
                if (this.mBackgroundColor == 0) {
                    setBackground(null);
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    setForeground(null);
                }
                if (this.mUseForeground && Build.VERSION.SDK_INT >= 23) {
                    setForeground(applyRippleEffectWhenNeeded(createSelectableDrawable()));
                    int i = this.mBackgroundColor;
                    if (i != 0) {
                        setBackgroundColor(i);
                        return;
                    }
                    return;
                }
                if (this.mBackgroundColor == 0 && this.mRippleColor == null) {
                    setBackground(createSelectableDrawable());
                    return;
                }
                PaintDrawable paintDrawable = new PaintDrawable(this.mBackgroundColor);
                Drawable createSelectableDrawable = createSelectableDrawable();
                float f = this.mBorderRadius;
                if (f != 0.0f) {
                    paintDrawable.setCornerRadius(f);
                    if (Build.VERSION.SDK_INT >= 21 && (createSelectableDrawable instanceof RippleDrawable)) {
                        PaintDrawable paintDrawable2 = new PaintDrawable(-1);
                        paintDrawable2.setCornerRadius(this.mBorderRadius);
                        ((RippleDrawable) createSelectableDrawable).setDrawableByLayerId(android.R.id.mask, paintDrawable2);
                    }
                }
                applyRippleEffectWhenNeeded(createSelectableDrawable);
                setBackground(new LayerDrawable(new Drawable[]{paintDrawable, createSelectableDrawable}));
            }
        }

        public void setUseDrawableOnForeground(boolean useForeground) {
            this.mUseForeground = useForeground;
            this.mNeedBackgroundUpdate = true;
        }

        public void setUseBorderlessDrawable(boolean useBorderless) {
            this.mUseBorderless = useBorderless;
        }

        private Drawable createSelectableDrawable() {
            int i = Build.VERSION.SDK_INT;
            getContext().getTheme().resolveAttribute(getAttrId(getContext(), (!this.mUseBorderless || i < 21) ? SELECTABLE_ITEM_BACKGROUND : SELECTABLE_ITEM_BACKGROUND_BORDERLESS), sResolveOutValue, true);
            if (i >= 21) {
                return getResources().getDrawable(sResolveOutValue.resourceId, getContext().getTheme());
            }
            return getResources().getDrawable(sResolveOutValue.resourceId);
        }

        private static int getAttrId(Context context, String attr) {
            SoftAssertions.assertNotNull(attr);
            return SELECTABLE_ITEM_BACKGROUND.equals(attr) ? android.R.attr.selectableItemBackground : SELECTABLE_ITEM_BACKGROUND_BORDERLESS.equals(attr) ? android.R.attr.selectableItemBackgroundBorderless : context.getResources().getIdentifier(attr, "attr", "android");
        }

        @Override // android.view.View
        public void drawableHotspotChanged(float x, float y) {
            ButtonViewGroup buttonViewGroup = sResponder;
            if (buttonViewGroup == null || buttonViewGroup == this) {
                super.drawableHotspotChanged(x, y);
            }
        }

        @Override // android.view.View
        public void setPressed(boolean pressed) {
            if (pressed && sResponder == null) {
                sResponder = this;
            }
            if (!pressed || sResponder == this) {
                super.setPressed(pressed);
            }
            if (pressed || sResponder != this) {
                return;
            }
            sResponder = null;
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ButtonViewGroup createViewInstance(ThemedReactContext context) {
        return new ButtonViewGroup(context);
    }

    @ReactProp(name = "foreground")
    public void setForeground(ButtonViewGroup view, boolean useDrawableOnForeground) {
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    @ReactProp(name = "borderless")
    public void setBorderless(ButtonViewGroup view, boolean useBorderlessDrawable) {
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @ReactProp(name = ViewProps.ENABLED)
    public void setEnabled(ButtonViewGroup view, boolean enabled) {
        view.setEnabled(enabled);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(name = ViewProps.BORDER_RADIUS)
    public void setBorderRadius(ButtonViewGroup view, float borderRadius) {
        view.setBorderRadius(borderRadius);
    }

    @ReactProp(name = "rippleColor")
    public void setRippleColor(ButtonViewGroup view, Integer rippleColor) {
        view.setRippleColor(rippleColor);
    }

    @ReactProp(name = "rippleRadius")
    public void setRippleRadius(ButtonViewGroup view, Integer rippleRadius) {
        view.setRippleRadius(rippleRadius);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ButtonViewGroup view) {
        view.updateBackground();
    }
}
