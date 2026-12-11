package com.facebook.appevents.codeless.internal;

import H1.w;
import N1.K;
import S1.a;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ViewHierarchy {
    private static final String CLASS_RCTROOTVIEW = "com.facebook.react.ReactRootView";
    private static final String CLASS_RCTVIEWGROUP = "com.facebook.react.views.view.ReactViewGroup";
    private static final String CLASS_TOUCHTARGETHELPER = "com.facebook.react.uimanager.TouchTargetHelper";
    private static final int ICON_MAX_EDGE_LENGTH = 44;
    private static final String METHOD_FIND_TOUCHTARGET_VIEW = "findTouchTargetView";
    private static Method methodFindTouchTargetView;
    public static final ViewHierarchy INSTANCE = new ViewHierarchy();
    private static final String TAG = ViewHierarchy.class.getCanonicalName();
    private static WeakReference<View> RCTRootViewReference = new WeakReference<>(null);

    private ViewHierarchy() {
    }

    public static final View findRCTRootView(View view) {
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!INSTANCE.isRCTRootView(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th) {
                a.a(ViewHierarchy.class, th);
            }
        }
        return null;
    }

    public static final List<View> getChildrenOfView(View view) {
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i5));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    public static final int getClassTypeBitmask(View view) {
        if (a.b(ViewHierarchy.class)) {
            return 0;
        }
        try {
            l.f(view, "view");
            int i5 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i5 |= 32;
            }
            if (isAdapterViewItem(view)) {
                i5 |= 512;
            }
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    return view instanceof RatingBar ? 65536 | i5 : view instanceof RadioGroup ? i5 | 16384 : ((view instanceof ViewGroup) && INSTANCE.isRCTButton(view, RCTRootViewReference.get())) ? i5 | 64 : i5;
                }
                return i5 | 4096;
            }
            int i6 = i5 | 1025;
            if (view instanceof Button) {
                i6 = i5 | 1029;
                if (view instanceof Switch) {
                    i6 = i5 | 9221;
                } else if (view instanceof CheckBox) {
                    i6 = 33797 | i5;
                }
            }
            return view instanceof EditText ? i6 | 2048 : i6;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return 0;
        }
    }

    public static final JSONObject getDictionaryOfView(View view) {
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        try {
            l.f(view, "view");
            if (view.getClass().getName().equals(CLASS_RCTROOTVIEW)) {
                RCTRootViewReference = new WeakReference<>(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                updateBasicInfoOfView(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List<View> childrenOfView = getChildrenOfView(view);
                int size = childrenOfView.size();
                for (int i5 = 0; i5 < size; i5++) {
                    jSONArray.put(getDictionaryOfView(childrenOfView.get(i5)));
                }
                jSONObject.put(ViewHierarchyConstants.CHILDREN_VIEW_KEY, jSONArray);
                return jSONObject;
            } catch (JSONException e6) {
                Log.e(TAG, "Failed to create JSONObject for view.", e6);
                return jSONObject;
            }
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    private final JSONObject getDimensionOfView(View view) {
        if (a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, view.getTop());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_LEFT_KEY, view.getLeft());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, view.getWidth());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, view.getHeight());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_SCROLL_X_KEY, view.getScrollX());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_SCROLL_Y_KEY, view.getScrollY());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_VISIBILITY_KEY, view.getVisibility());
                return jSONObject;
            } catch (JSONException e6) {
                Log.e(TAG, "Failed to create JSONObject for dimension.", e6);
                return jSONObject;
            }
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final Class<?> getExistingClass(String str) {
        if (a.b(this)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final View.OnClickListener getExistingOnClickListener(View view) {
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        try {
            Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            l.d(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    public static final View.OnTouchListener getExistingOnTouchListener(View view) {
        try {
            if (a.b(ViewHierarchy.class)) {
                return null;
            }
            try {
                try {
                    Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(view);
                    if (obj == null) {
                        return null;
                    }
                    Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    l.d(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
                    return (View.OnTouchListener) obj2;
                } catch (NoSuchFieldException unused) {
                    w wVar = w.f1987a;
                    return null;
                }
            } catch (ClassNotFoundException unused2) {
                w wVar2 = w.f1987a;
                return null;
            } catch (IllegalAccessException unused3) {
                w wVar3 = w.f1987a;
                return null;
            }
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    public static final String getHintOfView(View view) {
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        try {
            CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
            if (hint == null) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            String obj = hint.toString();
            return obj == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : obj;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    public static final ViewGroup getParentOfView(View view) {
        if (a.b(ViewHierarchy.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    public static final String getTextOfView(View view) {
        CharSequence valueOf;
        Object selectedItem;
        if (a.b(ViewHierarchy.class)) {
            return null;
        }
        try {
            if (view instanceof TextView) {
                valueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    valueOf = ((Switch) view).isChecked() ? AppEventsConstants.EVENT_PARAM_VALUE_YES : AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
            } else if (view instanceof Spinner) {
                if (((Spinner) view).getCount() > 0 && (selectedItem = ((Spinner) view).getSelectedItem()) != null) {
                    valueOf = selectedItem.toString();
                }
                valueOf = null;
            } else if (view instanceof DatePicker) {
                valueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((DatePicker) view).getYear()), Integer.valueOf(((DatePicker) view).getMonth()), Integer.valueOf(((DatePicker) view).getDayOfMonth())}, 3));
            } else if (view instanceof TimePicker) {
                Integer currentHour = ((TimePicker) view).getCurrentHour();
                l.e(currentHour, "view.currentHour");
                int intValue = currentHour.intValue();
                Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                l.e(currentMinute, "view.currentMinute");
                valueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(currentMinute.intValue())}, 2));
            } else if (view instanceof RadioGroup) {
                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                int childCount = ((RadioGroup) view).getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = ((RadioGroup) view).getChildAt(i5);
                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                        valueOf = ((RadioButton) childAt).getText();
                        break;
                    }
                }
                valueOf = null;
            } else {
                if (view instanceof RatingBar) {
                    valueOf = String.valueOf(((RatingBar) view).getRating());
                }
                valueOf = null;
            }
            if (valueOf == null) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            String obj = valueOf.toString();
            return obj == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : obj;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return null;
        }
    }

    private final View getTouchReactView(float[] fArr, View view) {
        if (a.b(this)) {
            return null;
        }
        try {
            initTouchTargetHelperMethods();
            Method method = methodFindTouchTargetView;
            if (method != null && view != null) {
                try {
                    try {
                        if (method == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        Object invoke = method.invoke(null, fArr, view);
                        l.d(invoke, "null cannot be cast to non-null type android.view.View");
                        View view2 = (View) invoke;
                        if (view2.getId() > 0) {
                            Object parent = view2.getParent();
                            l.d(parent, "null cannot be cast to non-null type android.view.View");
                            return (View) parent;
                        }
                    } catch (IllegalAccessException unused) {
                        w wVar = w.f1987a;
                    }
                } catch (InvocationTargetException unused2) {
                    w wVar2 = w.f1987a;
                }
            }
            return null;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final float[] getViewLocationOnScreen(View view) {
        if (a.b(this)) {
            return null;
        }
        try {
            view.getLocationOnScreen(new int[2]);
            return new float[]{r3[0], r3[1]};
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final void initTouchTargetHelperMethods() {
        if (a.b(this)) {
            return;
        }
        try {
            if (methodFindTouchTargetView != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName(CLASS_TOUCHTARGETHELPER).getDeclaredMethod(METHOD_FIND_TOUCHTARGET_VIEW, float[].class, ViewGroup.class);
                methodFindTouchTargetView = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                w wVar = w.f1987a;
            } catch (NoSuchMethodException unused2) {
                w wVar2 = w.f1987a;
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private static final boolean isAdapterViewItem(View view) {
        if (a.b(ViewHierarchy.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            ViewHierarchy viewHierarchy = INSTANCE;
            Class<?> existingClass = viewHierarchy.getExistingClass("android.support.v4.view.NestedScrollingChild");
            if (existingClass != null && existingClass.isInstance(parent)) {
                return true;
            }
            Class<?> existingClass2 = viewHierarchy.getExistingClass("androidx.core.view.NestedScrollingChild");
            if (existingClass2 != null) {
                if (existingClass2.isInstance(parent)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
            return false;
        }
    }

    private final boolean isRCTRootView(View view) {
        if (a.b(this)) {
            return false;
        }
        try {
            return view.getClass().getName().equals(CLASS_RCTROOTVIEW);
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    public static final void setOnClickListener(View view, View.OnClickListener onClickListener) {
        Field field;
        Field field2;
        if (a.b(ViewHierarchy.class)) {
            return;
        }
        try {
            l.f(view, "view");
            Object obj = null;
            try {
                try {
                    field = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        field2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        field2 = null;
                        if (field != null) {
                        }
                        view.setOnClickListener(onClickListener);
                        return;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                field = null;
            }
            if (field != null || field2 == null) {
                view.setOnClickListener(onClickListener);
                return;
            }
            field.setAccessible(true);
            field2.setAccessible(true);
            try {
                field.setAccessible(true);
                obj = field.get(view);
            } catch (IllegalAccessException unused4) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                field2.set(obj, onClickListener);
            }
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
        }
    }

    public static final void updateAppearanceOfView(View view, JSONObject json, float f6) {
        Bitmap bitmap;
        Typeface typeface;
        if (a.b(ViewHierarchy.class)) {
            return;
        }
        try {
            l.f(view, "view");
            l.f(json, "json");
            try {
                JSONObject jSONObject = new JSONObject();
                if ((view instanceof TextView) && (typeface = ((TextView) view).getTypeface()) != null) {
                    jSONObject.put(ViewHierarchyConstants.TEXT_SIZE, ((TextView) view).getTextSize());
                    jSONObject.put(ViewHierarchyConstants.TEXT_IS_BOLD, typeface.isBold());
                    jSONObject.put(ViewHierarchyConstants.TEXT_IS_ITALIC, typeface.isItalic());
                    json.put(ViewHierarchyConstants.TEXT_STYLE, jSONObject);
                }
                if (view instanceof ImageView) {
                    Drawable drawable = ((ImageView) view).getDrawable();
                    if (!(drawable instanceof BitmapDrawable) || view.getHeight() / f6 > 44.0f || view.getWidth() / f6 > 44.0f || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
                        return;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    json.put(ViewHierarchyConstants.ICON_BITMAP, Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
                }
            } catch (JSONException unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
        }
    }

    public static final void updateBasicInfoOfView(View view, JSONObject json) {
        if (a.b(ViewHierarchy.class)) {
            return;
        }
        try {
            l.f(view, "view");
            l.f(json, "json");
            try {
                String textOfView = getTextOfView(view);
                String hintOfView = getHintOfView(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put(ViewHierarchyConstants.CLASS_NAME_KEY, view.getClass().getCanonicalName());
                json.put(ViewHierarchyConstants.CLASS_TYPE_BITMASK_KEY, getClassTypeBitmask(view));
                json.put(ViewHierarchyConstants.ID_KEY, view.getId());
                if (SensitiveUserDataUtils.isSensitiveUserData(view)) {
                    json.put(ViewHierarchyConstants.TEXT_KEY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                    json.put(ViewHierarchyConstants.IS_USER_INPUT_KEY, true);
                } else {
                    json.put(ViewHierarchyConstants.TEXT_KEY, K.d(K.J(textOfView)));
                }
                json.put(ViewHierarchyConstants.HINT_KEY, K.d(K.J(hintOfView)));
                if (tag != null) {
                    json.put(ViewHierarchyConstants.TAG_KEY, K.d(K.J(tag.toString())));
                }
                if (contentDescription != null) {
                    json.put("description", K.d(K.J(contentDescription.toString())));
                }
                json.put(ViewHierarchyConstants.DIMENSION_KEY, INSTANCE.getDimensionOfView(view));
            } catch (JSONException unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            a.a(ViewHierarchy.class, th);
        }
    }

    public final boolean isRCTButton(View view, View view2) {
        View touchReactView;
        if (a.b(this)) {
            return false;
        }
        try {
            l.f(view, "view");
            if (view.getClass().getName().equals(CLASS_RCTVIEWGROUP) && (touchReactView = getTouchReactView(getViewLocationOnScreen(view), view2)) != null) {
                if (touchReactView.getId() == view.getId()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }
}
