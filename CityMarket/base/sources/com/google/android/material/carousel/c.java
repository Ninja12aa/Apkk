package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: KeylineStateList.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f19776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f19777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<b> f19778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f19779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f19780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f19781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19782g;

    private c(@NonNull b bVar, List<b> list, List<b> list2) {
        this.f19776a = bVar;
        this.f19777b = Collections.unmodifiableList(list);
        this.f19778c = Collections.unmodifiableList(list2);
        float f10 = list.get(list.size() - 1).b().f19770a - bVar.b().f19770a;
        this.f19781f = f10;
        float f11 = bVar.d().f19770a - list2.get(list2.size() - 1).d().f19770a;
        this.f19782g = f11;
        this.f19779d = c(f10, list, true);
        this.f19780e = c(f11, list2, false);
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static com.google.android.material.carousel.c a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static float[] c(float f10, List<b> list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            b bVar = list.get(i11);
            b bVar2 = list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? bVar2.b().f19770a - bVar.b().f19770a : bVar.d().f19770a - bVar2.d().f19770a) / f10);
            i10++;
        }
        return fArr;
    }

    public static b d(b bVar, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(bVar.f19758b);
        arrayList.add(i11, (b.c) arrayList.remove(i10));
        b.C0225b c0225b = new b.C0225b(bVar.f19757a, f11);
        int i14 = 0;
        while (i14 < arrayList.size()) {
            b.c cVar = (b.c) arrayList.get(i14);
            float f12 = cVar.f19773d;
            c0225b.b((f12 / 2.0f) + f10, cVar.f19772c, f12, i14 >= i12 && i14 <= i13, cVar.f19774e, cVar.f19775f);
            f10 += cVar.f19773d;
            i14++;
        }
        return c0225b.d();
    }

    public final b b(float f10, float f11, float f12) {
        float fB;
        List<b> list;
        float[] fArr;
        float[] fArr2;
        float f13 = this.f19781f + f11;
        float f14 = f12 - this.f19782g;
        if (f10 < f13) {
            fB = p022b6.b.b(1.0f, 0.0f, f11, f13, f10);
            list = this.f19777b;
            fArr = this.f19779d;
        } else {
            if (f10 <= f14) {
                return this.f19776a;
            }
            fB = p022b6.b.b(0.0f, 1.0f, f14, f12, f10);
            list = this.f19778c;
            fArr = this.f19780e;
        }
        int size = list.size();
        float f15 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f16 = fArr[i10];
            if (fB <= f16) {
                fArr2 = new float[]{p022b6.b.b(0.0f, 1.0f, f15, f16, fB), i10 - 1, i10};
                return b.e(list.get((int) fArr2[1]), list.get((int) fArr2[2]), fArr2[0]);
            }
            i10++;
            f15 = f16;
        }
        fArr2 = new float[]{0.0f, 0.0f, 0.0f};
        return b.e(list.get((int) fArr2[1]), list.get((int) fArr2[2]), fArr2[0]);
    }
}
