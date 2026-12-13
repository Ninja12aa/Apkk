package S1;

import C0.w0;
import N1.C0149j;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.linn.datcel.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i extends m {

    /* renamed from: K, reason: collision with root package name */
    public static final String[] f6225K = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: J, reason: collision with root package name */
    public final int f6226J;

    public i(int i9) {
        this();
        this.f6226J = i9;
    }

    public static void G(s sVar) {
        int visibility = sVar.f6268b.getVisibility();
        HashMap hashMap = sVar.f6267a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = sVar.f6268b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w0 I(s sVar, s sVar2) {
        w0 w0Var = new w0();
        w0Var.f1030a = false;
        w0Var.f1031b = false;
        if (sVar != null) {
            HashMap hashMap = sVar.f6267a;
            if (hashMap.containsKey("android:visibility:visibility")) {
                w0Var.f1032c = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                w0Var.f1034e = (ViewGroup) hashMap.get("android:visibility:parent");
                if (sVar2 != null) {
                    HashMap hashMap2 = sVar2.f6267a;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        w0Var.f1033d = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        w0Var.f1035f = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (sVar == null && sVar2 != null) {
                            int i9 = w0Var.f1032c;
                            int i10 = w0Var.f1033d;
                            if (i9 != i10 || ((ViewGroup) w0Var.f1034e) != ((ViewGroup) w0Var.f1035f)) {
                                if (i9 != i10) {
                                    if (i9 == 0) {
                                        w0Var.f1031b = false;
                                        w0Var.f1030a = true;
                                        return w0Var;
                                    }
                                    if (i10 == 0) {
                                        w0Var.f1031b = true;
                                        w0Var.f1030a = true;
                                        return w0Var;
                                    }
                                } else {
                                    if (((ViewGroup) w0Var.f1035f) == null) {
                                        w0Var.f1031b = false;
                                        w0Var.f1030a = true;
                                        return w0Var;
                                    }
                                    if (((ViewGroup) w0Var.f1034e) == null) {
                                        w0Var.f1031b = true;
                                        w0Var.f1030a = true;
                                        return w0Var;
                                    }
                                }
                            }
                        } else {
                            if (sVar != null && w0Var.f1033d == 0) {
                                w0Var.f1031b = true;
                                w0Var.f1030a = true;
                                return w0Var;
                            }
                            if (sVar2 == null && w0Var.f1032c == 0) {
                                w0Var.f1031b = false;
                                w0Var.f1030a = true;
                            }
                        }
                        return w0Var;
                    }
                }
                w0Var.f1033d = -1;
                w0Var.f1035f = null;
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                if (sVar2 == null) {
                    w0Var.f1031b = false;
                    w0Var.f1030a = true;
                }
                return w0Var;
            }
        }
        w0Var.f1032c = -1;
        w0Var.f1034e = null;
        if (sVar2 != null) {
        }
        w0Var.f1033d = -1;
        w0Var.f1035f = null;
        if (sVar == null) {
        }
        if (sVar != null) {
        }
        if (sVar2 == null) {
        }
        return w0Var;
    }

    public final ObjectAnimator H(View view, float f9, float f10) {
        int i9 = 0;
        if (f9 == f10) {
            return null;
        }
        t.f6270a.s(view, f9);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, t.f6271b, f10);
        ofFloat.addListener(new C0149j(view));
        a(new h(view, i9));
        return ofFloat;
    }

    @Override // S1.m
    public final void d(s sVar) {
        G(sVar);
    }

    @Override // S1.m
    public final void g(s sVar) {
        G(sVar);
        sVar.f6267a.put("android:fade:transitionAlpha", Float.valueOf(t.f6270a.n(sVar.f6268b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (I(n(r3, false), q(r3, false)).f1030a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020d  */
    @Override // S1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(FrameLayout frameLayout, s sVar, s sVar2) {
        boolean z8;
        View view;
        int i9;
        Object obj;
        int i10;
        char c3;
        View view2;
        Animator animator;
        View view3;
        boolean z9;
        boolean z10;
        boolean z11;
        ViewGroup viewGroup;
        int i11;
        Bitmap bitmap;
        Float f9;
        int i12 = this.f6226J;
        w0 I8 = I(sVar, sVar2);
        if (I8.f1030a && (((ViewGroup) I8.f1034e) != null || ((ViewGroup) I8.f1035f) != null)) {
            int i13 = 1;
            if (!I8.f1031b) {
                int i14 = I8.f1033d;
                if ((i12 & 2) == 2 && sVar != null) {
                    View view4 = sVar2 != null ? sVar2.f6268b : null;
                    View view5 = sVar.f6268b;
                    View view6 = (View) view5.getTag(R.id.save_overlay_view);
                    if (view6 != null) {
                        i9 = i14;
                        obj = "android:fade:transitionAlpha";
                        i10 = 0;
                        c3 = 1;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view4 == null || view4.getParent() == null) {
                            if (view4 != null) {
                                z8 = false;
                                view = null;
                                if (z8) {
                                    if (view5.getParent() == null) {
                                        i9 = i14;
                                        obj = "android:fade:transitionAlpha";
                                        i10 = 0;
                                        c3 = 1;
                                        view3 = view;
                                        animator = null;
                                        view6 = view5;
                                        i13 = 0;
                                    } else if (view5.getParent() instanceof View) {
                                        View view7 = (View) view5.getParent();
                                        animator = null;
                                        i10 = 0;
                                        if (I(q(view7, true), n(view7, true)).f1030a) {
                                            i9 = i14;
                                            obj = "android:fade:transitionAlpha";
                                            c3 = 1;
                                            view2 = view;
                                            int id = view7.getId();
                                            if (view7.getParent() == null && id != -1) {
                                                frameLayout.findViewById(id);
                                            }
                                            view6 = view4;
                                            i13 = i10;
                                            view3 = view2;
                                        } else {
                                            boolean z12 = r.f6264a;
                                            Matrix matrix = new Matrix();
                                            matrix.setTranslate(-view7.getScrollX(), -view7.getScrollY());
                                            u uVar = t.f6270a;
                                            uVar.C(view5, matrix);
                                            uVar.D(frameLayout, matrix);
                                            RectF rectF = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                            matrix.mapRect(rectF);
                                            int round = Math.round(rectF.left);
                                            int round2 = Math.round(rectF.top);
                                            c3 = 1;
                                            int round3 = Math.round(rectF.right);
                                            int round4 = Math.round(rectF.bottom);
                                            ImageView imageView = new ImageView(view5.getContext());
                                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                            if (r.f6264a) {
                                                z9 = !view5.isAttachedToWindow();
                                                z10 = frameLayout == null ? false : frameLayout.isAttachedToWindow();
                                            } else {
                                                z9 = false;
                                                z10 = false;
                                            }
                                            boolean z13 = r.f6265b;
                                            if (!z13 || !z9) {
                                                z11 = z9;
                                                viewGroup = null;
                                                i11 = 0;
                                            } else if (z10) {
                                                viewGroup = (ViewGroup) view5.getParent();
                                                int indexOfChild = viewGroup.indexOfChild(view5);
                                                z11 = z9;
                                                frameLayout.getOverlay().add(view5);
                                                i11 = indexOfChild;
                                            } else {
                                                i9 = i14;
                                                obj = "android:fade:transitionAlpha";
                                                view2 = view;
                                                bitmap = null;
                                                if (bitmap != null) {
                                                    imageView.setImageBitmap(bitmap);
                                                }
                                                imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                                imageView.layout(round, round2, round3, round4);
                                                view6 = imageView;
                                                i13 = i10;
                                                view3 = view2;
                                            }
                                            view2 = view;
                                            int round5 = Math.round(rectF.width());
                                            i9 = i14;
                                            int round6 = Math.round(rectF.height());
                                            if (round5 <= 0 || round6 <= 0) {
                                                obj = "android:fade:transitionAlpha";
                                                bitmap = null;
                                            } else {
                                                obj = "android:fade:transitionAlpha";
                                                float min = Math.min(1.0f, 1048576.0f / (round5 * round6));
                                                int round7 = Math.round(round5 * min);
                                                int round8 = Math.round(round6 * min);
                                                matrix.postTranslate(-rectF.left, -rectF.top);
                                                matrix.postScale(min, min);
                                                if (r.f6266c) {
                                                    Picture picture = new Picture();
                                                    Canvas beginRecording = picture.beginRecording(round7, round8);
                                                    beginRecording.concat(matrix);
                                                    view5.draw(beginRecording);
                                                    picture.endRecording();
                                                    bitmap = Bitmap.createBitmap(picture);
                                                } else {
                                                    bitmap = Bitmap.createBitmap(round7, round8, Bitmap.Config.ARGB_8888);
                                                    Canvas canvas = new Canvas(bitmap);
                                                    canvas.concat(matrix);
                                                    view5.draw(canvas);
                                                }
                                            }
                                            if (z13 && z11) {
                                                frameLayout.getOverlay().remove(view5);
                                                viewGroup.addView(view5, i11);
                                            }
                                            if (bitmap != null) {
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                            imageView.layout(round, round2, round3, round4);
                                            view6 = imageView;
                                            i13 = i10;
                                            view3 = view2;
                                        }
                                    }
                                }
                                i9 = i14;
                                obj = "android:fade:transitionAlpha";
                                i10 = 0;
                                c3 = 1;
                                view2 = view;
                                animator = null;
                                view6 = view4;
                                i13 = i10;
                                view3 = view2;
                            }
                        } else if (i14 == 4 || view5 == view4) {
                            view = view4;
                            z8 = false;
                            view4 = null;
                            if (z8) {
                            }
                            i9 = i14;
                            obj = "android:fade:transitionAlpha";
                            i10 = 0;
                            c3 = 1;
                            view2 = view;
                            animator = null;
                            view6 = view4;
                            i13 = i10;
                            view3 = view2;
                        }
                        z8 = true;
                        view4 = null;
                        view = null;
                        if (z8) {
                        }
                        i9 = i14;
                        obj = "android:fade:transitionAlpha";
                        i10 = 0;
                        c3 = 1;
                        view2 = view;
                        animator = null;
                        view6 = view4;
                        i13 = i10;
                        view3 = view2;
                    }
                    HashMap hashMap = sVar.f6267a;
                    if (view6 == null) {
                        Object obj2 = obj;
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        u uVar2 = t.f6270a;
                        uVar2.t(view3, i10);
                        uVar2.getClass();
                        Float f10 = (Float) hashMap.get(obj2);
                        ObjectAnimator H8 = H(view3, f10 != null ? f10.floatValue() : 1.0f, 0.0f);
                        if (H8 == null) {
                            uVar2.t(view3, visibility);
                            return H8;
                        }
                        x xVar = new x(view3, i9);
                        H8.addListener(xVar);
                        H8.addPauseListener(xVar);
                        a(xVar);
                        return H8;
                    }
                    if (i13 == 0) {
                        int[] iArr = (int[]) hashMap.get("android:visibility:screenLocation");
                        int i15 = iArr[i10];
                        int i16 = iArr[c3];
                        int[] iArr2 = new int[2];
                        frameLayout.getLocationOnScreen(iArr2);
                        view6.offsetLeftAndRight((i15 - iArr2[i10]) - view6.getLeft());
                        view6.offsetTopAndBottom((i16 - iArr2[c3]) - view6.getTop());
                        frameLayout.getOverlay().add(view6);
                    }
                    t.f6270a.getClass();
                    Float f11 = (Float) hashMap.get(obj);
                    ObjectAnimator H9 = H(view6, f11 != null ? f11.floatValue() : 1.0f, 0.0f);
                    if (i13 == 0) {
                        if (H9 == null) {
                            frameLayout.getOverlay().remove(view6);
                            return H9;
                        }
                        view5.setTag(R.id.save_overlay_view, view6);
                        a(new w(this, frameLayout, view6, view5));
                    }
                    return H9;
                }
            } else if ((i12 & 1) == 1 && sVar2 != null) {
                View view8 = sVar2.f6268b;
                if (sVar == null) {
                    View view9 = (View) view8.getParent();
                }
                float floatValue = (sVar == null || (f9 = (Float) sVar.f6267a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f9.floatValue();
                return H(view8, floatValue != 1.0f ? floatValue : 0.0f, 1.0f);
            }
        }
        return null;
    }

    @Override // S1.m
    public final String[] p() {
        return f6225K;
    }

    @Override // S1.m
    public final boolean r(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f6267a.containsKey("android:visibility:visibility") != sVar.f6267a.containsKey("android:visibility:visibility")) {
            return false;
        }
        w0 I8 = I(sVar, sVar2);
        if (I8.f1030a) {
            return I8.f1032c == 0 || I8.f1033d == 0;
        }
        return false;
    }

    public i() {
        this.f6226J = 3;
    }
}
