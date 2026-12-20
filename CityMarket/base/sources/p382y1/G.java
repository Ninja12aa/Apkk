package p382y1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.HashMap;
import p302t0.j;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class G extends n {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f37673y = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f37674x;

    /* JADX INFO: compiled from: Visibility.java */
    public static class a extends AnimatorListenerAdapter implements n.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f37675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f37677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f37678d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f37679e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f37680f = false;

        public a(View view, int i10, boolean z10) {
            this.f37675a = view;
            this.f37676b = i10;
            this.f37677c = (ViewGroup) view.getParent();
            this.f37678d = z10;
            f(true);
        }

        @Override // y1.n.d
        public final void a() {
            f(false);
        }

        @Override // y1.n.d
        public final void b() {
        }

        @Override // y1.n.d
        public final void c(@NonNull n nVar) {
            if (!this.f37680f) {
                y.f37791a.a(this.f37676b, this.f37675a);
                ViewGroup viewGroup = this.f37677c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            nVar.w(this);
        }

        @Override // y1.n.d
        public final void d() {
            f(true);
        }

        @Override // y1.n.d
        public final void e(@NonNull n nVar) {
        }

        public final void f(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f37678d || this.f37679e == z10 || (viewGroup = this.f37677c) == null) {
                return;
            }
            this.f37679e = z10;
            x.a(viewGroup, z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f37680f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f37680f) {
                y.f37791a.a(this.f37676b, this.f37675a);
                ViewGroup viewGroup = this.f37677c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (this.f37680f) {
                return;
            }
            y.f37791a.a(this.f37676b, this.f37675a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (this.f37680f) {
                return;
            }
            y.f37791a.a(0, this.f37675a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f37681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f37682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f37685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f37686f;
    }

    public G() {
        this.f37674x = 3;
    }

    @SuppressLint({"RestrictedApi"})
    public G(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37674x = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f37731c);
        int iC = j.c(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iC != 0) {
            M(iC);
        }
    }

    public static void I(u uVar) {
        int visibility = uVar.f37783b.getVisibility();
        HashMap map = uVar.f37782a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = uVar.f37783b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static b J(u uVar, u uVar2) {
        b bVar = new b();
        bVar.f37681a = false;
        bVar.f37682b = false;
        if (uVar != null) {
            HashMap map = uVar.f37782a;
            if (map.containsKey("android:visibility:visibility")) {
                bVar.f37683c = ((Integer) map.get("android:visibility:visibility")).intValue();
                bVar.f37685e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                bVar.f37683c = -1;
                bVar.f37685e = null;
            }
        } else {
            bVar.f37683c = -1;
            bVar.f37685e = null;
        }
        if (uVar2 != null) {
            HashMap map2 = uVar2.f37782a;
            if (map2.containsKey("android:visibility:visibility")) {
                bVar.f37684d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                bVar.f37686f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                bVar.f37684d = -1;
                bVar.f37686f = null;
            }
        } else {
            bVar.f37684d = -1;
            bVar.f37686f = null;
        }
        if (uVar != null && uVar2 != null) {
            int i10 = bVar.f37683c;
            int i11 = bVar.f37684d;
            if (i10 == i11 && bVar.f37685e == bVar.f37686f) {
                return bVar;
            }
            if (i10 != i11) {
                if (i10 == 0) {
                    bVar.f37682b = false;
                    bVar.f37681a = true;
                } else if (i11 == 0) {
                    bVar.f37682b = true;
                    bVar.f37681a = true;
                }
            } else if (bVar.f37686f == null) {
                bVar.f37682b = false;
                bVar.f37681a = true;
            } else if (bVar.f37685e == null) {
                bVar.f37682b = true;
                bVar.f37681a = true;
            }
        } else if (uVar == null && bVar.f37684d == 0) {
            bVar.f37682b = true;
            bVar.f37681a = true;
        } else if (uVar2 == null && bVar.f37683c == 0) {
            bVar.f37682b = false;
            bVar.f37681a = true;
        }
        return bVar;
    }

    public Animator K(View view, u uVar) {
        return null;
    }

    public Animator L(View view, u uVar) {
        return null;
    }

    public final void M(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f37674x = i10;
    }

    @Override // p382y1.n
    public final void f(@NonNull u uVar) {
        I(uVar);
    }

    @Override // p382y1.n
    public void i(@NonNull u uVar) {
        I(uVar);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fb  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (J(p(r3, false), s(r3, false)).f37681a != false) goto L20;
     */
    @Override // p382y1.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator m(@androidx.annotation.NonNull android.view.ViewGroup r21, p382y1.u r22, p382y1.u r23) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p382y1.G.m(android.view.ViewGroup, y1.u, y1.u):android.animation.Animator");
    }

    @Override // p382y1.n
    public final String[] r() {
        return f37673y;
    }

    @Override // p382y1.n
    public final boolean t(u uVar, u uVar2) {
        if (uVar == null && uVar2 == null) {
            return false;
        }
        if (uVar != null && uVar2 != null && uVar2.f37782a.containsKey("android:visibility:visibility") != uVar.f37782a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarJ = J(uVar, uVar2);
        if (bVarJ.f37681a) {
            return bVarJ.f37683c == 0 || bVarJ.f37684d == 0;
        }
        return false;
    }
}
