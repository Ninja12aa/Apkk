package androidx.appcompat.view.menu;

import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@RestrictTo
/* loaded from: classes.dex */
public interface MenuView {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public interface ItemView {
        boolean c();

        void d(g gVar, int i6);

        g getItemData();
    }

    void b(MenuBuilder menuBuilder);
}
