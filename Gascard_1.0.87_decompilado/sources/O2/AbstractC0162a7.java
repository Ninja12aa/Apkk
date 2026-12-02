package O2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.text.Layout;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.github.dart_lang.jni.R;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Set;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.a7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0162a7 {
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00bd, code lost:
    
        if (r8 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01be, code lost:
    
        if (r0 == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x006f, code lost:
    
        if (O5.h.h(r10, "sentry-mask", false) == true) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
    
        if (O5.h.h(r8, "sentry-unmask", false) == true) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static io.sentry.android.replay.viewhierarchy.h a(View view, io.sentry.android.replay.viewhierarchy.h hVar, io.sentry.k1 k1Var) {
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Bitmap bitmap;
        int extendedPaddingTop;
        String str;
        String str2;
        boolean equals;
        boolean z10;
        boolean equals2;
        boolean z11;
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, k1Var);
        C1678f e5 = O3.u.e(view);
        boolean booleanValue = ((Boolean) e5.f12839H).booleanValue();
        Rect rect = (Rect) e5.f12840L;
        io.flutter.plugin.editing.a aVar = null;
        boolean z12 = true;
        if (booleanValue) {
            Object tag = view.getTag();
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                G5.i.e("toLowerCase(...)", lowerCase);
            }
            if (!G5.i.a(view.getTag(R.id.sentry_privacy), "unmask")) {
                Object tag2 = view.getTag();
                if (tag2 instanceof String) {
                    str2 = (String) tag2;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                    G5.i.e("toLowerCase(...)", lowerCase2);
                }
                if (!G5.i.a(view.getTag(R.id.sentry_privacy), "mask")) {
                    String maskViewContainerClass = k1Var.getMaskViewContainerClass();
                    if (maskViewContainerClass == null) {
                        equals = false;
                    } else {
                        equals = view.getClass().getName().equals(maskViewContainerClass);
                    }
                    if (!equals && view.getParent() != null) {
                        ViewParent parent = view.getParent();
                        G5.i.e("getParent(...)", parent);
                        String unmaskViewContainerClass = k1Var.getUnmaskViewContainerClass();
                        if (unmaskViewContainerClass == null) {
                            equals2 = false;
                        } else {
                            equals2 = parent.getClass().getName().equals(unmaskViewContainerClass);
                        }
                    }
                    Class<?> cls = view.getClass();
                    Set<String> unmaskViewClasses = k1Var.getUnmaskViewClasses();
                    G5.i.e("getUnmaskViewClasses(...)", unmaskViewClasses);
                    while (true) {
                        if (cls != null) {
                            if (unmaskViewClasses.contains(cls.getName())) {
                                z10 = true;
                                break;
                            }
                            cls = cls.getSuperclass();
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                    if (!z10) {
                        Set<String> maskViewClasses = k1Var.getMaskViewClasses();
                        G5.i.e("getMaskViewClasses(...)", maskViewClasses);
                        for (Class<?> cls2 = view.getClass(); cls2 != null; cls2 = cls2.getSuperclass()) {
                            if (maskViewClasses.contains(cls2.getName())) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                    z11 = false;
                    if (z11) {
                        z3 = true;
                        float f2 = 0.0f;
                        if (!(view instanceof TextView)) {
                            TextView textView = (TextView) view;
                            Layout layout = textView.getLayout();
                            if (layout != null) {
                                aVar = new io.flutter.plugin.editing.a(5, layout);
                            }
                            int currentTextColor = textView.getCurrentTextColor() | (-16777216);
                            int totalPaddingLeft = textView.getTotalPaddingLeft();
                            try {
                                extendedPaddingTop = textView.getTotalPaddingTop();
                            } catch (NullPointerException unused) {
                                extendedPaddingTop = textView.getExtendedPaddingTop();
                            }
                            textView.getX();
                            textView.getY();
                            int i6 = extendedPaddingTop;
                            int width = textView.getWidth();
                            int height = textView.getHeight();
                            if (hVar != null) {
                                f2 = hVar.f9768c;
                            }
                            return new io.sentry.android.replay.viewhierarchy.g(aVar, Integer.valueOf(currentTextColor), totalPaddingLeft, i6, width, height, textView.getElevation() + f2, hVar, z3, booleanValue, rect);
                        }
                        if (view instanceof ImageView) {
                            ImageView imageView = (ImageView) view;
                            imageView.getX();
                            imageView.getY();
                            int width2 = imageView.getWidth();
                            int height2 = imageView.getHeight();
                            if (hVar != null) {
                                f2 = hVar.f9768c;
                            }
                            float elevation = imageView.getElevation() + f2;
                            if (z3) {
                                Drawable drawable = imageView.getDrawable();
                                if (drawable != null) {
                                    if (drawable instanceof InsetDrawable) {
                                        z6 = true;
                                    } else {
                                        z6 = drawable instanceof ColorDrawable;
                                    }
                                    if (z6) {
                                        z7 = true;
                                    } else {
                                        z7 = drawable instanceof VectorDrawable;
                                    }
                                    if (z7) {
                                        z8 = true;
                                    } else {
                                        z8 = drawable instanceof GradientDrawable;
                                    }
                                    if (z8 || ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled() || bitmap.getHeight() <= 10 || bitmap.getWidth() <= 10))) {
                                        z9 = false;
                                    } else {
                                        z9 = true;
                                    }
                                    if (z9) {
                                        z4 = true;
                                    }
                                }
                                z4 = false;
                            }
                            z12 = false;
                            return new io.sentry.android.replay.viewhierarchy.h(width2, height2, elevation, hVar, z12, booleanValue, rect);
                        }
                        if (view instanceof SurfaceView) {
                            WeakReference weakReference = new WeakReference(view);
                            SurfaceView surfaceView = (SurfaceView) view;
                            surfaceView.getX();
                            surfaceView.getY();
                            int width3 = surfaceView.getWidth();
                            int height3 = surfaceView.getHeight();
                            if (hVar != null) {
                                f2 = hVar.f9768c;
                            }
                            return new io.sentry.android.replay.viewhierarchy.f(weakReference, width3, height3, surfaceView.getElevation() + f2, hVar, z3, booleanValue, rect);
                        }
                        view.getX();
                        view.getY();
                        int width4 = view.getWidth();
                        int height4 = view.getHeight();
                        if (hVar != null) {
                            f2 = hVar.f9768c;
                        }
                        return new io.sentry.android.replay.viewhierarchy.h(width4, height4, view.getElevation() + f2, hVar, z3, booleanValue, rect);
                    }
                }
                k1Var.trackCustomMasking();
                z11 = true;
                if (z11) {
                }
            }
            k1Var.trackCustomMasking();
            z11 = false;
            if (z11) {
            }
        }
        z3 = false;
        float f22 = 0.0f;
        if (!(view instanceof TextView)) {
        }
    }
}
