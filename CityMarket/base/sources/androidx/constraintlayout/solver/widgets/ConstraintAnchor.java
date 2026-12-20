package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintWidget f14079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f14080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintAnchor f14081d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable f14084g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<ConstraintAnchor> f14078a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14082e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14083f = -1;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14085a;

        static {
            int[] iArr = new int[Type.values().length];
            f14085a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14085a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14085a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14085a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14085a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14085a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14085a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14085a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14085a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f14079b = constraintWidget;
        this.f14080c = type;
    }

    public final void a(ConstraintAnchor constraintAnchor, int i10) {
        b(constraintAnchor, i10, -1, false);
    }

    public final boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            h();
            return true;
        }
        if (!z10 && !g(constraintAnchor)) {
            return false;
        }
        this.f14081d = constraintAnchor;
        if (constraintAnchor.f14078a == null) {
            constraintAnchor.f14078a = new HashSet<>();
        }
        this.f14081d.f14078a.add(this);
        if (i10 > 0) {
            this.f14082e = i10;
        } else {
            this.f14082e = 0;
        }
        this.f14083f = i11;
        return true;
    }

    public final int c() {
        ConstraintAnchor constraintAnchor;
        if (this.f14079b.f14109X == 8) {
            return 0;
        }
        int i10 = this.f14083f;
        return (i10 <= -1 || (constraintAnchor = this.f14081d) == null || constraintAnchor.f14079b.f14109X != 8) ? this.f14082e : i10;
    }

    public final ConstraintAnchor d() {
        int[] iArr = a.f14085a;
        Type type = this.f14080c;
        int i10 = iArr[type.ordinal()];
        ConstraintWidget constraintWidget = this.f14079b;
        switch (i10) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return constraintWidget.f14086A;
            case 3:
                return constraintWidget.f14140y;
            case 4:
                return constraintWidget.f14087B;
            case 5:
                return constraintWidget.f14141z;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final boolean e() {
        HashSet<ConstraintAnchor> hashSet = this.f14078a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f14081d != null;
    }

    public final boolean g(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type type = this.f14080c;
        ConstraintWidget constraintWidget = constraintAnchor.f14079b;
        Type type2 = constraintAnchor.f14080c;
        if (type2 == type) {
            return type != Type.BASELINE || (constraintWidget.f14138w && this.f14079b.f14138w);
        }
        switch (a.f14085a[type.ordinal()]) {
            case 1:
                return (type2 == Type.BASELINE || type2 == Type.CENTER_X || type2 == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = type2 == Type.LEFT || type2 == Type.RIGHT;
                if (constraintWidget instanceof f) {
                    return z10 || type2 == Type.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = type2 == Type.TOP || type2 == Type.BOTTOM;
                if (constraintWidget instanceof f) {
                    return z11 || type2 == Type.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final void h() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f14081d;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f14078a) != null) {
            hashSet.remove(this);
        }
        this.f14081d = null;
        this.f14082e = 0;
        this.f14083f = -1;
    }

    public final void i() {
        SolverVariable solverVariable = this.f14084g;
        if (solverVariable == null) {
            this.f14084g = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.c();
        }
    }

    public final String toString() {
        return this.f14079b.f14110Y + ":" + this.f14080c.toString();
    }
}
