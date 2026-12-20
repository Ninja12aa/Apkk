package androidx.constraintlayout.solver.widgets;

import android.view.View;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConstraintAnchor f14086A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ConstraintAnchor f14087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ConstraintAnchor f14088C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ConstraintAnchor f14089D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ConstraintAnchor f14090E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ConstraintAnchor f14091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ConstraintAnchor[] f14092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ArrayList<ConstraintAnchor> f14093H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean[] f14094I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final DimensionBehaviour[] f14095J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ConstraintWidget f14096K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f14097L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f14098M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f14099N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f14100O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f14101P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f14102Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f14103R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f14104S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f14105T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f14106U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f14107V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public View f14108W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f14109X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f14110Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f14111Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14112a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f14113a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.b f14114b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float[] f14115b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.b f14116c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ConstraintWidget[] f14117c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.h f14118d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ConstraintWidget[] f14119d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f14120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f14121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f14122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f14127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f14130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f14133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f14135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f14136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f14137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f14138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f14139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ConstraintAnchor f14140y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ConstraintAnchor f14141z;

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14143b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f14143b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14143b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14143b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14143b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f14142a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14142a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14142a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14142a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14142a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14142a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14142a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14142a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14142a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        this.f14112a = false;
        this.f14118d = new androidx.constraintlayout.solver.widgets.analyzer.h(this);
        this.f14120e = new j(this);
        this.f14121f = new boolean[]{true, true};
        this.f14122g = new int[]{0, 0, 0, 0};
        this.f14123h = -1;
        this.f14124i = -1;
        this.f14125j = 0;
        this.f14126k = 0;
        this.f14127l = new int[2];
        this.f14128m = 0;
        this.f14129n = 0;
        this.f14130o = 1.0f;
        this.f14131p = 0;
        this.f14132q = 0;
        this.f14133r = 1.0f;
        this.f14134s = -1;
        this.f14135t = 1.0f;
        this.f14136u = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f14137v = 0.0f;
        this.f14138w = false;
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f14140y = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f14141z = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f14086A = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f14087B = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f14088C = constraintAnchor5;
        this.f14089D = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f14090E = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f14091F = constraintAnchor6;
        this.f14092G = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor6};
        this.f14093H = new ArrayList<>();
        this.f14094I = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f14095J = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f14096K = null;
        this.f14097L = 0;
        this.f14098M = 0;
        this.f14099N = 0.0f;
        this.f14100O = -1;
        this.f14101P = 0;
        this.f14102Q = 0;
        this.f14103R = 0;
        this.f14106U = 0.5f;
        this.f14107V = 0.5f;
        this.f14109X = 0;
        this.f14110Y = null;
        this.f14111Z = 0;
        this.f14113a0 = 0;
        this.f14115b0 = new float[]{-1.0f, -1.0f};
        this.f14117c0 = new ConstraintWidget[]{null, null};
        this.f14119d0 = new ConstraintWidget[]{null, null};
        a();
    }

    public ConstraintWidget(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public ConstraintWidget(int i10, int i11, int i12, int i13) {
        this.f14112a = false;
        this.f14118d = new androidx.constraintlayout.solver.widgets.analyzer.h(this);
        this.f14120e = new j(this);
        this.f14121f = new boolean[]{true, true};
        this.f14122g = new int[]{0, 0, 0, 0};
        this.f14123h = -1;
        this.f14124i = -1;
        this.f14125j = 0;
        this.f14126k = 0;
        this.f14127l = new int[2];
        this.f14128m = 0;
        this.f14129n = 0;
        this.f14130o = 1.0f;
        this.f14131p = 0;
        this.f14132q = 0;
        this.f14133r = 1.0f;
        this.f14134s = -1;
        this.f14135t = 1.0f;
        this.f14136u = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f14137v = 0.0f;
        this.f14138w = false;
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f14140y = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f14141z = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f14086A = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f14087B = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f14088C = constraintAnchor5;
        this.f14089D = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f14090E = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f14091F = constraintAnchor6;
        this.f14092G = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor6};
        this.f14093H = new ArrayList<>();
        this.f14094I = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f14095J = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f14096K = null;
        this.f14099N = 0.0f;
        this.f14100O = -1;
        this.f14103R = 0;
        this.f14106U = 0.5f;
        this.f14107V = 0.5f;
        this.f14109X = 0;
        this.f14110Y = null;
        this.f14111Z = 0;
        this.f14113a0 = 0;
        this.f14115b0 = new float[]{-1.0f, -1.0f};
        this.f14117c0 = new ConstraintWidget[]{null, null};
        this.f14119d0 = new ConstraintWidget[]{null, null};
        this.f14101P = i10;
        this.f14102Q = i11;
        this.f14097L = i12;
        this.f14098M = i13;
        a();
    }

    public void A(boolean z10, boolean z11) {
        int i10;
        int i11;
        androidx.constraintlayout.solver.widgets.analyzer.h hVar = this.f14118d;
        boolean z12 = z10 & hVar.f14178g;
        j jVar = this.f14120e;
        boolean z13 = z11 & jVar.f14178g;
        int i12 = hVar.f14179h.f14166g;
        int i13 = jVar.f14179h.f14166g;
        int i14 = hVar.f14180i.f14166g;
        int i15 = jVar.f14180i.f14166g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i15 = 0;
            i12 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (z12) {
            this.f14101P = i12;
        }
        if (z13) {
            this.f14102Q = i13;
        }
        if (this.f14109X == 8) {
            this.f14097L = 0;
            this.f14098M = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
        if (z12) {
            if (dimensionBehaviourArr[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.f14097L)) {
                i17 = i11;
            }
            this.f14097L = i17;
            int i19 = this.f14104S;
            if (i17 < i19) {
                this.f14097L = i19;
            }
        }
        if (z13) {
            if (dimensionBehaviourArr[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.f14098M)) {
                i18 = i10;
            }
            this.f14098M = i18;
            int i20 = this.f14105T;
            if (i18 < i20) {
                this.f14098M = i20;
            }
        }
    }

    public void B(androidx.constraintlayout.solver.c cVar) {
        int i10;
        int i11;
        ConstraintAnchor constraintAnchor = this.f14140y;
        cVar.getClass();
        int iM = androidx.constraintlayout.solver.c.m(constraintAnchor);
        int iM2 = androidx.constraintlayout.solver.c.m(this.f14141z);
        int iM3 = androidx.constraintlayout.solver.c.m(this.f14086A);
        int iM4 = androidx.constraintlayout.solver.c.m(this.f14087B);
        androidx.constraintlayout.solver.widgets.analyzer.h hVar = this.f14118d;
        DependencyNode dependencyNode = hVar.f14179h;
        if (dependencyNode.f14169j) {
            DependencyNode dependencyNode2 = hVar.f14180i;
            if (dependencyNode2.f14169j) {
                iM = dependencyNode.f14166g;
                iM3 = dependencyNode2.f14166g;
            }
        }
        j jVar = this.f14120e;
        DependencyNode dependencyNode3 = jVar.f14179h;
        if (dependencyNode3.f14169j) {
            DependencyNode dependencyNode4 = jVar.f14180i;
            if (dependencyNode4.f14169j) {
                iM2 = dependencyNode3.f14166g;
                iM4 = dependencyNode4.f14166g;
            }
        }
        int i12 = iM4 - iM2;
        if (iM3 - iM < 0 || i12 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM = 0;
            iM2 = 0;
            iM3 = 0;
            iM4 = 0;
        }
        int i13 = iM3 - iM;
        int i14 = iM4 - iM2;
        this.f14101P = iM;
        this.f14102Q = iM2;
        if (this.f14109X == 8) {
            this.f14097L = 0;
            this.f14098M = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i13 < (i11 = this.f14097L)) {
            i13 = i11;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i14 < (i10 = this.f14098M)) {
            i14 = i10;
        }
        this.f14097L = i13;
        this.f14098M = i14;
        int i15 = this.f14105T;
        if (i14 < i15) {
            this.f14098M = i15;
        }
        int i16 = this.f14104S;
        if (i13 < i16) {
            this.f14097L = i16;
        }
    }

    public final void a() {
        ConstraintAnchor constraintAnchor = this.f14140y;
        ArrayList<ConstraintAnchor> arrayList = this.f14093H;
        arrayList.add(constraintAnchor);
        arrayList.add(this.f14141z);
        arrayList.add(this.f14086A);
        arrayList.add(this.f14087B);
        arrayList.add(this.f14089D);
        arrayList.add(this.f14090E);
        arrayList.add(this.f14091F);
        arrayList.add(this.f14088C);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16331. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void b(androidx.constraintlayout.solver.c r59) {
        /*
            Method dump skipped, instruction units count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.b(androidx.constraintlayout.solver.c):void");
    }

    public boolean c() {
        return this.f14109X != 8;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01cf A[PHI: r3 r6
      0x01cf: PHI (r3v33 int) = (r3v6 int), (r3v6 int), (r3v34 int) binds: [B:116:0x01e1, B:117:0x01e3, B:112:0x01c8] A[DONT_GENERATE, DONT_INLINE]
      0x01cf: PHI (r6v26 androidx.constraintlayout.solver.SolverVariable) = 
      (r6v22 androidx.constraintlayout.solver.SolverVariable)
      (r6v22 androidx.constraintlayout.solver.SolverVariable)
      (r6v28 androidx.constraintlayout.solver.SolverVariable)
     binds: [B:116:0x01e1, B:117:0x01e3, B:112:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x01db  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:186:0x0304  */
    /* JADX WARN: Code duplicated, block: B:189:0x031e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:190:0x031f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0325  */
    /* JADX WARN: Code duplicated, block: B:193:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0336  */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0354 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x0364  */
    /* JADX WARN: Code duplicated, block: B:212:0x036a  */
    /* JADX WARN: Code duplicated, block: B:213:0x036c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0372 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x037b  */
    /* JADX WARN: Code duplicated, block: B:223:0x037f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0385  */
    /* JADX WARN: Code duplicated, block: B:228:0x0389  */
    /* JADX WARN: Code duplicated, block: B:230:0x038d  */
    /* JADX WARN: Code duplicated, block: B:231:0x038f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0397  */
    /* JADX WARN: Code duplicated, block: B:236:0x039d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x03a5 A[PHI: r3
      0x03a5: PHI (r3v18 int) = (r3v17 int), (r3v22 int), (r3v22 int), (r3v22 int) binds: [B:233:0x0395, B:235:0x039b, B:236:0x039d, B:238:0x03a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x03b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:245:0x03be  */
    /* JADX WARN: Code duplicated, block: B:247:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:248:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:257:0x03db  */
    /* JADX WARN: Code duplicated, block: B:259:0x03e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:262:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:263:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:267:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:269:0x040a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x043e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:76:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0117  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0130  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x018a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0192  */
    public final void d(androidx.constraintlayout.solver.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z14, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, int i14, int i15, int i16, int i17, float f11, boolean z19) {
        int i18;
        boolean z20;
        int iMin;
        int i19;
        int i20;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        SolverVariable solverVariableJ;
        SolverVariable solverVariableJ2;
        int i21;
        char c10;
        char c11;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable3;
        int i22;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        int i23;
        int i24;
        boolean z25;
        boolean z26;
        int i25;
        ConstraintWidget constraintWidget;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        int iMin2;
        int i26;
        int i27;
        int i28;
        int iC;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int iC2;
        int i35 = i16;
        int i36 = i17;
        SolverVariable solverVariableJ3 = cVar.j(constraintAnchor);
        SolverVariable solverVariableJ4 = cVar.j(constraintAnchor2);
        SolverVariable solverVariableJ5 = cVar.j(constraintAnchor.f14081d);
        SolverVariable solverVariableJ6 = cVar.j(constraintAnchor2.f14081d);
        boolean zF = constraintAnchor.f();
        boolean zF2 = constraintAnchor2.f();
        boolean zF3 = this.f14091F.f();
        int i37 = zF2 ? (zF ? 1 : 0) + 1 : zF ? 1 : 0;
        if (zF3) {
            i37++;
        }
        int i38 = i37;
        int i39 = z15 ? 3 : i14;
        int i40 = a.f14143b[dimensionBehaviour.ordinal()];
        if (i40 != 1 && i40 != 2 && i40 != 3 && i40 == 4) {
            i18 = i39;
            if (i18 != 4) {
                z20 = true;
            }
            if (this.f14109X == 8) {
                iMin = 0;
                z20 = false;
            } else {
                iMin = i11;
            }
            if (!z19) {
                if (zF && !zF2 && !zF3) {
                    cVar.d(solverVariableJ3, i10);
                } else if (zF && !zF2) {
                    i19 = 8;
                    cVar.e(solverVariableJ3, solverVariableJ5, constraintAnchor.c(), 8);
                }
                i19 = 8;
            } else {
                i19 = 8;
            }
            if (!z20) {
                if (i38 != 2 || z15 || (i18 != 1 && i18 != 0)) {
                    if (i35 == -2) {
                        i35 = iMin;
                    }
                    if (i36 == -2) {
                        i36 = iMin;
                    }
                    if (iMin > 0 && i18 != 1) {
                        iMin = 0;
                    }
                    if (i35 > 0) {
                        cVar.f(solverVariableJ4, solverVariableJ3, i35, 8);
                        iMin = Math.max(iMin, i35);
                    }
                    if (i36 > 0) {
                        if (z11 || i18 != 1) {
                            cVar.g(solverVariableJ4, solverVariableJ3, i36, 8);
                        }
                        iMin = Math.min(iMin, i36);
                    }
                    if (i18 == 1) {
                        if (z11) {
                            cVar.e(solverVariableJ4, solverVariableJ3, iMin, 8);
                        } else if (z16) {
                            cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                            cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                        } else {
                            cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                            cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                        }
                    } else if (i18 == 2) {
                        type = ConstraintAnchor.Type.TOP;
                        type2 = constraintAnchor.f14080c;
                        if (type2 != type || type2 == ConstraintAnchor.Type.BOTTOM) {
                            solverVariableJ = cVar.j(this.f14096K.h(type));
                            solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.BOTTOM));
                        } else {
                            solverVariableJ = cVar.j(this.f14096K.h(ConstraintAnchor.Type.LEFT));
                            solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.RIGHT));
                        }
                        androidx.constraintlayout.solver.b bVarK = cVar.k();
                        bVarK.f14043d.i(solverVariableJ4, -1.0f);
                        bVarK.f14043d.i(solverVariableJ3, 1.0f);
                        bVarK.f14043d.i(solverVariableJ2, f11);
                        bVarK.f14043d.i(solverVariableJ, -f11);
                        cVar.c(bVarK);
                    } else {
                        i38 = i38 == true ? 1 : 0;
                        i20 = i35;
                        z13 = true;
                    }
                    if (!z19) {
                        i21 = 8;
                        c10 = 1;
                        c11 = 2;
                    } else {
                        if (!z16) {
                            if ((!zF || zF2 || zF3) && (!zF || zF2)) {
                                if (!zF || !zF2) {
                                    solverVariable3 = solverVariableJ6;
                                    i22 = 5;
                                    if (zF && zF2) {
                                        ConstraintWidget constraintWidget2 = constraintAnchor.f14081d.f14079b;
                                        ConstraintWidget constraintWidget3 = constraintAnchor2.f14081d.f14079b;
                                        ConstraintWidget constraintWidget4 = this.f14096K;
                                        int i41 = 6;
                                        if (z20) {
                                            if (i18 == 0) {
                                                if (i36 == 0 && i20 == 0) {
                                                    z23 = false;
                                                    z24 = true;
                                                    i34 = 8;
                                                    i23 = 8;
                                                } else {
                                                    z23 = true;
                                                    z24 = false;
                                                    i34 = 5;
                                                    i23 = 5;
                                                }
                                                if ((constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                    i24 = i34;
                                                    z22 = false;
                                                    z21 = true;
                                                    i23 = 4;
                                                } else {
                                                    i24 = i34;
                                                    z22 = false;
                                                    z21 = true;
                                                }
                                            } else {
                                                if (i18 == 1) {
                                                    i41 = 6;
                                                    z22 = true;
                                                    z23 = true;
                                                    z21 = true;
                                                    z24 = false;
                                                    i23 = 4;
                                                } else {
                                                    if (i18 != 3) {
                                                        z21 = true;
                                                        z22 = false;
                                                        z23 = false;
                                                    } else if (this.f14134s == -1) {
                                                        if (z17) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z21 = true;
                                                            z24 = true;
                                                            i41 = z11 ? 5 : 4;
                                                        } else {
                                                            z22 = true;
                                                            z23 = true;
                                                            z21 = true;
                                                            z24 = true;
                                                            i41 = 8;
                                                        }
                                                        i23 = 5;
                                                    } else if (z15) {
                                                        if (i15 != 2) {
                                                            z21 = true;
                                                            if (i15 != 1) {
                                                                i32 = 8;
                                                                i33 = 5;
                                                            }
                                                            i24 = i32;
                                                            i23 = i33;
                                                            z22 = z21;
                                                            z23 = z22;
                                                            z24 = z23;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        i32 = 5;
                                                        i33 = 4;
                                                        i24 = i32;
                                                        i23 = i33;
                                                        z22 = z21;
                                                        z23 = z22;
                                                        z24 = z23;
                                                    } else {
                                                        z21 = true;
                                                        if (i36 > 0) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i41 = 6;
                                                            i23 = 5;
                                                        } else if (i36 != 0 || i20 != 0) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i41 = 6;
                                                            i23 = 4;
                                                        } else if (z17) {
                                                            i24 = (constraintWidget2 == constraintWidget4 || constraintWidget3 == constraintWidget4) ? 5 : 4;
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i41 = 6;
                                                            i23 = 4;
                                                        } else {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i41 = 6;
                                                            i23 = 8;
                                                        }
                                                        i24 = 5;
                                                    }
                                                    if (z22 || solverVariableJ5 != solverVariable3 || constraintWidget2 == constraintWidget4) {
                                                        z25 = z22;
                                                        z26 = z21;
                                                    } else {
                                                        z26 = false;
                                                        z25 = false;
                                                    }
                                                    if (z23) {
                                                        if (this.f14109X == 8) {
                                                            i41 = 4;
                                                        }
                                                        constraintWidget = constraintWidget2;
                                                        i25 = 8;
                                                        cVar.b(solverVariableJ3, solverVariableJ5, constraintAnchor.c(), f10, solverVariable3, solverVariableJ4, constraintAnchor2.c(), i41);
                                                    } else {
                                                        i25 = 8;
                                                        constraintWidget = constraintWidget2;
                                                    }
                                                    if (this.f14109X == i25) {
                                                        return;
                                                    }
                                                    solverVariable4 = solverVariable3;
                                                    if (z25) {
                                                        if (z11 || solverVariableJ5 == solverVariable4 || z20 || !((constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a))) {
                                                            i31 = i24;
                                                        } else {
                                                            i31 = 6;
                                                        }
                                                        solverVariable5 = solverVariableJ3;
                                                        cVar.f(solverVariable5, solverVariableJ5, constraintAnchor.c(), i31);
                                                        solverVariableJ4 = solverVariableJ4;
                                                        cVar.g(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i31);
                                                        i24 = i31;
                                                    } else {
                                                        solverVariableJ4 = solverVariableJ4;
                                                        solverVariable5 = solverVariableJ3;
                                                    }
                                                    if (z11 || !z18 || (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                        iMin2 = i23;
                                                        i26 = i24;
                                                    } else {
                                                        iMin2 = 6;
                                                        i26 = 6;
                                                        z26 = z21;
                                                    }
                                                    if (z26) {
                                                        if (z24 && (!z17 || z12)) {
                                                            if (constraintWidget != constraintWidget4 && constraintWidget3 != constraintWidget4) {
                                                                i41 = iMin2;
                                                            }
                                                            if ((constraintWidget instanceof f) || (constraintWidget3 instanceof f)) {
                                                                i41 = 5;
                                                            }
                                                            if ((constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                                i41 = 5;
                                                            }
                                                            if (z17) {
                                                                i30 = 5;
                                                            } else {
                                                                i30 = i41;
                                                            }
                                                            iMin2 = Math.max(i30, iMin2);
                                                        }
                                                        if (z11) {
                                                            iMin2 = Math.min(i26, iMin2);
                                                            if (z15 || z17 || !(constraintWidget == constraintWidget4 || constraintWidget3 == constraintWidget4)) {
                                                                i29 = iMin2;
                                                            } else {
                                                                i29 = 4;
                                                            }
                                                        } else {
                                                            i29 = iMin2;
                                                        }
                                                        cVar.e(solverVariable5, solverVariableJ5, constraintAnchor.c(), i29);
                                                        cVar.e(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i29);
                                                    }
                                                    if (z11) {
                                                        if (solverVariable == solverVariableJ5) {
                                                            iC = constraintAnchor.c();
                                                        } else {
                                                            iC = 0;
                                                        }
                                                        if (solverVariableJ5 != solverVariable) {
                                                            i27 = 5;
                                                            cVar.f(solverVariable5, solverVariable, iC, 5);
                                                        } else {
                                                            i27 = 5;
                                                        }
                                                    } else {
                                                        i27 = 5;
                                                    }
                                                    if (z11 && z20 && i12 == 0 && i20 == 0) {
                                                        if (z20 || i28 != 3) {
                                                            i28 = i18;
                                                            cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                                        } else {
                                                            cVar.f(solverVariableJ4, solverVariable5, 0, i25);
                                                        }
                                                    }
                                                }
                                                i24 = 8;
                                                if (z22) {
                                                    z25 = z22;
                                                    z26 = z21;
                                                } else {
                                                    z25 = z22;
                                                    z26 = z21;
                                                }
                                                if (z23) {
                                                    if (this.f14109X == 8) {
                                                        i41 = 4;
                                                    }
                                                    constraintWidget = constraintWidget2;
                                                    i25 = 8;
                                                    cVar.b(solverVariableJ3, solverVariableJ5, constraintAnchor.c(), f10, solverVariable3, solverVariableJ4, constraintAnchor2.c(), i41);
                                                } else {
                                                    i25 = 8;
                                                    constraintWidget = constraintWidget2;
                                                }
                                                if (this.f14109X == i25) {
                                                    return;
                                                }
                                                solverVariable4 = solverVariable3;
                                                if (z25) {
                                                    if (z11) {
                                                        i31 = i24;
                                                    } else {
                                                        i31 = i24;
                                                    }
                                                    solverVariable5 = solverVariableJ3;
                                                    cVar.f(solverVariable5, solverVariableJ5, constraintAnchor.c(), i31);
                                                    solverVariableJ4 = solverVariableJ4;
                                                    cVar.g(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i31);
                                                    i24 = i31;
                                                } else {
                                                    solverVariableJ4 = solverVariableJ4;
                                                    solverVariable5 = solverVariableJ3;
                                                }
                                                if (z11) {
                                                    iMin2 = i23;
                                                    i26 = i24;
                                                } else {
                                                    iMin2 = i23;
                                                    i26 = i24;
                                                }
                                                if (z26) {
                                                    if (z24) {
                                                        if (constraintWidget != constraintWidget4) {
                                                            i41 = iMin2;
                                                        }
                                                        if (constraintWidget instanceof f) {
                                                            i41 = 5;
                                                        } else {
                                                            i41 = 5;
                                                        }
                                                        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
                                                            i41 = 5;
                                                        } else {
                                                            i41 = 5;
                                                        }
                                                        if (z17) {
                                                            i30 = 5;
                                                        } else {
                                                            i30 = i41;
                                                        }
                                                        iMin2 = Math.max(i30, iMin2);
                                                    }
                                                    if (z11) {
                                                        iMin2 = Math.min(i26, iMin2);
                                                        if (z15) {
                                                            i29 = iMin2;
                                                        } else {
                                                            i29 = iMin2;
                                                        }
                                                    } else {
                                                        i29 = iMin2;
                                                    }
                                                    cVar.e(solverVariable5, solverVariableJ5, constraintAnchor.c(), i29);
                                                    cVar.e(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i29);
                                                }
                                                if (z11) {
                                                    i27 = 5;
                                                } else {
                                                    if (solverVariable == solverVariableJ5) {
                                                        iC = constraintAnchor.c();
                                                    } else {
                                                        iC = 0;
                                                    }
                                                    if (solverVariableJ5 != solverVariable) {
                                                        i27 = 5;
                                                        cVar.f(solverVariable5, solverVariable, iC, 5);
                                                    } else {
                                                        i27 = 5;
                                                    }
                                                }
                                                if (z11) {
                                                    if (z20) {
                                                        i28 = i18;
                                                        cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                                    } else {
                                                        i28 = i18;
                                                        cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                                    }
                                                }
                                            }
                                            i41 = 6;
                                            if (z22) {
                                                z25 = z22;
                                                z26 = z21;
                                            } else {
                                                z25 = z22;
                                                z26 = z21;
                                            }
                                            if (z23) {
                                                if (this.f14109X == 8) {
                                                    i41 = 4;
                                                }
                                                constraintWidget = constraintWidget2;
                                                i25 = 8;
                                                cVar.b(solverVariableJ3, solverVariableJ5, constraintAnchor.c(), f10, solverVariable3, solverVariableJ4, constraintAnchor2.c(), i41);
                                            } else {
                                                i25 = 8;
                                                constraintWidget = constraintWidget2;
                                            }
                                            if (this.f14109X == i25) {
                                                return;
                                            }
                                            solverVariable4 = solverVariable3;
                                            if (z25) {
                                                if (z11) {
                                                    i31 = i24;
                                                } else {
                                                    i31 = i24;
                                                }
                                                solverVariable5 = solverVariableJ3;
                                                cVar.f(solverVariable5, solverVariableJ5, constraintAnchor.c(), i31);
                                                solverVariableJ4 = solverVariableJ4;
                                                cVar.g(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i31);
                                                i24 = i31;
                                            } else {
                                                solverVariableJ4 = solverVariableJ4;
                                                solverVariable5 = solverVariableJ3;
                                            }
                                            if (z11) {
                                                iMin2 = i23;
                                                i26 = i24;
                                            } else {
                                                iMin2 = i23;
                                                i26 = i24;
                                            }
                                            if (z26) {
                                                if (z24) {
                                                    if (constraintWidget != constraintWidget4) {
                                                        i41 = iMin2;
                                                    }
                                                    if (constraintWidget instanceof f) {
                                                        i41 = 5;
                                                    } else {
                                                        i41 = 5;
                                                    }
                                                    if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
                                                        i41 = 5;
                                                    } else {
                                                        i41 = 5;
                                                    }
                                                    if (z17) {
                                                        i30 = 5;
                                                    } else {
                                                        i30 = i41;
                                                    }
                                                    iMin2 = Math.max(i30, iMin2);
                                                }
                                                if (z11) {
                                                    iMin2 = Math.min(i26, iMin2);
                                                    if (z15) {
                                                        i29 = iMin2;
                                                    } else {
                                                        i29 = iMin2;
                                                    }
                                                } else {
                                                    i29 = iMin2;
                                                }
                                                cVar.e(solverVariable5, solverVariableJ5, constraintAnchor.c(), i29);
                                                cVar.e(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i29);
                                            }
                                            if (z11) {
                                                i27 = 5;
                                            } else {
                                                if (solverVariable == solverVariableJ5) {
                                                    iC = constraintAnchor.c();
                                                } else {
                                                    iC = 0;
                                                }
                                                if (solverVariableJ5 != solverVariable) {
                                                    i27 = 5;
                                                    cVar.f(solverVariable5, solverVariable, iC, 5);
                                                } else {
                                                    i27 = 5;
                                                }
                                            }
                                            if (z11) {
                                                if (z20) {
                                                    i28 = i18;
                                                    cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                                } else {
                                                    i28 = i18;
                                                    cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                                }
                                            }
                                        } else {
                                            z21 = true;
                                            z22 = true;
                                            z23 = true;
                                        }
                                        z24 = false;
                                        i23 = 4;
                                        i24 = 5;
                                        if (z22) {
                                            z25 = z22;
                                            z26 = z21;
                                        } else {
                                            z25 = z22;
                                            z26 = z21;
                                        }
                                        if (z23) {
                                            if (this.f14109X == 8) {
                                                i41 = 4;
                                            }
                                            constraintWidget = constraintWidget2;
                                            i25 = 8;
                                            cVar.b(solverVariableJ3, solverVariableJ5, constraintAnchor.c(), f10, solverVariable3, solverVariableJ4, constraintAnchor2.c(), i41);
                                        } else {
                                            i25 = 8;
                                            constraintWidget = constraintWidget2;
                                        }
                                        if (this.f14109X == i25) {
                                            return;
                                        }
                                        solverVariable4 = solverVariable3;
                                        if (z25) {
                                            if (z11) {
                                                i31 = i24;
                                            } else {
                                                i31 = i24;
                                            }
                                            solverVariable5 = solverVariableJ3;
                                            cVar.f(solverVariable5, solverVariableJ5, constraintAnchor.c(), i31);
                                            solverVariableJ4 = solverVariableJ4;
                                            cVar.g(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i31);
                                            i24 = i31;
                                        } else {
                                            solverVariableJ4 = solverVariableJ4;
                                            solverVariable5 = solverVariableJ3;
                                        }
                                        if (z11) {
                                            iMin2 = i23;
                                            i26 = i24;
                                        } else {
                                            iMin2 = i23;
                                            i26 = i24;
                                        }
                                        if (z26) {
                                            if (z24) {
                                                if (constraintWidget != constraintWidget4) {
                                                    i41 = iMin2;
                                                }
                                                if (constraintWidget instanceof f) {
                                                    i41 = 5;
                                                } else {
                                                    i41 = 5;
                                                }
                                                if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
                                                    i41 = 5;
                                                } else {
                                                    i41 = 5;
                                                }
                                                if (z17) {
                                                    i30 = 5;
                                                } else {
                                                    i30 = i41;
                                                }
                                                iMin2 = Math.max(i30, iMin2);
                                            }
                                            if (z11) {
                                                iMin2 = Math.min(i26, iMin2);
                                                if (z15) {
                                                    i29 = iMin2;
                                                } else {
                                                    i29 = iMin2;
                                                }
                                            } else {
                                                i29 = iMin2;
                                            }
                                            cVar.e(solverVariable5, solverVariableJ5, constraintAnchor.c(), i29);
                                            cVar.e(solverVariableJ4, solverVariable4, -constraintAnchor2.c(), i29);
                                        }
                                        if (z11) {
                                            i27 = 5;
                                        } else {
                                            if (solverVariable == solverVariableJ5) {
                                                iC = constraintAnchor.c();
                                            } else {
                                                iC = 0;
                                            }
                                            if (solverVariableJ5 != solverVariable) {
                                                i27 = 5;
                                                cVar.f(solverVariable5, solverVariable, iC, 5);
                                            } else {
                                                i27 = 5;
                                            }
                                        }
                                        if (z11) {
                                            if (z20) {
                                                i28 = i18;
                                                cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                            } else {
                                                i28 = i18;
                                                cVar.f(solverVariableJ4, solverVariable5, 0, i27);
                                            }
                                        }
                                    }
                                    if (!z11) {
                                        i28 = i18;
                                        return;
                                    }
                                    if (z13) {
                                        if (constraintAnchor2.f14081d != null) {
                                            iC2 = constraintAnchor2.c();
                                        } else {
                                            iC2 = 0;
                                        }
                                        if (solverVariable4 != solverVariable2) {
                                            cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                cVar.e(solverVariableJ4, solverVariable3, -constraintAnchor2.c(), 8);
                                if (z11) {
                                    solverVariable3 = solverVariableJ6;
                                    i22 = 5;
                                    cVar.f(solverVariableJ3, solverVariable, 0, 5);
                                } else {
                                    solverVariable3 = solverVariableJ6;
                                    solverVariable4 = solverVariable3;
                                }
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                                if (!z11) {
                                    i28 = i18;
                                    return;
                                }
                                if (z13) {
                                    if (constraintAnchor2.f14081d != null) {
                                        iC2 = constraintAnchor2.c();
                                    } else {
                                        iC2 = 0;
                                    }
                                    if (solverVariable4 != solverVariable2) {
                                        cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            solverVariable4 = solverVariableJ6;
                            i27 = 5;
                            if (!z11) {
                                i28 = i18;
                                return;
                            }
                            if (z13) {
                                if (constraintAnchor2.f14081d != null) {
                                    iC2 = constraintAnchor2.c();
                                } else {
                                    iC2 = 0;
                                }
                                if (solverVariable4 != solverVariable2) {
                                    cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        c11 = 2;
                        i21 = 8;
                        c10 = 1;
                    }
                    if (i38 >= c11 && z11 && z13) {
                        cVar.f(solverVariableJ3, solverVariable, 0, i21);
                        ConstraintAnchor constraintAnchor4 = this.f14088C;
                        char c12 = (z10 || constraintAnchor4.f14081d == null) ? c10 : (char) 0;
                        if (!z10 && (constraintAnchor3 = constraintAnchor4.f14081d) != null) {
                            ConstraintWidget constraintWidget5 = constraintAnchor3.f14079b;
                            if (constraintWidget5.f14099N != 0.0f) {
                                DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.f14095J;
                                DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                                DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[c10] == dimensionBehaviour3) {
                                    c12 = c10;
                                } else {
                                    c12 = 0;
                                }
                            } else {
                                c12 = 0;
                            }
                        }
                        if (c12 != 0) {
                            cVar.f(solverVariable2, solverVariableJ4, 0, i21);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iMax = Math.max(i35, iMin);
                if (i36 > 0) {
                    iMax = Math.min(i36, iMax);
                }
                cVar.e(solverVariableJ4, solverVariableJ3, iMax, 8);
                i20 = i35;
                z20 = false;
                if (!z19) {
                    i21 = 8;
                    c10 = 1;
                    c11 = 2;
                } else {
                    if (!z16) {
                        if (zF) {
                            if (!zF) {
                                solverVariable3 = solverVariableJ6;
                                i22 = 5;
                                if (zF) {
                                    i27 = i22;
                                    solverVariable4 = solverVariable3;
                                    solverVariableJ4 = solverVariableJ4;
                                    z13 = z13;
                                } else {
                                    i27 = i22;
                                    solverVariable4 = solverVariable3;
                                    solverVariableJ4 = solverVariableJ4;
                                    z13 = z13;
                                }
                            } else {
                                solverVariable3 = solverVariableJ6;
                                i22 = 5;
                                if (zF) {
                                    i27 = i22;
                                    solverVariable4 = solverVariable3;
                                    solverVariableJ4 = solverVariableJ4;
                                    z13 = z13;
                                } else {
                                    i27 = i22;
                                    solverVariable4 = solverVariable3;
                                    solverVariableJ4 = solverVariableJ4;
                                    z13 = z13;
                                }
                            }
                        } else if (!zF) {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        } else {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        }
                        if (!z11) {
                            i28 = i18;
                            return;
                        }
                        if (z13) {
                            if (constraintAnchor2.f14081d != null) {
                                iC2 = constraintAnchor2.c();
                            } else {
                                iC2 = 0;
                            }
                            if (solverVariable4 != solverVariable2) {
                                cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c11 = 2;
                    i21 = 8;
                    c10 = 1;
                }
                if (i38 >= c11) {
                }
            }
            if (z14) {
                cVar.e(solverVariableJ4, solverVariableJ3, 0, 3);
                if (i12 > 0) {
                    cVar.f(solverVariableJ4, solverVariableJ3, i12, i19);
                }
                if (i13 < Integer.MAX_VALUE) {
                    cVar.g(solverVariableJ4, solverVariableJ3, i13, i19);
                }
            } else {
                cVar.e(solverVariableJ4, solverVariableJ3, iMin, i19);
            }
            z13 = z13;
            i38 = i38 == true ? 1 : 0;
            i20 = i35;
            if (!z19) {
                i21 = 8;
                c10 = 1;
                c11 = 2;
            } else {
                if (!z16) {
                    if (zF) {
                        if (!zF) {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        } else {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        }
                    } else if (!zF) {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    } else {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    }
                    if (!z11) {
                        i28 = i18;
                        return;
                    }
                    if (z13) {
                        if (constraintAnchor2.f14081d != null) {
                            iC2 = constraintAnchor2.c();
                        } else {
                            iC2 = 0;
                        }
                        if (solverVariable4 != solverVariable2) {
                            cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c11 = 2;
                i21 = 8;
                c10 = 1;
            }
            if (i38 >= c11) {
            }
        }
        i18 = i39;
        z20 = false;
        if (this.f14109X == 8) {
            iMin = 0;
            z20 = false;
        } else {
            iMin = i11;
        }
        if (!z19) {
            i19 = 8;
        } else if (zF) {
            if (zF) {
                i19 = 8;
            } else {
                i19 = 8;
            }
        } else if (zF) {
            i19 = 8;
        } else {
            i19 = 8;
        }
        if (!z20) {
            if (i38 != 2) {
                if (i35 == -2) {
                    i35 = iMin;
                }
                if (i36 == -2) {
                    i36 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i35 > 0) {
                    cVar.f(solverVariableJ4, solverVariableJ3, i35, 8);
                    iMin = Math.max(iMin, i35);
                }
                if (i36 > 0) {
                    if (z11) {
                        cVar.g(solverVariableJ4, solverVariableJ3, i36, 8);
                    } else {
                        cVar.g(solverVariableJ4, solverVariableJ3, i36, 8);
                    }
                    iMin = Math.min(iMin, i36);
                }
                if (i18 == 1) {
                    if (z11) {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 8);
                    } else if (z16) {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                        cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                    } else {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                        cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                    }
                } else if (i18 == 2) {
                    type = ConstraintAnchor.Type.TOP;
                    type2 = constraintAnchor.f14080c;
                    if (type2 != type) {
                        solverVariableJ = cVar.j(this.f14096K.h(type));
                        solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableJ = cVar.j(this.f14096K.h(type));
                        solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.BOTTOM));
                    }
                    androidx.constraintlayout.solver.b bVarK2 = cVar.k();
                    bVarK2.f14043d.i(solverVariableJ4, -1.0f);
                    bVarK2.f14043d.i(solverVariableJ3, 1.0f);
                    bVarK2.f14043d.i(solverVariableJ2, f11);
                    bVarK2.f14043d.i(solverVariableJ, -f11);
                    cVar.c(bVarK2);
                    i20 = i35;
                    z20 = false;
                } else {
                    i38 = i38 == true ? 1 : 0;
                    i20 = i35;
                    z13 = true;
                }
            } else {
                if (i35 == -2) {
                    i35 = iMin;
                }
                if (i36 == -2) {
                    i36 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i35 > 0) {
                    cVar.f(solverVariableJ4, solverVariableJ3, i35, 8);
                    iMin = Math.max(iMin, i35);
                }
                if (i36 > 0) {
                    if (z11) {
                        cVar.g(solverVariableJ4, solverVariableJ3, i36, 8);
                    } else {
                        cVar.g(solverVariableJ4, solverVariableJ3, i36, 8);
                    }
                    iMin = Math.min(iMin, i36);
                }
                if (i18 == 1) {
                    if (z11) {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 8);
                    } else if (z16) {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                        cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                    } else {
                        cVar.e(solverVariableJ4, solverVariableJ3, iMin, 5);
                        cVar.g(solverVariableJ4, solverVariableJ3, iMin, 8);
                    }
                } else if (i18 == 2) {
                    type = ConstraintAnchor.Type.TOP;
                    type2 = constraintAnchor.f14080c;
                    if (type2 != type) {
                        solverVariableJ = cVar.j(this.f14096K.h(type));
                        solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableJ = cVar.j(this.f14096K.h(type));
                        solverVariableJ2 = cVar.j(this.f14096K.h(ConstraintAnchor.Type.BOTTOM));
                    }
                    androidx.constraintlayout.solver.b bVarK3 = cVar.k();
                    bVarK3.f14043d.i(solverVariableJ4, -1.0f);
                    bVarK3.f14043d.i(solverVariableJ3, 1.0f);
                    bVarK3.f14043d.i(solverVariableJ2, f11);
                    bVarK3.f14043d.i(solverVariableJ, -f11);
                    cVar.c(bVarK3);
                    i20 = i35;
                    z20 = false;
                } else {
                    i38 = i38 == true ? 1 : 0;
                    i20 = i35;
                    z13 = true;
                }
            }
            if (!z19) {
                i21 = 8;
                c10 = 1;
                c11 = 2;
            } else {
                if (!z16) {
                    if (zF) {
                        if (!zF) {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        } else {
                            solverVariable3 = solverVariableJ6;
                            i22 = 5;
                            if (zF) {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            } else {
                                i27 = i22;
                                solverVariable4 = solverVariable3;
                                solverVariableJ4 = solverVariableJ4;
                                z13 = z13;
                            }
                        }
                    } else if (!zF) {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    } else {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    }
                    if (!z11) {
                        i28 = i18;
                        return;
                    }
                    if (z13) {
                        if (constraintAnchor2.f14081d != null) {
                            iC2 = constraintAnchor2.c();
                        } else {
                            iC2 = 0;
                        }
                        if (solverVariable4 != solverVariable2) {
                            cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c11 = 2;
                i21 = 8;
                c10 = 1;
            }
            if (i38 >= c11) {
            }
        }
        if (z14) {
            cVar.e(solverVariableJ4, solverVariableJ3, 0, 3);
            if (i12 > 0) {
                cVar.f(solverVariableJ4, solverVariableJ3, i12, i19);
            }
            if (i13 < Integer.MAX_VALUE) {
                cVar.g(solverVariableJ4, solverVariableJ3, i13, i19);
            }
        } else {
            cVar.e(solverVariableJ4, solverVariableJ3, iMin, i19);
        }
        z13 = z13;
        i38 = i38 == true ? 1 : 0;
        i20 = i35;
        if (!z19) {
            i21 = 8;
            c10 = 1;
            c11 = 2;
        } else {
            if (!z16) {
                if (zF) {
                    if (!zF) {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    } else {
                        solverVariable3 = solverVariableJ6;
                        i22 = 5;
                        if (zF) {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        } else {
                            i27 = i22;
                            solverVariable4 = solverVariable3;
                            solverVariableJ4 = solverVariableJ4;
                            z13 = z13;
                        }
                    }
                } else if (!zF) {
                    solverVariable3 = solverVariableJ6;
                    i22 = 5;
                    if (zF) {
                        i27 = i22;
                        solverVariable4 = solverVariable3;
                        solverVariableJ4 = solverVariableJ4;
                        z13 = z13;
                    } else {
                        i27 = i22;
                        solverVariable4 = solverVariable3;
                        solverVariableJ4 = solverVariableJ4;
                        z13 = z13;
                    }
                } else {
                    solverVariable3 = solverVariableJ6;
                    i22 = 5;
                    if (zF) {
                        i27 = i22;
                        solverVariable4 = solverVariable3;
                        solverVariableJ4 = solverVariableJ4;
                        z13 = z13;
                    } else {
                        i27 = i22;
                        solverVariable4 = solverVariable3;
                        solverVariableJ4 = solverVariableJ4;
                        z13 = z13;
                    }
                }
                if (!z11) {
                    i28 = i18;
                    return;
                }
                if (z13) {
                    if (constraintAnchor2.f14081d != null) {
                        iC2 = constraintAnchor2.c();
                    } else {
                        iC2 = 0;
                    }
                    if (solverVariable4 != solverVariable2) {
                        cVar.f(solverVariable2, solverVariableJ4, iC2, i27);
                        return;
                    }
                    return;
                }
                return;
            }
            c11 = 2;
            i21 = 8;
            c10 = 1;
        }
        if (i38 >= c11) {
        }
    }

    public final void e(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z10;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    e(type6, constraintWidget, type2, 0);
                    e(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    h(type5).a(constraintWidget.h(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    e(type7, constraintWidget, type2, 0);
                    e(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    h(type5).a(constraintWidget.h(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorH = h(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorH2 = h(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorH3 = h(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorH4 = h(type11);
            boolean z11 = true;
            if ((constraintAnchorH == null || !constraintAnchorH.f()) && (constraintAnchorH2 == null || !constraintAnchorH2.f())) {
                e(type8, constraintWidget, type8, 0);
                e(type9, constraintWidget, type9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((constraintAnchorH3 == null || !constraintAnchorH3.f()) && (constraintAnchorH4 == null || !constraintAnchorH4.f())) {
                e(type10, constraintWidget, type10, 0);
                e(type11, constraintWidget, type11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                h(type5).a(constraintWidget.h(type5), 0);
                return;
            }
            if (z10) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                h(type12).a(constraintWidget.h(type12), 0);
                return;
            } else {
                if (z11) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    h(type13).a(constraintWidget.h(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorH5 = h(type4);
            ConstraintAnchor constraintAnchorH6 = constraintWidget.h(type2);
            ConstraintAnchor constraintAnchorH7 = h(ConstraintAnchor.Type.RIGHT);
            constraintAnchorH5.a(constraintAnchorH6, 0);
            constraintAnchorH7.a(constraintAnchorH6, 0);
            h(type14).a(constraintAnchorH6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorH8 = constraintWidget.h(type2);
            h(type3).a(constraintAnchorH8, 0);
            h(ConstraintAnchor.Type.BOTTOM).a(constraintAnchorH8, 0);
            h(type15).a(constraintAnchorH8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            h(type16).a(constraintWidget.h(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            h(type17).a(constraintWidget.h(type17), 0);
            h(type14).a(constraintWidget.h(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            h(type18).a(constraintWidget.h(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            h(type19).a(constraintWidget.h(type19), 0);
            h(type15).a(constraintWidget.h(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorH9 = h(type);
        ConstraintAnchor constraintAnchorH10 = constraintWidget.h(type2);
        if (constraintAnchorH9.g(constraintAnchorH10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorH11 = h(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorH12 = h(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorH11 != null) {
                    constraintAnchorH11.h();
                }
                if (constraintAnchorH12 != null) {
                    constraintAnchorH12.h();
                }
                i10 = 0;
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorH13 = h(type20);
                if (constraintAnchorH13 != null) {
                    constraintAnchorH13.h();
                }
                ConstraintAnchor constraintAnchorH14 = h(type5);
                if (constraintAnchorH14.f14081d != constraintAnchorH10) {
                    constraintAnchorH14.h();
                }
                ConstraintAnchor constraintAnchorD = h(type).d();
                ConstraintAnchor constraintAnchorH15 = h(type15);
                if (constraintAnchorH15.f()) {
                    constraintAnchorD.h();
                    constraintAnchorH15.h();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorH16 = h(type5);
                if (constraintAnchorH16.f14081d != constraintAnchorH10) {
                    constraintAnchorH16.h();
                }
                ConstraintAnchor constraintAnchorD2 = h(type).d();
                ConstraintAnchor constraintAnchorH17 = h(type14);
                if (constraintAnchorH17.f()) {
                    constraintAnchorD2.h();
                    constraintAnchorH17.h();
                }
            }
            constraintAnchorH9.a(constraintAnchorH10, i10);
        }
    }

    public final void f(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        if (constraintAnchor.f14079b == this) {
            e(constraintAnchor.f14080c, constraintAnchor2.f14079b, constraintAnchor2.f14080c, i10);
        }
    }

    public final void g(androidx.constraintlayout.solver.c cVar) {
        cVar.j(this.f14140y);
        cVar.j(this.f14141z);
        cVar.j(this.f14086A);
        cVar.j(this.f14087B);
        if (this.f14103R > 0) {
            cVar.j(this.f14088C);
        }
    }

    public ConstraintAnchor h(ConstraintAnchor.Type type) {
        switch (a.f14142a[type.ordinal()]) {
            case 1:
                return this.f14140y;
            case 2:
                return this.f14141z;
            case 3:
                return this.f14086A;
            case 4:
                return this.f14087B;
            case 5:
                return this.f14088C;
            case 6:
                return this.f14091F;
            case 7:
                return this.f14089D;
            case 8:
                return this.f14090E;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final DimensionBehaviour i(int i10) {
        DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
        if (i10 == 0) {
            return dimensionBehaviourArr[0];
        }
        if (i10 == 1) {
            return dimensionBehaviourArr[1];
        }
        return null;
    }

    public final int j() {
        if (this.f14109X == 8) {
            return 0;
        }
        return this.f14098M;
    }

    public final ConstraintWidget k(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.f14087B).f14081d) != null && constraintAnchor2.f14081d == constraintAnchor) {
                return constraintAnchor2.f14079b;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f14086A;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f14081d;
        if (constraintAnchor4 == null || constraintAnchor4.f14081d != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f14079b;
    }

    public final ConstraintWidget l(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.f14141z).f14081d) != null && constraintAnchor2.f14081d == constraintAnchor) {
                return constraintAnchor2.f14079b;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f14140y;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f14081d;
        if (constraintAnchor4 == null || constraintAnchor4.f14081d != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f14079b;
    }

    public final int m() {
        if (this.f14109X == 8) {
            return 0;
        }
        return this.f14097L;
    }

    public final int n() {
        ConstraintWidget constraintWidget = this.f14096K;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f14101P : ((d) constraintWidget).f14223k0 + this.f14101P;
    }

    public final int o() {
        ConstraintWidget constraintWidget = this.f14096K;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f14102Q : ((d) constraintWidget).f14224l0 + this.f14102Q;
    }

    public final void p(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
        h(type).b(constraintWidget.h(type2), i10, i11, true);
    }

    public final boolean q(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i11 = i10 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f14092G;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f14081d;
        return (constraintAnchor4 == null || constraintAnchor4.f14081d == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i11 + 1]).f14081d) == null || constraintAnchor2.f14081d != constraintAnchor) ? false : true;
    }

    public final boolean r() {
        ConstraintAnchor constraintAnchor = this.f14140y;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
        if (constraintAnchor2 != null && constraintAnchor2.f14081d == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f14086A;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f14081d;
        return constraintAnchor4 != null && constraintAnchor4.f14081d == constraintAnchor3;
    }

    public final boolean s() {
        ConstraintAnchor constraintAnchor = this.f14141z;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
        if (constraintAnchor2 != null && constraintAnchor2.f14081d == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f14087B;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f14081d;
        return constraintAnchor4 != null && constraintAnchor4.f14081d == constraintAnchor3;
    }

    public void t() {
        this.f14140y.h();
        this.f14141z.h();
        this.f14086A.h();
        this.f14087B.h();
        this.f14088C.h();
        this.f14089D.h();
        this.f14090E.h();
        this.f14091F.h();
        this.f14096K = null;
        this.f14137v = 0.0f;
        this.f14097L = 0;
        this.f14098M = 0;
        this.f14099N = 0.0f;
        this.f14100O = -1;
        this.f14101P = 0;
        this.f14102Q = 0;
        this.f14103R = 0;
        this.f14104S = 0;
        this.f14105T = 0;
        this.f14106U = 0.5f;
        this.f14107V = 0.5f;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f14108W = null;
        this.f14109X = 0;
        this.f14111Z = 0;
        this.f14113a0 = 0;
        float[] fArr = this.f14115b0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f14123h = -1;
        this.f14124i = -1;
        int[] iArr = this.f14136u;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f14125j = 0;
        this.f14126k = 0;
        this.f14130o = 1.0f;
        this.f14133r = 1.0f;
        this.f14129n = Integer.MAX_VALUE;
        this.f14132q = Integer.MAX_VALUE;
        this.f14128m = 0;
        this.f14131p = 0;
        this.f14134s = -1;
        this.f14135t = 1.0f;
        boolean[] zArr = this.f14121f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.f14094I;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public String toString() {
        String strH = "";
        StringBuilder sbN = android.support.v4.media.session.c.n("");
        if (this.f14110Y != null) {
            strH = p246p8.a.h(this.f14110Y, " ", new StringBuilder("id: "));
        }
        sbN.append(strH);
        sbN.append("(");
        sbN.append(this.f14101P);
        sbN.append(", ");
        sbN.append(this.f14102Q);
        sbN.append(") - (");
        sbN.append(this.f14097L);
        sbN.append(" x ");
        return p183l7.h.g(sbN, this.f14098M, ")");
    }

    public final void u() {
        ConstraintWidget constraintWidget = this.f14096K;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            ((d) constraintWidget).getClass();
        }
        ArrayList<ConstraintAnchor> arrayList = this.f14093H;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).h();
        }
    }

    public void v(p143j0.a aVar) {
        this.f14140y.i();
        this.f14141z.i();
        this.f14086A.i();
        this.f14087B.i();
        this.f14088C.i();
        this.f14091F.i();
        this.f14089D.i();
        this.f14090E.i();
    }

    public final void w(int i10) {
        this.f14098M = i10;
        int i11 = this.f14105T;
        if (i10 < i11) {
            this.f14098M = i11;
        }
    }

    public final void x(DimensionBehaviour dimensionBehaviour) {
        this.f14095J[0] = dimensionBehaviour;
    }

    public final void y(DimensionBehaviour dimensionBehaviour) {
        this.f14095J[1] = dimensionBehaviour;
    }

    public final void z(int i10) {
        this.f14097L = i10;
        int i11 = this.f14104S;
        if (i10 < i11) {
            this.f14097L = i11;
        }
    }
}
