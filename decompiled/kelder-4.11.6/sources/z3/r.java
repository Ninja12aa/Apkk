package z3;

import X2.AbstractC0263i4;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.maps.android.ui.RotationLayout;
import e3.C1308c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import mx.kelder.R;
import x3.InterfaceC1882a;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
public class r implements InterfaceC1899a {
    private x3.d mClickListener;
    private final x3.j mClusterManager;
    private Set<? extends InterfaceC1882a> mClusters;
    private ShapeDrawable mColoredCircleBackground;
    private final float mDensity;
    private final F3.b mIconGenerator;
    private x3.e mInfoWindowClickListener;
    private x3.f mInfoWindowLongClickListener;
    private x3.g mItemClickListener;
    private x3.h mItemInfoWindowClickListener;
    private x3.i mItemInfoWindowLongClickListener;
    private final c3.o mMap;
    private float mZoom;
    private static final int[] BUCKETS = {10, 20, 50, 100, 200, 500, 1000};
    private static final TimeInterpolator ANIMATION_INTERP = new DecelerateInterpolator();
    private final Executor mExecutor = Executors.newSingleThreadExecutor();
    private Set<p> mMarkers = Collections.newSetFromMap(new ConcurrentHashMap());
    private SparseArray<C1308c> mIcons = new SparseArray<>();
    private o mMarkerCache = new o();
    private int mMinClusterSize = 4;
    private o mClusterMarkerCache = new o();
    private final q mViewModifier = new q(this);
    private boolean mAnimate = true;
    private long mAnimationDurationMs = 300;

    public r(Context context, c3.o oVar, x3.j jVar) {
        this.mMap = oVar;
        float f6 = context.getResources().getDisplayMetrics().density;
        this.mDensity = f6;
        F3.b bVar = new F3.b(context);
        this.mIconGenerator = bVar;
        F3.c cVar = new F3.c(context);
        cVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cVar.setId(R.id.amu_text);
        int i5 = (int) (12.0f * f6);
        cVar.setPadding(i5, i5, i5, i5);
        RotationLayout rotationLayout = bVar.f1637c;
        rotationLayout.removeAllViews();
        rotationLayout.addView(cVar);
        View findViewById = rotationLayout.findViewById(R.id.amu_text);
        TextView textView = findViewById instanceof TextView ? (TextView) findViewById : null;
        bVar.f1638d = textView;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_ClusterIcon_TextAppearance);
        }
        this.mColoredCircleBackground = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.mColoredCircleBackground});
        int i6 = (int) (f6 * 3.0f);
        layerDrawable.setLayerInset(1, i6, i6, i6, i6);
        bVar.b(layerDrawable);
        this.mClusterManager = jVar;
    }

    public static boolean a(r rVar, e3.o oVar) {
        x3.g gVar = rVar.mItemClickListener;
        return gVar != null && gVar.onClusterItemClick((InterfaceC1883b) rVar.mMarkerCache.f12758b.get(oVar));
    }

    public static void b(r rVar, e3.o oVar) {
        x3.h hVar = rVar.mItemInfoWindowClickListener;
        if (hVar != null) {
            hVar.onClusterItemInfoWindowClick((InterfaceC1883b) rVar.mMarkerCache.f12758b.get(oVar));
        }
    }

    public static boolean c(r rVar, e3.o oVar) {
        x3.d dVar = rVar.mClickListener;
        return dVar != null && dVar.onClusterClick((InterfaceC1882a) rVar.mClusterMarkerCache.f12758b.get(oVar));
    }

    public static D3.a q(r rVar, ArrayList arrayList, D3.a aVar) {
        rVar.getClass();
        D3.a aVar2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i5 = rVar.mClusterManager.f12601V.f12666T.f12662T.f12659T;
            double d4 = i5 * i5;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                D3.a aVar3 = (D3.a) it.next();
                double d6 = aVar3.f1210a - aVar.f1210a;
                double d7 = aVar3.f1211b - aVar.f1211b;
                double d8 = (d7 * d7) + (d6 * d6);
                if (d8 < d4) {
                    aVar2 = aVar3;
                    d4 = d8;
                }
            }
        }
        return aVar2;
    }

    public int getBucket(InterfaceC1882a interfaceC1882a) {
        int c6 = interfaceC1882a.c();
        int i5 = 0;
        if (c6 <= BUCKETS[0]) {
            return c6;
        }
        while (true) {
            int[] iArr = BUCKETS;
            if (i5 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i6 = i5 + 1;
            if (c6 < iArr[i6]) {
                return iArr[i5];
            }
            i5 = i6;
        }
    }

    public InterfaceC1882a getCluster(e3.o oVar) {
        return (InterfaceC1882a) this.mClusterMarkerCache.f12758b.get(oVar);
    }

    public InterfaceC1883b getClusterItem(e3.o oVar) {
        return (InterfaceC1883b) this.mMarkerCache.f12758b.get(oVar);
    }

    public String getClusterText(int i5) {
        if (i5 < BUCKETS[0]) {
            return String.valueOf(i5);
        }
        return i5 + "+";
    }

    public int getClusterTextAppearance(int i5) {
        return R.style.amu_ClusterIcon_TextAppearance;
    }

    public int getColor(int i5) {
        float min = 300.0f - Math.min(i5, 300.0f);
        return Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    public C1308c getDescriptorForCluster(InterfaceC1882a interfaceC1882a) {
        int bucket = getBucket(interfaceC1882a);
        C1308c c1308c = this.mIcons.get(bucket);
        if (c1308c != null) {
            return c1308c;
        }
        this.mColoredCircleBackground.getPaint().setColor(getColor(bucket));
        F3.b bVar = this.mIconGenerator;
        int clusterTextAppearance = getClusterTextAppearance(bucket);
        TextView textView = bVar.f1638d;
        if (textView != null) {
            textView.setTextAppearance(bVar.f1635a, clusterTextAppearance);
        }
        C1308c b2 = AbstractC0263i4.b(this.mIconGenerator.a(getClusterText(bucket)));
        this.mIcons.put(bucket, b2);
        return b2;
    }

    public e3.o getMarker(InterfaceC1883b interfaceC1883b) {
        return (e3.o) this.mMarkerCache.f12757a.get(interfaceC1883b);
    }

    public int getMinClusterSize() {
        return this.mMinClusterSize;
    }

    @Override // z3.InterfaceC1899a
    public void onAdd() {
        x3.j jVar = this.mClusterManager;
        A3.b bVar = jVar.f12599T;
        bVar.f36e = new l(this, 0);
        bVar.f34c = new l(this, 1);
        bVar.f35d = new l(this, 2);
        l lVar = new l(this, 3);
        A3.b bVar2 = jVar.f12600U;
        bVar2.f36e = lVar;
        bVar2.f34c = new l(this, 4);
        bVar2.f35d = new l(this, 2);
    }

    public void onBeforeClusterItemRendered(InterfaceC1883b interfaceC1883b, e3.p pVar) {
        if (interfaceC1883b.getTitle() != null && interfaceC1883b.getSnippet() != null) {
            pVar.f8679T = interfaceC1883b.getTitle();
            pVar.f8680U = interfaceC1883b.getSnippet();
        } else if (interfaceC1883b.getTitle() != null) {
            pVar.f8679T = interfaceC1883b.getTitle();
        } else if (interfaceC1883b.getSnippet() != null) {
            pVar.f8679T = interfaceC1883b.getSnippet();
        }
        if (interfaceC1883b.getZIndex() != null) {
            pVar.f8691f0 = interfaceC1883b.getZIndex().floatValue();
        }
    }

    public void onBeforeClusterRendered(InterfaceC1882a interfaceC1882a, e3.p pVar) {
        Float zIndex;
        pVar.i(getDescriptorForCluster(interfaceC1882a));
        ArrayList arrayList = new ArrayList(interfaceC1882a.b());
        if (arrayList.isEmpty() || (zIndex = ((InterfaceC1883b) arrayList.get(0)).getZIndex()) == null) {
            return;
        }
        pVar.s(zIndex.floatValue());
    }

    public void onClusterItemUpdated(InterfaceC1883b interfaceC1883b, e3.o oVar) {
        boolean z2 = true;
        boolean z6 = false;
        if (interfaceC1883b.getTitle() == null || interfaceC1883b.getSnippet() == null) {
            if (interfaceC1883b.getSnippet() != null && !interfaceC1883b.getSnippet().equals(oVar.d())) {
                oVar.i(interfaceC1883b.getSnippet());
            } else if (interfaceC1883b.getTitle() != null && !interfaceC1883b.getTitle().equals(oVar.d())) {
                oVar.i(interfaceC1883b.getTitle());
            }
            z6 = true;
        } else {
            if (!interfaceC1883b.getTitle().equals(oVar.d())) {
                oVar.i(interfaceC1883b.getTitle());
                z6 = true;
            }
            if (!interfaceC1883b.getSnippet().equals(oVar.c())) {
                oVar.h(interfaceC1883b.getSnippet());
                z6 = true;
            }
        }
        if (oVar.b().equals(interfaceC1883b.getPosition())) {
            z2 = z6;
        } else {
            oVar.g(interfaceC1883b.getPosition());
            if (interfaceC1883b.getZIndex() != null) {
                oVar.j(interfaceC1883b.getZIndex().floatValue());
            }
        }
        if (z2 && oVar.e()) {
            oVar.k();
        }
    }

    public void onClusterUpdated(InterfaceC1882a interfaceC1882a, e3.o oVar) {
        oVar.f(getDescriptorForCluster(interfaceC1882a));
    }

    @Override // z3.InterfaceC1899a
    public void onClustersChanged(Set<? extends InterfaceC1882a> set) {
        q qVar = this.mViewModifier;
        synchronized (qVar) {
            qVar.f12762b = new i(qVar.f12763c, set, 1);
        }
        qVar.sendEmptyMessage(0);
    }

    @Override // z3.InterfaceC1899a
    public void onRemove() {
        x3.j jVar = this.mClusterManager;
        A3.b bVar = jVar.f12599T;
        bVar.f36e = null;
        bVar.f34c = null;
        bVar.f35d = null;
        A3.b bVar2 = jVar.f12600U;
        bVar2.f36e = null;
        bVar2.f34c = null;
        bVar2.f35d = null;
    }

    public void setAnimation(boolean z2) {
        this.mAnimate = z2;
    }

    public void setAnimationDuration(long j) {
        this.mAnimationDurationMs = j;
    }

    public void setMinClusterSize(int i5) {
        this.mMinClusterSize = i5;
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterClickListener(x3.d dVar) {
        this.mClickListener = dVar;
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterItemClickListener(x3.g gVar) {
        this.mItemClickListener = gVar;
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterItemInfoWindowClickListener(x3.h hVar) {
        this.mItemInfoWindowClickListener = hVar;
    }

    public boolean shouldRender(Set<? extends InterfaceC1882a> set, Set<? extends InterfaceC1882a> set2) {
        return !set2.equals(set);
    }

    public boolean shouldRenderAsCluster(InterfaceC1882a interfaceC1882a) {
        return interfaceC1882a.c() >= this.mMinClusterSize;
    }

    public e3.o getMarker(InterfaceC1882a interfaceC1882a) {
        return (e3.o) this.mClusterMarkerCache.f12757a.get(interfaceC1882a);
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterInfoWindowClickListener(x3.e eVar) {
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterInfoWindowLongClickListener(x3.f fVar) {
    }

    @Override // z3.InterfaceC1899a
    public void setOnClusterItemInfoWindowLongClickListener(x3.i iVar) {
    }

    public void onClusterItemRendered(InterfaceC1883b interfaceC1883b, e3.o oVar) {
    }

    public void onClusterRendered(InterfaceC1882a interfaceC1882a, e3.o oVar) {
    }
}
