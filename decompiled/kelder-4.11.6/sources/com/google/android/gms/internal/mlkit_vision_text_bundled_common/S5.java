package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class S5 implements X5 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1032b5 f7772a;

    /* renamed from: b, reason: collision with root package name */
    public final C1166s5 f7773b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7774c;

    public S5(C1166s5 c1166s5, AbstractC1032b5 abstractC1032b5) {
        C1166s5 c1166s52 = AbstractC1128n5.f7931a;
        this.f7773b = c1166s5;
        this.f7774c = abstractC1032b5 instanceof AbstractC1187v5;
        this.f7772a = abstractC1032b5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final boolean a(AbstractC1208y5 abstractC1208y5, AbstractC1208y5 abstractC1208y52) {
        if (!abstractC1208y5.zbc.equals(abstractC1208y52.zbc)) {
            return false;
        }
        if (this.f7774c) {
            return ((AbstractC1187v5) abstractC1208y5).zbb.equals(((AbstractC1187v5) abstractC1208y52).zbb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final int b(AbstractC1208y5 abstractC1208y5) {
        int hashCode = abstractC1208y5.zbc.hashCode();
        if (!this.f7774c) {
            return hashCode;
        }
        return ((AbstractC1187v5) abstractC1208y5).zbb.f7936a.hashCode() + (hashCode * 53);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final boolean c(Object obj) {
        return ((AbstractC1187v5) obj).zbb.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[EDGE_INSN: B:37:0x009c->B:38:0x009c BREAK  A[LOOP:1: B:23:0x005d->B:31:0x005d], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1064f5 r15) {
        /*
            r10 = this;
            r0 = 3
            r1 = r11
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.y5 r1 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5) r1
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.d6 r2 = r1.zbc
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.d6 r3 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1049d6.f7857f
            if (r2 != r3) goto L10
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.d6 r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1049d6.b()
            r1.zbc = r2
        L10:
            r7 = r2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.v5 r11 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1187v5) r11
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.o5 r1 = r11.zbb
            boolean r2 = r1.f7937b
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.o5 r1 = r1.clone()
            r11.zbb = r1
        L1f:
            r11 = 0
        L20:
            if (r13 >= r14) goto La5
            int r5 = X2.Y3.h(r12, r13, r15)
            int r3 = r15.f7872a
            r13 = 11
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.b5 r1 = r10.f7772a
            r2 = 2
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.m5 r4 = r15.f7875d
            if (r3 == r13) goto L59
            r13 = r3 & 7
            if (r13 != r2) goto L52
            int r13 = r3 >>> 3
            r4.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.l5 r2 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.l5
            r2.<init>(r1, r13)
            java.util.Map r13 = r4.f7919a
            java.lang.Object r13 = r13.get(r2)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.x5 r13 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1201x5) r13
            r4 = r12
            r6 = r14
            r8 = r15
            int r13 = X2.Y3.g(r3, r4, r5, r6, r7, r8)
            r12 = r4
        L4f:
            r14 = r6
            r15 = r8
            goto L20
        L52:
            r6 = r14
            r8 = r15
            int r13 = X2.Y3.n(r3, r12, r5, r6, r8)
            goto L20
        L59:
            r6 = r14
            r8 = r15
            r13 = 0
            r14 = r11
        L5d:
            if (r5 >= r6) goto L9b
            int r15 = X2.Y3.h(r12, r5, r8)
            int r3 = r8.f7872a
            int r5 = r3 >>> 3
            r9 = r3 & 7
            if (r5 == r2) goto L79
            if (r5 == r0) goto L6e
            goto L92
        L6e:
            if (r9 != r2) goto L92
            int r5 = X2.Y3.a(r12, r15, r8)
            java.lang.Object r14 = r8.f7874c
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.j5 r14 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5) r14
            goto L5d
        L79:
            if (r9 != 0) goto L92
            int r5 = X2.Y3.h(r12, r15, r8)
            int r13 = r8.f7872a
            r4.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.l5 r15 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.l5
            r15.<init>(r1, r13)
            java.util.Map r3 = r4.f7919a
            java.lang.Object r15 = r3.get(r15)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.x5 r15 = (com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1201x5) r15
            goto L5d
        L92:
            r5 = 12
            if (r3 == r5) goto L9c
            int r5 = X2.Y3.n(r3, r12, r15, r6, r8)
            goto L5d
        L9b:
            r15 = r5
        L9c:
            if (r14 == 0) goto La3
            int r13 = r13 << r0
            r13 = r13 | r2
            r7.c(r13, r14)
        La3:
            r13 = r15
            goto L4f
        La5:
            r6 = r14
            if (r13 != r6) goto La9
            return
        La9:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.H5 r11 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.H5
            java.lang.String r12 = "Failed to parse the message."
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.S5.d(java.lang.Object, byte[], int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.f5):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void e(Object obj, Object obj2) {
        Y5.p(obj, obj2);
        if (this.f7774c) {
            C1166s5 c1166s5 = AbstractC1128n5.f7931a;
            Y5.o(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void f(Object obj) {
        this.f7773b.getClass();
        C1049d6 c1049d6 = ((AbstractC1208y5) obj).zbc;
        if (c1049d6.f7862e) {
            c1049d6.f7862e = false;
        }
        C1166s5 c1166s5 = AbstractC1128n5.f7931a;
        ((AbstractC1187v5) obj).zbb.d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final int g(AbstractC1208y5 abstractC1208y5) {
        C1049d6 c1049d6 = abstractC1208y5.zbc;
        int i5 = c1049d6.f7861d;
        if (i5 == -1) {
            i5 = 0;
            for (int i6 = 0; i6 < c1049d6.f7858a; i6++) {
                int i7 = c1049d6.f7859b[i6] >>> 3;
                AbstractC1096j5 abstractC1096j5 = (AbstractC1096j5) c1049d6.f7860c[i6];
                int b2 = C1104k5.b(8);
                int b4 = C1104k5.b(i7) + C1104k5.b(16);
                int b6 = C1104k5.b(24);
                int c6 = abstractC1096j5.c();
                i5 += b2 + b2 + b4 + android.support.v4.media.session.a.t(c6, c6, b6);
            }
            c1049d6.f7861d = i5;
        }
        if (this.f7774c) {
            C1025a6 c1025a6 = ((AbstractC1187v5) abstractC1208y5).zbb.f7936a;
            if (c1025a6.f7798T > 0) {
                C1136o5.j(c1025a6.c(0));
                throw null;
            }
            Iterator it = c1025a6.a().iterator();
            if (it.hasNext()) {
                C1136o5.j((Map.Entry) it.next());
                throw null;
            }
        }
        return i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void h(Object obj, L5 l52) {
        Iterator c6 = ((AbstractC1187v5) obj).zbb.c();
        if (c6.hasNext()) {
            throw null;
        }
        C1049d6 c1049d6 = ((AbstractC1208y5) obj).zbc;
        for (int i5 = 0; i5 < c1049d6.f7858a; i5++) {
            int i6 = c1049d6.f7859b[i5] >>> 3;
            Object obj2 = c1049d6.f7860c[i5];
            l52.getClass();
            boolean z2 = obj2 instanceof AbstractC1096j5;
            C1104k5 c1104k5 = (C1104k5) l52.f7724a;
            if (z2) {
                c1104k5.p(11);
                c1104k5.o(2, i6);
                c1104k5.p(26);
                c1104k5.f((AbstractC1096j5) obj2);
                c1104k5.p(12);
            } else {
                c1104k5.p(11);
                c1104k5.o(2, i6);
                c1104k5.p(26);
                AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) ((AbstractC1032b5) obj2);
                c1104k5.p(abstractC1208y5.j());
                abstractC1208y5.h(c1104k5);
                c1104k5.p(12);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final Object i() {
        AbstractC1032b5 abstractC1032b5 = this.f7772a;
        return abstractC1032b5 instanceof AbstractC1208y5 ? (AbstractC1208y5) ((AbstractC1208y5) abstractC1032b5).i(4, null) : ((AbstractC1173t5) ((AbstractC1208y5) abstractC1032b5).i(5, null)).f();
    }
}
