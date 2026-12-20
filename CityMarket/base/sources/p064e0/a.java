package p064e0;

import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: CardViewApi21Impl.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static c a(b bVar) {
        return (c) ((CardView.a) bVar).f14014a;
    }

    public final void b(b bVar, float f10) {
        c cVarA = a(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean preventCornerOverlap = CardView.this.getPreventCornerOverlap();
        if (f10 != cVarA.f26625e || cVarA.f26626f != useCompatPadding || cVarA.f26627g != preventCornerOverlap) {
            cVarA.f26625e = f10;
            cVarA.f26626f = useCompatPadding;
            cVarA.f26627g = preventCornerOverlap;
            cVarA.b(null);
            cVarA.invalidateSelf();
        }
        c(bVar);
    }

    public final void c(b bVar) {
        CardView.a aVar = (CardView.a) bVar;
        if (!CardView.this.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f10 = a(bVar).f26625e;
        float f11 = a(bVar).f26621a;
        CardView cardView = CardView.this;
        int iCeil = (int) Math.ceil(d.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(d.b(f10, f11, cardView.getPreventCornerOverlap()));
        aVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
