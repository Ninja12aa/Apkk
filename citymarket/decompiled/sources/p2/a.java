package p2;

import android.content.Context;
import com.genexus.android.controls.grids.magazineviewer.d;
import com.genexus.android.controls.grids.magazineviewer.e;
import j5.v;
import j5.w;

/* loaded from: classes.dex */
public class a implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        v.a(new w("SDMagazineViewer", e.class));
        v.a(new w("SDPagedGrid", com.genexus.android.controls.grids.viewpager.a.class));
        w wVar = new w("SDHorizontalGrid", d.class);
        wVar.f29708e = true;
        v.a(wVar);
    }
}
