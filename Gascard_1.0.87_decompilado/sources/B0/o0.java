package B0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o0 {
    private static final /* synthetic */ o0[] $VALUES;
    public static final m0 Companion;
    public static final o0 GONE;
    public static final o0 INVISIBLE;
    public static final o0 REMOVED;
    public static final o0 VISIBLE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B0.o0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, B0.m0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B0.o0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B0.o0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, B0.o0] */
    static {
        ?? r02 = new Enum("REMOVED", 0);
        REMOVED = r02;
        ?? r12 = new Enum("VISIBLE", 1);
        VISIBLE = r12;
        ?? r22 = new Enum("GONE", 2);
        GONE = r22;
        ?? r32 = new Enum("INVISIBLE", 3);
        INVISIBLE = r32;
        $VALUES = new o0[]{r02, r12, r22, r32};
        Companion = new Object();
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) $VALUES.clone();
    }

    public final void a(View view, ViewGroup viewGroup) {
        G5.i.f("view", view);
        G5.i.f("container", viewGroup);
        int i6 = n0.f603a[ordinal()];
        ViewGroup viewGroup2 = null;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (Y.K(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                }
                view.setVisibility(8);
                return;
            }
            if (Y.K(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            }
            if (viewGroup2 == null) {
                if (Y.K(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        ViewParent parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        if (viewGroup2 != null) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
            }
            viewGroup2.removeView(view);
        }
    }
}
