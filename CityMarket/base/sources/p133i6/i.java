package p133i6;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.citymarket.nuevaapp.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.b;
import p397z0.a;

/* JADX INFO: compiled from: MultiBrowseCarouselStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28740b = {1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28741c = {1, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28742a = 0;

    @Override // p133i6.g
    @NonNull
    public final b b(@NonNull CarouselLayoutManager carouselLayoutManager, @NonNull View view) {
        int[] iArr;
        int[] iArr2;
        float f10 = carouselLayoutManager.f15634o;
        if (carouselLayoutManager.L0()) {
            f10 = carouselLayoutManager.f15633n;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carouselLayoutManager.L0()) {
            f11 = ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float dimension = view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f12;
        float dimension2 = view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f12;
        float fMin = Math.min(measuredHeight + f12, f10);
        float fA = a.a((measuredHeight / 3.0f) + f12, view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f12, view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f12);
        float f13 = (fMin + fA) / 2.0f;
        int[] iArr3 = f28740b;
        boolean z10 = false;
        if (f10 < dimension * 2.0f) {
            iArr3 = new int[]{0};
        }
        int[] iArr4 = f28741c;
        if (carouselLayoutManager.f19737C == 1) {
            int length = iArr3.length;
            int[] iArr5 = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr5[i10] = iArr3[i10] * 2;
            }
            int[] iArr6 = new int[2];
            for (int i11 = 0; i11 < 2; i11++) {
                iArr6[i11] = iArr4[i11] * 2;
            }
            iArr2 = iArr6;
            iArr = iArr5;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MIN_VALUE;
        for (int i14 : iArr2) {
            if (i14 > i13) {
                i13 = i14;
            }
        }
        float f14 = f10 - (i13 * f13);
        for (int i15 : iArr) {
            if (i15 > i12) {
                i12 = i15;
            }
        }
        int iMax = (int) Math.max(1.0d, Math.floor((f14 - (i12 * dimension2)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i16 = (iCeil - iMax) + 1;
        int[] iArr7 = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr7[i17] = iCeil - i17;
        }
        a aVarA = a.a(f10, fA, dimension, dimension2, iArr, f13, iArr2, fMin, iArr7);
        int i18 = aVarA.f28729c + aVarA.f28730d;
        int i19 = aVarA.f28733g;
        this.f28742a = i18 + i19;
        int iZ = carouselLayoutManager.z();
        int i20 = aVarA.f28729c;
        int i21 = aVarA.f28730d;
        int i22 = ((i20 + i21) + i19) - iZ;
        if (i22 > 0 && (i20 > 0 || i21 > 1)) {
            z10 = true;
        }
        while (i22 > 0) {
            int i23 = aVarA.f28729c;
            if (i23 > 0) {
                aVarA.f28729c = i23 - 1;
            } else {
                int i24 = aVarA.f28730d;
                if (i24 > 1) {
                    aVarA.f28730d = i24 - 1;
                }
            }
            i22--;
        }
        if (z10) {
            aVarA = a.a(f10, fA, dimension, dimension2, new int[]{aVarA.f28729c}, f13, new int[]{aVarA.f28730d}, fMin, new int[]{i19});
        }
        Context context = view.getContext();
        if (carouselLayoutManager.f19737C != 1) {
            float fMin2 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f12, aVarA.f28732f);
            float f15 = fMin2 / 2.0f;
            float f16 = 0.0f - f15;
            float f17 = aVarA.f28732f;
            int i25 = aVarA.f28733g;
            float fB = com.google.android.material.carousel.a.b(i25, 0.0f, f17);
            float fC = com.google.android.material.carousel.a.c(0.0f, com.google.android.material.carousel.a.a(i25, fB, aVarA.f28732f), aVarA.f28732f, i25);
            float fB2 = com.google.android.material.carousel.a.b(aVarA.f28730d, fC, aVarA.f28731e);
            float fB3 = com.google.android.material.carousel.a.b(aVarA.f28729c, com.google.android.material.carousel.a.c(fC, fB2, aVarA.f28731e, aVarA.f28730d), aVarA.f28728b);
            float f18 = f15 + f10;
            float fA2 = g.a(fMin2, aVarA.f28732f, f12);
            float fA3 = g.a(aVarA.f28728b, aVarA.f28732f, f12);
            float fA4 = g.a(aVarA.f28731e, aVarA.f28732f, f12);
            b.C0225b c0225b = new b.C0225b(aVarA.f28732f, f10);
            c0225b.a(f16, fA2, fMin2, false, true);
            c0225b.c(fB, 0.0f, aVarA.f28732f, aVarA.f28733g, true);
            if (aVarA.f28730d > 0) {
                c0225b.a(fB2, fA4, aVarA.f28731e, false, false);
            }
            int i26 = aVarA.f28729c;
            if (i26 > 0) {
                c0225b.c(fB3, fA3, aVarA.f28728b, i26, false);
            }
            c0225b.a(f18, fA2, fMin2, false, true);
            return c0225b.d();
        }
        float fMin3 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f12, aVarA.f28732f);
        float f19 = fMin3 / 2.0f;
        float f20 = 0.0f - f19;
        float fB4 = com.google.android.material.carousel.a.b(aVarA.f28729c, 0.0f, aVarA.f28728b);
        float fC2 = com.google.android.material.carousel.a.c(0.0f, com.google.android.material.carousel.a.a((int) Math.floor(aVarA.f28729c / 2.0f), fB4, aVarA.f28728b), aVarA.f28728b, aVarA.f28729c);
        float fB5 = com.google.android.material.carousel.a.b(aVarA.f28730d, fC2, aVarA.f28731e);
        float fC3 = com.google.android.material.carousel.a.c(fC2, com.google.android.material.carousel.a.a((int) Math.floor(aVarA.f28730d / 2.0f), fB5, aVarA.f28731e), aVarA.f28731e, aVarA.f28730d);
        float f21 = aVarA.f28732f;
        int i27 = aVarA.f28733g;
        float fB6 = com.google.android.material.carousel.a.b(i27, fC3, f21);
        float fC4 = com.google.android.material.carousel.a.c(fC3, com.google.android.material.carousel.a.a(i27, fB6, aVarA.f28732f), aVarA.f28732f, i27);
        float fB7 = com.google.android.material.carousel.a.b(aVarA.f28730d, fC4, aVarA.f28731e);
        float fB8 = com.google.android.material.carousel.a.b(aVarA.f28729c, com.google.android.material.carousel.a.c(fC4, com.google.android.material.carousel.a.a((int) Math.ceil(aVarA.f28730d / 2.0f), fB7, aVarA.f28731e), aVarA.f28731e, aVarA.f28730d), aVarA.f28728b);
        float f22 = f19 + f10;
        float fA5 = g.a(fMin3, aVarA.f28732f, f12);
        float fA6 = g.a(aVarA.f28728b, aVarA.f28732f, f12);
        float fA7 = g.a(aVarA.f28731e, aVarA.f28732f, f12);
        b.C0225b c0225b2 = new b.C0225b(aVarA.f28732f, f10);
        c0225b2.a(f20, fA5, fMin3, false, true);
        int i28 = aVarA.f28729c;
        if (i28 > 0) {
            c0225b2.c(fB4, fA6, aVarA.f28728b, (int) Math.floor(i28 / 2.0f), false);
        }
        int i29 = aVarA.f28730d;
        if (i29 > 0) {
            c0225b2.c(fB5, fA7, aVarA.f28731e, (int) Math.floor(i29 / 2.0f), false);
        }
        c0225b2.c(fB6, 0.0f, aVarA.f28732f, aVarA.f28733g, true);
        int i30 = aVarA.f28730d;
        if (i30 > 0) {
            c0225b2.c(fB7, fA7, aVarA.f28731e, (int) Math.ceil(i30 / 2.0f), false);
        }
        int i31 = aVarA.f28729c;
        if (i31 > 0) {
            c0225b2.c(fB8, fA6, aVarA.f28728b, (int) Math.ceil(i31 / 2.0f), false);
        }
        c0225b2.a(f22, fA5, fMin3, false, true);
        return c0225b2.d();
    }

    @Override // p133i6.g
    public final boolean c(int i10, CarouselLayoutManager carouselLayoutManager) {
        return (i10 < this.f28742a && carouselLayoutManager.z() >= this.f28742a) || (i10 >= this.f28742a && carouselLayoutManager.z() < this.f28742a);
    }
}
