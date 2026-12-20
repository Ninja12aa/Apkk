package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: KeylineState.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c> f19758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19760d;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KeylineState.java */
    public static final class C0225b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f19761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f19762b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f19764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f19765e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f19763c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f19766f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f19767g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f19768h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f19769i = -1;

        public C0225b(float f10, float f11) {
            this.f19761a = f10;
            this.f19762b = f11;
        }

        @NonNull
        public final void a(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f19762b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            b(f10, f11, f12, z10, z11, fAbs);
        }

        @NonNull
        public final void b(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            if (f12 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.f19763c;
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f19769i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f19769i = arrayList.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13);
            float f14 = cVar.f19773d;
            if (z10) {
                if (this.f19764d == null) {
                    this.f19764d = cVar;
                    this.f19766f = arrayList.size();
                }
                if (this.f19767g != -1 && arrayList.size() - this.f19767g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f19764d.f19773d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f19765e = cVar;
                this.f19767g = arrayList.size();
            } else {
                if (this.f19764d == null && f14 < this.f19768h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f19765e != null && f14 > this.f19768h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f19768h = f14;
            arrayList.add(cVar);
        }

        @NonNull
        public final void c(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 <= 0 || f12 <= 0.0f) {
                return;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                a((i11 * f12) + f10, f11, f12, z10, false);
            }
        }

        @NonNull
        public final b d() {
            if (this.f19764d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList2 = this.f19763c;
                if (i10 >= arrayList2.size()) {
                    return new b(this.f19761a, arrayList, this.f19766f, this.f19767g);
                }
                c cVar = (c) arrayList2.get(i10);
                float f10 = this.f19764d.f19771b;
                float f11 = this.f19766f;
                float f12 = this.f19761a;
                arrayList.add(new c((i10 * f12) + (f10 - (f11 * f12)), cVar.f19771b, cVar.f19772c, cVar.f19773d, cVar.f19774e, cVar.f19775f));
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: KeylineState.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f19770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f19771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f19772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f19773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f19774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19775f;

        public c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f);
        }

        public c(float f10, float f11, float f12, float f13, boolean z10, float f14) {
            this.f19770a = f10;
            this.f19771b = f11;
            this.f19772c = f12;
            this.f19773d = f13;
            this.f19774e = z10;
            this.f19775f = f14;
        }
    }

    private b(float f10, List<c> list, int i10, int i11) {
        this.f19757a = f10;
        this.f19758b = Collections.unmodifiableList(list);
        this.f19759c = i10;
        this.f19760d = i11;
    }

    public static b e(b bVar, b bVar2, float f10) {
        if (bVar.f19757a != bVar2.f19757a) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> list = bVar.f19758b;
        int size = list.size();
        List<c> list2 = bVar2.f19758b;
        if (size != list2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            c cVar2 = list2.get(i10);
            arrayList.add(new c(p022b6.b.a(cVar.f19770a, cVar2.f19770a, f10), p022b6.b.a(cVar.f19771b, cVar2.f19771b, f10), p022b6.b.a(cVar.f19772c, cVar2.f19772c, f10), p022b6.b.a(cVar.f19773d, cVar2.f19773d, f10)));
        }
        return new b(bVar.f19757a, arrayList, p022b6.b.c(bVar.f19759c, bVar2.f19759c, f10), p022b6.b.c(bVar.f19760d, bVar2.f19760d, f10));
    }

    public final c a() {
        return this.f19758b.get(this.f19759c);
    }

    public final c b() {
        return this.f19758b.get(0);
    }

    public final c c() {
        return this.f19758b.get(this.f19760d);
    }

    public final c d() {
        List<c> list = this.f19758b;
        return list.get(list.size() - 1);
    }
}
