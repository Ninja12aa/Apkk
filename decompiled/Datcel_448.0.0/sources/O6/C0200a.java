package O6;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.util.TypedValue;
import android.view.MotionEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* renamed from: O6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0200a {

    /* renamed from: f, reason: collision with root package name */
    public static final Matrix f5065f = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f5066a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.l f5067b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5068c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f5069d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f5070e;

    public C0200a(io.flutter.embedding.engine.renderer.j jVar, boolean z8) {
        this.f5066a = jVar;
        if (A0.l.f48d == null) {
            A0.l.f48d = new A0.l(27);
        }
        this.f5067b = A0.l.f48d;
        this.f5068c = z8;
    }

    public static int b(int i9) {
        if (i9 == 0) {
            return 4;
        }
        if (i9 != 1) {
            if (i9 == 5) {
                return 4;
            }
            if (i9 != 6) {
                if (i9 == 2) {
                    return 5;
                }
                if (i9 != 7) {
                    if (i9 == 3) {
                        return 0;
                    }
                    if (i9 != 8) {
                        return -1;
                    }
                }
                return 3;
            }
        }
        return 6;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v7 int, still in use, count: 2, list:
          (r14v7 int) from 0x00a3: IF  (r14v7 int) == (-1 int)  -> B:3:0x000f A[HIDDEN] (LINE:164)
          (r14v7 int) from 0x00a9: PHI (r14v2 int) = (r14v1 int), (r14v7 int) binds: [B:90:0x00a7, B:25:0x00a3] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.visitRegion(TernaryMod.java:53)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        */
    public final void a(android.view.MotionEvent r29, int r30, int r31, int r32, android.graphics.Matrix r33, java.nio.ByteBuffer r34, android.content.Context r35) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O6.C0200a.a(android.view.MotionEvent, int, int, int, android.graphics.Matrix, java.nio.ByteBuffer, android.content.Context):void");
    }

    public final int c(Context context) {
        if (this.f5070e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.f5070e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f5070e;
    }

    public final void d(MotionEvent motionEvent, Matrix matrix) {
        int actionMasked = motionEvent.getActionMasked();
        int b9 = b(motionEvent.getActionMasked());
        char c3 = 5;
        boolean z8 = actionMasked == 0 || actionMasked == 5;
        boolean z9 = !z8 && (actionMasked == 1 || actionMasked == 6);
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType == 1) {
            c3 = 0;
        } else if (toolType == 2) {
            c3 = 2;
        } else if (toolType == 3) {
            c3 = 1;
        } else if (toolType == 4) {
            c3 = 3;
        }
        int i9 = (z9 && c3 == 0) ? 1 : 0;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect((pointerCount + i9) * 288);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z8) {
            a(motionEvent, motionEvent.getActionIndex(), b9, 0, matrix, allocateDirect, null);
        } else if (z9) {
            for (int i10 = 0; i10 < pointerCount; i10++) {
                if (i10 != motionEvent.getActionIndex() && motionEvent.getToolType(i10) == 1) {
                    a(motionEvent, i10, 5, 1, matrix, allocateDirect, null);
                }
            }
            a(motionEvent, motionEvent.getActionIndex(), b9, 0, matrix, allocateDirect, null);
            if (i9 != 0) {
                a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, allocateDirect, null);
            }
        } else {
            for (int i11 = 0; i11 < pointerCount; i11++) {
                a(motionEvent, i11, b9, (pointerCount << 8) | 2, matrix, allocateDirect, null);
            }
        }
        if (allocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.f5066a.f12694a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
    }
}
