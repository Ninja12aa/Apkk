package org.imaginativeworld.whynotimagecarousel;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class CarouselLinearLayoutManager extends LinearLayoutManager {
    private boolean I;
    private float J;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void X0(RecyclerView.p pVar, RecyclerView.r rVar) {
        super.X0(pVar, rVar);
        w1(0, pVar, rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int w1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        int w12 = super.w1(i6, pVar, rVar);
        if (this.I) {
            try {
                int J = J();
                for (int i7 = 0; i7 < J; i7++) {
                    View I = I(i7);
                    if (I != null) {
                        h.e(I, "child");
                        float o02 = o0() / 2.0f;
                        float f6 = 0.75f * o02;
                        float min = ((((1.0f - this.J) - 1.0f) * (Math.min(f6, Math.abs(o02 - (I.getLeft() + ((I.getRight() - I.getLeft()) / 2.0f)))) - 0.0f)) / (f6 - 0.0f)) + 1.0f;
                        I.setScaleX(min);
                        I.setScaleY(min);
                    }
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
        return w12;
    }
}
