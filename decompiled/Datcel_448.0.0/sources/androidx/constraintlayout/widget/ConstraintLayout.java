package androidx.constraintlayout.widget;

import A0.l;
import C.d;
import C.e;
import C.i;
import D.j;
import D.m;
import E.c;
import E.f;
import E.g;
import E.h;
import E.n;
import E.o;
import E.p;
import E.r;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import org.xmlpull.v1.XmlPullParserException;
import p2.b;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public final SparseArray f8768A;

    /* renamed from: B, reason: collision with root package name */
    public final f f8769B;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f8770a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f8771b;

    /* renamed from: c, reason: collision with root package name */
    public final e f8772c;

    /* renamed from: d, reason: collision with root package name */
    public int f8773d;

    /* renamed from: e, reason: collision with root package name */
    public int f8774e;

    /* renamed from: f, reason: collision with root package name */
    public int f8775f;

    /* renamed from: t, reason: collision with root package name */
    public int f8776t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8777u;

    /* renamed from: v, reason: collision with root package name */
    public int f8778v;

    /* renamed from: w, reason: collision with root package name */
    public n f8779w;

    /* renamed from: x, reason: collision with root package name */
    public l f8780x;

    /* renamed from: y, reason: collision with root package name */
    public int f8781y;

    /* renamed from: z, reason: collision with root package name */
    public HashMap f8782z;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8770a = new SparseArray();
        this.f8771b = new ArrayList(4);
        this.f8772c = new e();
        this.f8773d = 0;
        this.f8774e = 0;
        this.f8775f = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f8776t = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f8777u = true;
        this.f8778v = 263;
        this.f8779w = null;
        this.f8780x = null;
        this.f8781y = -1;
        this.f8782z = new HashMap();
        this.f8768A = new SparseArray();
        this.f8769B = new f(this);
        c(attributeSet, 0);
    }

    public static E.e a() {
        E.e eVar = new E.e(-2, -2);
        eVar.f1640a = -1;
        eVar.f1642b = -1;
        eVar.f1644c = -1.0f;
        eVar.f1646d = -1;
        eVar.f1647e = -1;
        eVar.f1649f = -1;
        eVar.f1651g = -1;
        eVar.f1653h = -1;
        eVar.f1655i = -1;
        eVar.f1657j = -1;
        eVar.f1659k = -1;
        eVar.l = -1;
        eVar.m = -1;
        eVar.f1661n = 0;
        eVar.f1662o = 0.0f;
        eVar.f1663p = -1;
        eVar.f1664q = -1;
        eVar.f1665r = -1;
        eVar.f1666s = -1;
        eVar.f1667t = -1;
        eVar.f1668u = -1;
        eVar.f1669v = -1;
        eVar.f1670w = -1;
        eVar.f1671x = -1;
        eVar.f1672y = -1;
        eVar.f1673z = 0.5f;
        eVar.f1615A = 0.5f;
        eVar.f1616B = null;
        eVar.f1617C = 1;
        eVar.f1618D = -1.0f;
        eVar.f1619E = -1.0f;
        eVar.f1620F = 0;
        eVar.f1621G = 0;
        eVar.f1622H = 0;
        eVar.f1623I = 0;
        eVar.f1624J = 0;
        eVar.f1625K = 0;
        eVar.f1626L = 0;
        eVar.f1627M = 0;
        eVar.f1628N = 1.0f;
        eVar.f1629O = 1.0f;
        eVar.P = -1;
        eVar.f1630Q = -1;
        eVar.f1631R = -1;
        eVar.f1632S = false;
        eVar.f1633T = false;
        eVar.f1634U = null;
        eVar.f1635V = true;
        eVar.f1636W = true;
        eVar.f1637X = false;
        eVar.f1638Y = false;
        eVar.f1639Z = false;
        eVar.f1641a0 = -1;
        eVar.f1643b0 = -1;
        eVar.f1645c0 = -1;
        eVar.d0 = -1;
        eVar.f1648e0 = -1;
        eVar.f1650f0 = -1;
        eVar.f1652g0 = 0.5f;
        eVar.f1660k0 = new d();
        return eVar;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public final d b(View view) {
        if (view == this) {
            return this.f8772c;
        }
        if (view == null) {
            return null;
        }
        return ((E.e) view.getLayoutParams()).f1660k0;
    }

    public final void c(AttributeSet attributeSet, int i9) {
        e eVar = this.f8772c;
        eVar.f505U = this;
        f fVar = this.f8769B;
        eVar.f540g0 = fVar;
        eVar.f539f0.f1211g = fVar;
        this.f8770a.put(getId(), this);
        this.f8779w = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f1780b, i9, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 9) {
                    this.f8773d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8773d);
                } else if (index == 10) {
                    this.f8774e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8774e);
                } else if (index == 7) {
                    this.f8775f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8775f);
                } else if (index == 8) {
                    this.f8776t = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8776t);
                } else if (index == 89) {
                    this.f8778v = obtainStyledAttributes.getInt(index, this.f8778v);
                } else if (index == 38) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            d(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f8780x = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        n nVar = new n();
                        this.f8779w = nVar;
                        nVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f8779w = null;
                    }
                    this.f8781y = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        int i11 = this.f8778v;
        eVar.f549p0 = i11;
        B.e.f192p = (i11 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof E.e;
    }

    public final void d(int i9) {
        char c3;
        Context context = getContext();
        l lVar = new l(6, false);
        lVar.f50b = new SparseArray();
        lVar.f51c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            g gVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    if (c3 != 0 && c3 != 1) {
                        if (c3 == 2) {
                            gVar = new g(context, xml);
                            ((SparseArray) lVar.f50b).put(gVar.f1682b, gVar);
                        } else if (c3 == 3) {
                            h hVar = new h(context, xml);
                            if (gVar != null) {
                                ((ArrayList) gVar.f1684d).add(hVar);
                            }
                        } else if (c3 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            lVar.X(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
        this.f8780x = lVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f8771b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((c) arrayList.get(i9)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i11 = (int) ((parseInt / 1080.0f) * width);
                        int i12 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f9 = i11;
                        float f10 = i12;
                        float f11 = i11 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f9, f10, f11, f10, paint);
                        float parseInt4 = i12 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f11, f10, f11, parseInt4, paint);
                        canvas.drawLine(f11, parseInt4, f9, parseInt4, paint);
                        canvas.drawLine(f9, parseInt4, f9, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f9, f10, f11, parseInt4, paint);
                        canvas.drawLine(f9, parseInt4, f11, f10, paint);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0331  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(e eVar, int i9, int i10, int i11) {
        int i12;
        int max;
        int i13;
        int max2;
        int i14;
        boolean z8;
        int i15;
        int i16;
        f fVar;
        int i17;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList;
        int i18;
        int i19;
        f fVar2;
        boolean z12;
        int i20;
        f fVar3;
        int i21;
        int i22;
        int i23;
        boolean z13;
        int i24;
        int i25;
        int i26;
        boolean z14;
        Iterator it;
        Iterator it2;
        boolean z15;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int max3 = Math.max(0, getPaddingTop());
        int max4 = Math.max(0, getPaddingBottom());
        int i27 = max3 + max4;
        int paddingWidth = getPaddingWidth();
        f fVar4 = this.f8769B;
        fVar4.f1674a = max3;
        fVar4.f1675b = max4;
        fVar4.f1676c = paddingWidth;
        fVar4.f1677d = i27;
        fVar4.f1678e = i10;
        fVar4.f1679f = i11;
        int max5 = Math.max(0, getPaddingStart());
        int max6 = Math.max(0, getPaddingEnd());
        int i28 = 1;
        if (max5 <= 0 && max6 <= 0) {
            max5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            max5 = max6;
        }
        int i29 = size - paddingWidth;
        int i30 = size2 - i27;
        int i31 = fVar4.f1677d;
        int i32 = fVar4.f1676c;
        int childCount = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i12 = 0;
                } else {
                    i12 = Math.min(this.f8775f - i32, i29);
                    i28 = 1;
                }
            } else if (childCount == 0) {
                max = Math.max(0, this.f8773d);
                i12 = max;
                i28 = 2;
            } else {
                i12 = 0;
                i28 = 2;
            }
        } else if (childCount == 0) {
            max = Math.max(0, this.f8773d);
            i12 = max;
            i28 = 2;
        } else {
            i12 = i29;
            i28 = 2;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                i13 = mode2 != 1073741824 ? 0 : Math.min(this.f8776t - i31, i30);
                i14 = 1;
            } else if (childCount == 0) {
                max2 = Math.max(0, this.f8774e);
                i13 = max2;
                i14 = 2;
            } else {
                i13 = 0;
                i14 = 2;
            }
        } else if (childCount == 0) {
            max2 = Math.max(0, this.f8774e);
            i13 = max2;
            i14 = 2;
        } else {
            i13 = i30;
            i14 = 2;
        }
        int l = eVar.l();
        D.e eVar2 = eVar.f539f0;
        int i33 = i12;
        if (i33 != l || i13 != eVar.i()) {
            eVar2.f1206b = true;
        }
        eVar.f499N = 0;
        eVar.f500O = 0;
        int i34 = this.f8775f - i32;
        int[] iArr = eVar.f532u;
        iArr[0] = i34;
        iArr[1] = this.f8776t - i31;
        eVar.f501Q = 0;
        eVar.f502R = 0;
        eVar.w(i28);
        eVar.y(i33);
        eVar.x(i14);
        eVar.v(i13);
        int i35 = this.f8773d - i32;
        if (i35 < 0) {
            eVar.f501Q = 0;
        } else {
            eVar.f501Q = i35;
        }
        int i36 = this.f8774e - i31;
        if (i36 < 0) {
            eVar.f502R = 0;
        } else {
            eVar.f502R = i36;
        }
        eVar.f543j0 = max5;
        eVar.f544k0 = max3;
        b bVar = eVar.f538e0;
        bVar.getClass();
        f fVar5 = eVar.f540g0;
        int size3 = eVar.d0.size();
        int l8 = eVar.l();
        int i37 = eVar.i();
        boolean z16 = (i9 & 128) == 128;
        boolean z17 = z16 || (i9 & 64) == 64;
        if (z17) {
            int i38 = 0;
            while (i38 < size3) {
                d dVar = (d) eVar.d0.get(i38);
                boolean z18 = z17;
                int[] iArr2 = dVar.f516c0;
                i15 = size3;
                boolean z19 = (iArr2[0] == 3) && (iArr2[1] == 3) && dVar.f497L > 0.0f;
                if ((dVar.q() && z19) || ((dVar.r() && z19) || (dVar instanceof C.g) || dVar.q() || dVar.r())) {
                    i16 = 1073741824;
                    z8 = false;
                    break;
                } else {
                    i38++;
                    z17 = z18;
                    size3 = i15;
                }
            }
        }
        z8 = z17;
        i15 = size3;
        i16 = 1073741824;
        if (z8 && ((mode == i16 && mode2 == i16) || z16)) {
            int min = Math.min(iArr[0], i29);
            int min2 = Math.min(iArr[1], i30);
            if (mode == 1073741824 && eVar.l() != min) {
                eVar.y(min);
                eVar.f539f0.f1205a = true;
            }
            if (mode2 == 1073741824 && eVar.i() != min2) {
                eVar.v(min2);
                eVar.f539f0.f1205a = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z20 = eVar2.f1205a;
                e eVar3 = (e) eVar2.f1207c;
                if (z20 || eVar2.f1206b) {
                    Iterator it3 = eVar3.d0.iterator();
                    while (it3.hasNext()) {
                        d dVar2 = (d) it3.next();
                        dVar2.f511a = false;
                        dVar2.f517d.n();
                        dVar2.f518e.m();
                    }
                    i23 = 0;
                    eVar3.f511a = false;
                    eVar3.f517d.n();
                    eVar3.f518e.m();
                    eVar2.f1206b = false;
                } else {
                    i23 = 0;
                }
                eVar2.b((e) eVar2.f1208d);
                eVar3.f499N = i23;
                eVar3.f500O = i23;
                int h9 = eVar3.h(i23);
                int h10 = eVar3.h(1);
                if (eVar2.f1205a) {
                    eVar2.c();
                }
                int m = eVar3.m();
                int n2 = eVar3.n();
                j jVar = eVar3.f517d;
                jVar.f1235h.d(m);
                D.l lVar = eVar3.f518e;
                lVar.f1235h.d(n2);
                eVar2.g();
                ArrayList arrayList2 = (ArrayList) eVar2.f1209e;
                D.g gVar = jVar.f1232e;
                D.g gVar2 = lVar.f1232e;
                fVar = fVar5;
                if (h9 == 2 || h10 == 2) {
                    if (z16) {
                        Iterator it4 = arrayList2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (!((m) it4.next()).k()) {
                                    z16 = false;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    if (z16 && h9 == 2) {
                        eVar3.w(1);
                        z13 = z16;
                        eVar3.y(eVar2.d(eVar3, 0));
                        gVar.d(eVar3.l());
                    } else {
                        z13 = z16;
                    }
                    if (z13 && h10 == 2) {
                        i24 = 1;
                        eVar3.x(1);
                        eVar3.v(eVar2.d(eVar3, 1));
                        gVar2.d(eVar3.i());
                        int[] iArr3 = eVar3.f516c0;
                        i25 = iArr3[0];
                        if (i25 != i24 || i25 == 4) {
                            int l9 = eVar3.l() + m;
                            jVar.f1236i.d(l9);
                            gVar.d(l9 - m);
                            eVar2.g();
                            i26 = iArr3[1];
                            if (i26 != 1 || i26 == 4) {
                                int i39 = eVar3.i() + n2;
                                lVar.f1236i.d(i39);
                                gVar2.d(i39 - n2);
                            }
                            eVar2.g();
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            m mVar = (m) it.next();
                            if (mVar.f1229b != eVar3 || mVar.f1234g) {
                                mVar.e();
                            }
                        }
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            m mVar2 = (m) it2.next();
                            if (z14 || mVar2.f1229b != eVar3) {
                                if (!mVar2.f1235h.f1222j || ((!mVar2.f1236i.f1222j && !(mVar2 instanceof D.h)) || (!mVar2.f1232e.f1222j && !(mVar2 instanceof D.c) && !(mVar2 instanceof D.h)))) {
                                    z15 = false;
                                    break;
                                }
                            }
                        }
                        z15 = true;
                        eVar3.w(h9);
                        eVar3.x(h10);
                        z9 = z15;
                        i22 = 1073741824;
                        i17 = 2;
                    }
                }
                i24 = 1;
                int[] iArr32 = eVar3.f516c0;
                i25 = iArr32[0];
                if (i25 != i24) {
                }
                int l92 = eVar3.l() + m;
                jVar.f1236i.d(l92);
                gVar.d(l92 - m);
                eVar2.g();
                i26 = iArr32[1];
                if (i26 != 1) {
                }
                int i392 = eVar3.i() + n2;
                lVar.f1236i.d(i392);
                gVar2.d(i392 - n2);
                eVar2.g();
                z14 = true;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                }
                z15 = true;
                eVar3.w(h9);
                eVar3.x(h10);
                z9 = z15;
                i22 = 1073741824;
                i17 = 2;
            } else {
                fVar = fVar5;
                boolean z21 = eVar2.f1205a;
                e eVar4 = (e) eVar2.f1207c;
                if (z21) {
                    Iterator it5 = eVar4.d0.iterator();
                    while (it5.hasNext()) {
                        d dVar3 = (d) it5.next();
                        dVar3.f511a = false;
                        j jVar2 = dVar3.f517d;
                        jVar2.f1232e.f1222j = false;
                        jVar2.f1234g = false;
                        jVar2.n();
                        D.l lVar2 = dVar3.f518e;
                        lVar2.f1232e.f1222j = false;
                        lVar2.f1234g = false;
                        lVar2.m();
                    }
                    i21 = 0;
                    eVar4.f511a = false;
                    j jVar3 = eVar4.f517d;
                    jVar3.f1232e.f1222j = false;
                    jVar3.f1234g = false;
                    jVar3.n();
                    D.l lVar3 = eVar4.f518e;
                    lVar3.f1232e.f1222j = false;
                    lVar3.f1234g = false;
                    lVar3.m();
                    eVar2.c();
                } else {
                    i21 = 0;
                }
                eVar2.b((e) eVar2.f1208d);
                eVar4.f499N = i21;
                eVar4.f500O = i21;
                eVar4.f517d.f1235h.d(i21);
                eVar4.f518e.f1235h.d(i21);
                i22 = 1073741824;
                if (mode == 1073741824) {
                    z9 = eVar.D(i21, z16);
                    i17 = 1;
                } else {
                    i17 = 0;
                    z9 = true;
                }
                if (mode2 == 1073741824) {
                    z9 &= eVar.D(1, z16);
                    i17++;
                }
            }
            if (z9) {
                eVar.z(mode == i22, mode2 == i22);
            }
        } else {
            fVar = fVar5;
            i17 = 0;
            z9 = false;
        }
        if (z9 && i17 == 2) {
            return;
        }
        if (i15 > 0) {
            int size4 = eVar.d0.size();
            f fVar6 = eVar.f540g0;
            for (int i40 = 0; i40 < size4; i40++) {
                d dVar4 = (d) eVar.d0.get(i40);
                if (!(dVar4 instanceof C.h) && (!dVar4.f517d.f1232e.f1222j || !dVar4.f518e.f1232e.f1222j)) {
                    int h11 = dVar4.h(0);
                    int h12 = dVar4.h(1);
                    if (h11 != 3 || dVar4.f523j == 1 || h12 != 3 || dVar4.f524k == 1) {
                        bVar.x(fVar6, dVar4, false);
                    }
                }
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) fVar6.f1680g;
            int childCount2 = constraintLayout.getChildCount();
            for (int i41 = 0; i41 < childCount2; i41++) {
                constraintLayout.getChildAt(i41);
            }
            ArrayList arrayList3 = constraintLayout.f8771b;
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i42 = 0; i42 < size5; i42++) {
                    ((c) arrayList3.get(i42)).getClass();
                }
            }
        }
        int i43 = eVar.f549p0;
        ArrayList arrayList4 = (ArrayList) bVar.f14912b;
        int size6 = arrayList4.size();
        if (i15 > 0) {
            bVar.D(eVar, l8, i37);
        }
        if (size6 > 0) {
            int[] iArr4 = eVar.f516c0;
            z10 = false;
            boolean z22 = iArr4[0] == 2;
            boolean z23 = iArr4[1] == 2;
            int l10 = eVar.l();
            e eVar5 = (e) bVar.f14914d;
            int max7 = Math.max(l10, eVar5.f501Q);
            int max8 = Math.max(eVar.i(), eVar5.f502R);
            int i44 = 0;
            boolean z24 = false;
            while (i44 < size6) {
                d dVar5 = (d) arrayList4.get(i44);
                if (dVar5 instanceof C.g) {
                    int l11 = dVar5.l();
                    int i45 = dVar5.i();
                    z12 = z23;
                    i20 = i44;
                    fVar3 = fVar;
                    boolean x8 = z24 | bVar.x(fVar3, dVar5, true);
                    int l12 = dVar5.l();
                    boolean z25 = x8;
                    int i46 = dVar5.i();
                    if (l12 != l11) {
                        dVar5.y(l12);
                        if (z22 && dVar5.m() + dVar5.f495J > max7) {
                            max7 = Math.max(max7, dVar5.g(4).c() + dVar5.m() + dVar5.f495J);
                        }
                        z25 = true;
                    }
                    if (i46 != i45) {
                        dVar5.v(i46);
                        if (z12 && dVar5.n() + dVar5.f496K > max8) {
                            max8 = Math.max(max8, dVar5.g(5).c() + dVar5.n() + dVar5.f496K);
                        }
                        z25 = true;
                    }
                    z24 = z25 | ((C.g) dVar5).f589l0;
                } else {
                    z12 = z23;
                    i20 = i44;
                    fVar3 = fVar;
                }
                fVar = fVar3;
                i44 = i20 + 1;
                z23 = z12;
            }
            boolean z26 = z23;
            int i47 = 0;
            while (true) {
                f fVar7 = fVar;
                if (i47 >= 2) {
                    break;
                }
                boolean z27 = z24;
                int i48 = 0;
                while (i48 < size6) {
                    d dVar6 = (d) arrayList4.get(i48);
                    if ((!(dVar6 instanceof i) || (dVar6 instanceof C.g)) && !(dVar6 instanceof C.h)) {
                        arrayList = arrayList4;
                        if (dVar6.f506V != 8 && ((!dVar6.f517d.f1232e.f1222j || !dVar6.f518e.f1232e.f1222j) && !(dVar6 instanceof C.g))) {
                            int l13 = dVar6.l();
                            int i49 = dVar6.i();
                            i18 = size6;
                            int i50 = dVar6.P;
                            i19 = i47;
                            z27 |= bVar.x(fVar7, dVar6, true);
                            int l14 = dVar6.l();
                            fVar2 = fVar7;
                            int i51 = dVar6.i();
                            if (l14 != l13) {
                                dVar6.y(l14);
                                if (z22 && dVar6.m() + dVar6.f495J > max7) {
                                    max7 = Math.max(max7, dVar6.g(4).c() + dVar6.m() + dVar6.f495J);
                                }
                                z27 = true;
                            }
                            if (i51 != i49) {
                                dVar6.v(i51);
                                if (z26 && dVar6.n() + dVar6.f496K > max8) {
                                    max8 = Math.max(max8, dVar6.g(5).c() + dVar6.n() + dVar6.f496K);
                                }
                                z27 = true;
                            }
                            if (dVar6.f534w && i50 != dVar6.P) {
                                z27 = true;
                            }
                            i48++;
                            arrayList4 = arrayList;
                            size6 = i18;
                            i47 = i19;
                            fVar7 = fVar2;
                        }
                    } else {
                        arrayList = arrayList4;
                    }
                    i18 = size6;
                    i19 = i47;
                    fVar2 = fVar7;
                    i48++;
                    arrayList4 = arrayList;
                    size6 = i18;
                    i47 = i19;
                    fVar7 = fVar2;
                }
                ArrayList arrayList5 = arrayList4;
                int i52 = size6;
                int i53 = i47;
                fVar = fVar7;
                if (z27) {
                    bVar.D(eVar, l8, i37);
                    z24 = false;
                } else {
                    z24 = z27;
                }
                i47 = i53 + 1;
                arrayList4 = arrayList5;
                size6 = i52;
            }
            if (z24) {
                bVar.D(eVar, l8, i37);
                if (eVar.l() < max7) {
                    eVar.y(max7);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (eVar.i() < max8) {
                    eVar.v(max8);
                    z11 = true;
                }
                if (z11) {
                    bVar.D(eVar, l8, i37);
                }
            }
        } else {
            z10 = false;
        }
        eVar.f549p0 = i43;
        B.e.f192p = (i43 & 256) == 256 ? true : z10;
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f8777u = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        int i9;
        Context context = getContext();
        E.e eVar = new E.e(context, attributeSet);
        eVar.f1640a = -1;
        eVar.f1642b = -1;
        eVar.f1644c = -1.0f;
        eVar.f1646d = -1;
        eVar.f1647e = -1;
        eVar.f1649f = -1;
        eVar.f1651g = -1;
        eVar.f1653h = -1;
        eVar.f1655i = -1;
        eVar.f1657j = -1;
        eVar.f1659k = -1;
        eVar.l = -1;
        eVar.m = -1;
        eVar.f1661n = 0;
        eVar.f1662o = 0.0f;
        eVar.f1663p = -1;
        eVar.f1664q = -1;
        eVar.f1665r = -1;
        eVar.f1666s = -1;
        eVar.f1667t = -1;
        eVar.f1668u = -1;
        eVar.f1669v = -1;
        eVar.f1670w = -1;
        eVar.f1671x = -1;
        eVar.f1672y = -1;
        eVar.f1673z = 0.5f;
        eVar.f1615A = 0.5f;
        eVar.f1616B = null;
        eVar.f1617C = 1;
        eVar.f1618D = -1.0f;
        eVar.f1619E = -1.0f;
        eVar.f1620F = 0;
        eVar.f1621G = 0;
        eVar.f1622H = 0;
        eVar.f1623I = 0;
        eVar.f1624J = 0;
        eVar.f1625K = 0;
        eVar.f1626L = 0;
        eVar.f1627M = 0;
        eVar.f1628N = 1.0f;
        eVar.f1629O = 1.0f;
        eVar.P = -1;
        eVar.f1630Q = -1;
        eVar.f1631R = -1;
        eVar.f1632S = false;
        eVar.f1633T = false;
        eVar.f1634U = null;
        eVar.f1635V = true;
        eVar.f1636W = true;
        eVar.f1637X = false;
        eVar.f1638Y = false;
        eVar.f1639Z = false;
        eVar.f1641a0 = -1;
        eVar.f1643b0 = -1;
        eVar.f1645c0 = -1;
        eVar.d0 = -1;
        eVar.f1648e0 = -1;
        eVar.f1650f0 = -1;
        eVar.f1652g0 = 0.5f;
        eVar.f1660k0 = new d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f1780b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            int i11 = E.d.f1614a.get(index);
            switch (i11) {
                case 1:
                    eVar.f1631R = obtainStyledAttributes.getInt(index, eVar.f1631R);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, eVar.m);
                    eVar.m = resourceId;
                    if (resourceId == -1) {
                        eVar.m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    eVar.f1661n = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1661n);
                    break;
                case 4:
                    float f9 = obtainStyledAttributes.getFloat(index, eVar.f1662o) % 360.0f;
                    eVar.f1662o = f9;
                    if (f9 < 0.0f) {
                        eVar.f1662o = (360.0f - f9) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    eVar.f1640a = obtainStyledAttributes.getDimensionPixelOffset(index, eVar.f1640a);
                    break;
                case 6:
                    eVar.f1642b = obtainStyledAttributes.getDimensionPixelOffset(index, eVar.f1642b);
                    break;
                case 7:
                    eVar.f1644c = obtainStyledAttributes.getFloat(index, eVar.f1644c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, eVar.f1646d);
                    eVar.f1646d = resourceId2;
                    if (resourceId2 == -1) {
                        eVar.f1646d = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, eVar.f1647e);
                    eVar.f1647e = resourceId3;
                    if (resourceId3 == -1) {
                        eVar.f1647e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, eVar.f1649f);
                    eVar.f1649f = resourceId4;
                    if (resourceId4 == -1) {
                        eVar.f1649f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, eVar.f1651g);
                    eVar.f1651g = resourceId5;
                    if (resourceId5 == -1) {
                        eVar.f1651g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, eVar.f1653h);
                    eVar.f1653h = resourceId6;
                    if (resourceId6 == -1) {
                        eVar.f1653h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, eVar.f1655i);
                    eVar.f1655i = resourceId7;
                    if (resourceId7 == -1) {
                        eVar.f1655i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, eVar.f1657j);
                    eVar.f1657j = resourceId8;
                    if (resourceId8 == -1) {
                        eVar.f1657j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, eVar.f1659k);
                    eVar.f1659k = resourceId9;
                    if (resourceId9 == -1) {
                        eVar.f1659k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, eVar.l);
                    eVar.l = resourceId10;
                    if (resourceId10 == -1) {
                        eVar.l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, eVar.f1663p);
                    eVar.f1663p = resourceId11;
                    if (resourceId11 == -1) {
                        eVar.f1663p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, eVar.f1664q);
                    eVar.f1664q = resourceId12;
                    if (resourceId12 == -1) {
                        eVar.f1664q = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, eVar.f1665r);
                    eVar.f1665r = resourceId13;
                    if (resourceId13 == -1) {
                        eVar.f1665r = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, eVar.f1666s);
                    eVar.f1666s = resourceId14;
                    if (resourceId14 == -1) {
                        eVar.f1666s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    eVar.f1667t = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1667t);
                    break;
                case 22:
                    eVar.f1668u = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1668u);
                    break;
                case 23:
                    eVar.f1669v = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1669v);
                    break;
                case 24:
                    eVar.f1670w = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1670w);
                    break;
                case 25:
                    eVar.f1671x = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1671x);
                    break;
                case 26:
                    eVar.f1672y = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1672y);
                    break;
                case 27:
                    eVar.f1632S = obtainStyledAttributes.getBoolean(index, eVar.f1632S);
                    break;
                case 28:
                    eVar.f1633T = obtainStyledAttributes.getBoolean(index, eVar.f1633T);
                    break;
                case 29:
                    eVar.f1673z = obtainStyledAttributes.getFloat(index, eVar.f1673z);
                    break;
                case 30:
                    eVar.f1615A = obtainStyledAttributes.getFloat(index, eVar.f1615A);
                    break;
                case 31:
                    int i12 = obtainStyledAttributes.getInt(index, 0);
                    eVar.f1622H = i12;
                    if (i12 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i13 = obtainStyledAttributes.getInt(index, 0);
                    eVar.f1623I = i13;
                    if (i13 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        eVar.f1624J = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1624J);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, eVar.f1624J) == -2) {
                            eVar.f1624J = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        eVar.f1626L = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1626L);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, eVar.f1626L) == -2) {
                            eVar.f1626L = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    eVar.f1628N = Math.max(0.0f, obtainStyledAttributes.getFloat(index, eVar.f1628N));
                    eVar.f1622H = 2;
                    break;
                case 36:
                    try {
                        eVar.f1625K = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1625K);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, eVar.f1625K) == -2) {
                            eVar.f1625K = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        eVar.f1627M = obtainStyledAttributes.getDimensionPixelSize(index, eVar.f1627M);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, eVar.f1627M) == -2) {
                            eVar.f1627M = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    eVar.f1629O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, eVar.f1629O));
                    eVar.f1623I = 2;
                    break;
                default:
                    switch (i11) {
                        case 44:
                            String string = obtainStyledAttributes.getString(index);
                            eVar.f1616B = string;
                            eVar.f1617C = -1;
                            if (string != null) {
                                int length = string.length();
                                int indexOf = eVar.f1616B.indexOf(44);
                                if (indexOf <= 0 || indexOf >= length - 1) {
                                    i9 = 0;
                                } else {
                                    String substring = eVar.f1616B.substring(0, indexOf);
                                    if (substring.equalsIgnoreCase("W")) {
                                        eVar.f1617C = 0;
                                    } else if (substring.equalsIgnoreCase("H")) {
                                        eVar.f1617C = 1;
                                    }
                                    i9 = indexOf + 1;
                                }
                                int indexOf2 = eVar.f1616B.indexOf(58);
                                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                    String substring2 = eVar.f1616B.substring(i9);
                                    if (substring2.length() > 0) {
                                        Float.parseFloat(substring2);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    String substring3 = eVar.f1616B.substring(i9, indexOf2);
                                    String substring4 = eVar.f1616B.substring(indexOf2 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat = Float.parseFloat(substring3);
                                            float parseFloat2 = Float.parseFloat(substring4);
                                            if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                if (eVar.f1617C == 1) {
                                                    Math.abs(parseFloat2 / parseFloat);
                                                    break;
                                                } else {
                                                    Math.abs(parseFloat / parseFloat2);
                                                    break;
                                                }
                                            }
                                        } catch (NumberFormatException unused5) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                            break;
                        case 45:
                            eVar.f1618D = obtainStyledAttributes.getFloat(index, eVar.f1618D);
                            break;
                        case 46:
                            eVar.f1619E = obtainStyledAttributes.getFloat(index, eVar.f1619E);
                            break;
                        case 47:
                            eVar.f1620F = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            eVar.f1621G = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            eVar.P = obtainStyledAttributes.getDimensionPixelOffset(index, eVar.P);
                            break;
                        case 50:
                            eVar.f1630Q = obtainStyledAttributes.getDimensionPixelOffset(index, eVar.f1630Q);
                            break;
                        case 51:
                            eVar.f1634U = obtainStyledAttributes.getString(index);
                            break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
        eVar.a();
        return eVar;
    }

    public int getMaxHeight() {
        return this.f8776t;
    }

    public int getMaxWidth() {
        return this.f8775f;
    }

    public int getMinHeight() {
        return this.f8774e;
    }

    public int getMinWidth() {
        return this.f8773d;
    }

    public int getOptimizationLevel() {
        return this.f8772c.f549p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            E.e eVar = (E.e) childAt.getLayoutParams();
            d dVar = eVar.f1660k0;
            if (childAt.getVisibility() != 8 || eVar.f1638Y || eVar.f1639Z || isInEditMode) {
                int m = dVar.m();
                int n2 = dVar.n();
                childAt.layout(m, n2, dVar.l() + m, dVar.i() + n2);
            }
        }
        ArrayList arrayList = this.f8771b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                ((c) arrayList.get(i14)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:269:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0322  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i9, int i10) {
        boolean z8;
        boolean z9;
        int i11;
        int i12;
        boolean z10;
        d dVar;
        int i13;
        d dVar2;
        int i14;
        int i15;
        d dVar3;
        int i16;
        int i17;
        int i18;
        int i19;
        d dVar4;
        int i20;
        d dVar5;
        d dVar6;
        int i21;
        float f9;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        float parseFloat;
        int i27;
        d dVar7;
        char c3;
        boolean z11;
        boolean z12;
        boolean z13;
        String resourceName;
        int id;
        d dVar8;
        int i28 = 0;
        boolean z14 = true;
        boolean z15 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        e eVar = this.f8772c;
        eVar.f541h0 = z15;
        if (this.f8777u) {
            this.f8777u = false;
            int childCount = getChildCount();
            int i29 = 0;
            while (true) {
                if (i29 >= childCount) {
                    z8 = false;
                    break;
                } else {
                    if (getChildAt(i29).isLayoutRequested()) {
                        z8 = true;
                        break;
                    }
                    i29++;
                }
            }
            if (z8) {
                boolean isInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i30 = 0; i30 < childCount2; i30++) {
                    d b9 = b(getChildAt(i30));
                    if (b9 != null) {
                        b9.s();
                    }
                }
                SparseArray sparseArray = this.f8770a;
                if (isInEditMode) {
                    int i31 = 0;
                    while (i31 < childCount2) {
                        View childAt = getChildAt(i31);
                        try {
                            resourceName = getResources().getResourceName(childAt.getId());
                            Integer valueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                z13 = z14;
                                try {
                                    if (this.f8782z == null) {
                                        this.f8782z = new HashMap();
                                    }
                                    int indexOf = resourceName.indexOf("/");
                                    this.f8782z.put(indexOf != -1 ? resourceName.substring(indexOf + 1) : resourceName, valueOf);
                                } catch (Resources.NotFoundException unused) {
                                }
                            } else {
                                z13 = z14;
                            }
                            int indexOf2 = resourceName.indexOf(47);
                            if (indexOf2 != -1) {
                                resourceName = resourceName.substring(indexOf2 + 1);
                            }
                            id = childAt.getId();
                        } catch (Resources.NotFoundException unused2) {
                            z13 = z14;
                        }
                        if (id != 0) {
                            View view = (View) sparseArray.get(id);
                            if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                                onViewAdded(view);
                            }
                            if (view != this) {
                                dVar8 = view == null ? null : ((E.e) view.getLayoutParams()).f1660k0;
                                dVar8.f507W = resourceName;
                                i31++;
                                z14 = z13;
                            }
                        }
                        dVar8 = eVar;
                        dVar8.f507W = resourceName;
                        i31++;
                        z14 = z13;
                    }
                }
                boolean z16 = z14;
                if (this.f8781y != -1) {
                    for (int i32 = 0; i32 < childCount2; i32++) {
                        getChildAt(i32).getId();
                    }
                }
                n nVar = this.f8779w;
                if (nVar != null) {
                    nVar.a(this);
                }
                eVar.d0.clear();
                ArrayList arrayList = this.f8771b;
                int size = arrayList.size();
                if (size > 0) {
                    int i33 = 0;
                    while (i33 < size) {
                        c cVar = (c) arrayList.get(i33);
                        if (cVar.isInEditMode()) {
                            cVar.setIds(cVar.f1612e);
                        }
                        i iVar = cVar.f1611d;
                        if (iVar == null) {
                            z11 = z8;
                        } else {
                            iVar.f608e0 = i28;
                            Arrays.fill(iVar.d0, (Object) null);
                            int i34 = i28;
                            while (i34 < cVar.f1609b) {
                                int i35 = cVar.f1608a[i34];
                                View view2 = (View) this.f8770a.get(i35);
                                if (view2 == null) {
                                    Integer valueOf2 = Integer.valueOf(i35);
                                    HashMap hashMap = cVar.f1613f;
                                    String str = (String) hashMap.get(valueOf2);
                                    z12 = z8;
                                    int d4 = cVar.d(this, str);
                                    if (d4 != 0) {
                                        cVar.f1608a[i34] = d4;
                                        hashMap.put(Integer.valueOf(d4), str);
                                        view2 = (View) this.f8770a.get(d4);
                                    }
                                } else {
                                    z12 = z8;
                                }
                                if (view2 != null) {
                                    i iVar2 = cVar.f1611d;
                                    d b10 = b(view2);
                                    iVar2.getClass();
                                    if (b10 != iVar2 && b10 != null) {
                                        int i36 = iVar2.f608e0 + 1;
                                        d[] dVarArr = iVar2.d0;
                                        if (i36 > dVarArr.length) {
                                            iVar2.d0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                        }
                                        d[] dVarArr2 = iVar2.d0;
                                        int i37 = iVar2.f608e0;
                                        dVarArr2[i37] = b10;
                                        iVar2.f608e0 = i37 + 1;
                                    }
                                }
                                i34++;
                                z8 = z12;
                            }
                            z11 = z8;
                            cVar.f1611d.B();
                        }
                        i33++;
                        z8 = z11;
                        i28 = 0;
                    }
                }
                z9 = z8;
                int i38 = 2;
                for (int i39 = 0; i39 < childCount2; i39++) {
                    getChildAt(i39);
                }
                SparseArray sparseArray2 = this.f8768A;
                sparseArray2.clear();
                sparseArray2.put(0, eVar);
                sparseArray2.put(getId(), eVar);
                for (int i40 = 0; i40 < childCount2; i40++) {
                    View childAt2 = getChildAt(i40);
                    sparseArray2.put(childAt2.getId(), b(childAt2));
                }
                int i41 = 0;
                while (i41 < childCount2) {
                    View childAt3 = getChildAt(i41);
                    d b11 = b(childAt3);
                    if (b11 != null) {
                        E.e eVar2 = (E.e) childAt3.getLayoutParams();
                        eVar.d0.add(b11);
                        d dVar9 = b11.f494I;
                        if (dVar9 != null) {
                            ((e) dVar9).d0.remove(b11);
                            b11.f494I = null;
                        }
                        b11.f494I = eVar;
                        eVar2.a();
                        b11.f506V = childAt3.getVisibility();
                        b11.f505U = childAt3;
                        if (childAt3 instanceof c) {
                            ((c) childAt3).f(b11, eVar.f541h0);
                        }
                        if (eVar2.f1638Y) {
                            C.h hVar = (C.h) b11;
                            int i42 = eVar2.f1654h0;
                            int i43 = eVar2.f1656i0;
                            float f10 = eVar2.f1658j0;
                            if (f10 == -1.0f) {
                                c3 = 65535;
                                if (i42 != -1) {
                                    if (i42 > -1) {
                                        hVar.d0 = -1.0f;
                                        hVar.f604e0 = i42;
                                        hVar.f605f0 = -1;
                                    }
                                } else if (i43 != -1 && i43 > -1) {
                                    hVar.d0 = -1.0f;
                                    hVar.f604e0 = -1;
                                    hVar.f605f0 = i43;
                                }
                                i12 = i41;
                                z10 = isInEditMode;
                                i24 = i38;
                            } else if (f10 > -1.0f) {
                                hVar.d0 = f10;
                                c3 = 65535;
                                hVar.f604e0 = -1;
                                hVar.f605f0 = -1;
                                i12 = i41;
                                z10 = isInEditMode;
                                i24 = i38;
                            }
                        } else {
                            int i44 = eVar2.f1641a0;
                            int i45 = eVar2.f1643b0;
                            int i46 = eVar2.f1645c0;
                            int i47 = eVar2.d0;
                            int i48 = eVar2.f1648e0;
                            i12 = i41;
                            int i49 = eVar2.f1650f0;
                            float f11 = eVar2.f1652g0;
                            int i50 = eVar2.m;
                            z10 = isInEditMode;
                            if (i50 != -1) {
                                d dVar10 = (d) sparseArray2.get(i50);
                                if (dVar10 != null) {
                                    float f12 = eVar2.f1662o;
                                    b11.o(7, 7, eVar2.f1661n, 0, dVar10);
                                    dVar7 = b11;
                                    dVar7.f533v = f12;
                                } else {
                                    dVar7 = b11;
                                }
                                dVar6 = dVar7;
                            } else {
                                if (i44 != -1) {
                                    d dVar11 = (d) sparseArray2.get(i44);
                                    if (dVar11 != null) {
                                        dVar = b11;
                                        i13 = 2;
                                        dVar.o(2, 2, ((ViewGroup.MarginLayoutParams) eVar2).leftMargin, i48, dVar11);
                                    } else {
                                        dVar = b11;
                                        i13 = 2;
                                    }
                                } else {
                                    dVar = b11;
                                    i13 = 2;
                                    if (i45 != -1 && (dVar2 = (d) sparseArray2.get(i45)) != null) {
                                        dVar.o(2, 4, ((ViewGroup.MarginLayoutParams) eVar2).leftMargin, i48, dVar2);
                                        i14 = 2;
                                        i15 = 4;
                                        if (i46 == -1) {
                                            d dVar12 = (d) sparseArray2.get(i46);
                                            if (dVar12 != null) {
                                                dVar.o(i15, i14, ((ViewGroup.MarginLayoutParams) eVar2).rightMargin, i49, dVar12);
                                            }
                                        } else if (i47 != -1 && (dVar3 = (d) sparseArray2.get(i47)) != null) {
                                            dVar.o(i15, i15, ((ViewGroup.MarginLayoutParams) eVar2).rightMargin, i49, dVar3);
                                        }
                                        i16 = eVar2.f1653h;
                                        if (i16 == -1) {
                                            d dVar13 = (d) sparseArray2.get(i16);
                                            if (dVar13 != null) {
                                                i22 = 3;
                                                dVar.o(3, 3, ((ViewGroup.MarginLayoutParams) eVar2).topMargin, eVar2.f1668u, dVar13);
                                            } else {
                                                i22 = 3;
                                            }
                                            i18 = i22;
                                            i19 = 5;
                                            i17 = -1;
                                        } else {
                                            int i51 = eVar2.f1655i;
                                            i17 = -1;
                                            if (i51 == -1 || (dVar4 = (d) sparseArray2.get(i51)) == null) {
                                                i18 = 3;
                                                i19 = 5;
                                            } else {
                                                dVar.o(3, 5, ((ViewGroup.MarginLayoutParams) eVar2).topMargin, eVar2.f1668u, dVar4);
                                                i18 = 3;
                                                i19 = 5;
                                            }
                                        }
                                        i20 = eVar2.f1657j;
                                        if (i20 == i17) {
                                            d dVar14 = (d) sparseArray2.get(i20);
                                            if (dVar14 != null) {
                                                dVar.o(i19, i18, ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin, eVar2.f1670w, dVar14);
                                            }
                                        } else {
                                            int i52 = eVar2.f1659k;
                                            if (i52 != i17 && (dVar5 = (d) sparseArray2.get(i52)) != null) {
                                                dVar.o(i19, i19, ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin, eVar2.f1670w, dVar5);
                                            }
                                        }
                                        dVar6 = dVar;
                                        i21 = eVar2.l;
                                        if (i21 != -1) {
                                            View view3 = (View) sparseArray.get(i21);
                                            d dVar15 = (d) sparseArray2.get(eVar2.l);
                                            if (dVar15 != null && view3 != null && (view3.getLayoutParams() instanceof E.e)) {
                                                E.e eVar3 = (E.e) view3.getLayoutParams();
                                                boolean z17 = z16;
                                                eVar2.f1637X = z17;
                                                eVar3.f1637X = z17;
                                                dVar6.g(6).b(dVar15.g(6), 0, -1, z17);
                                                dVar6.f534w = z17;
                                                eVar3.f1660k0.f534w = z17;
                                                dVar6.g(3).h();
                                                dVar6.g(5).h();
                                            }
                                        }
                                        if (f11 >= 0.0f) {
                                            dVar6.f503S = f11;
                                        }
                                        f9 = eVar2.f1615A;
                                        if (f9 >= 0.0f) {
                                            dVar6.f504T = f9;
                                        }
                                    }
                                }
                                i14 = i13;
                                i15 = 4;
                                if (i46 == -1) {
                                }
                                i16 = eVar2.f1653h;
                                if (i16 == -1) {
                                }
                                i20 = eVar2.f1657j;
                                if (i20 == i17) {
                                }
                                dVar6 = dVar;
                                i21 = eVar2.l;
                                if (i21 != -1) {
                                }
                                if (f11 >= 0.0f) {
                                }
                                f9 = eVar2.f1615A;
                                if (f9 >= 0.0f) {
                                }
                            }
                            if (z10 && ((i27 = eVar2.P) != -1 || eVar2.f1630Q != -1)) {
                                int i53 = eVar2.f1630Q;
                                dVar6.f499N = i27;
                                dVar6.f500O = i53;
                            }
                            if (eVar2.f1635V) {
                                dVar6.w(1);
                                dVar6.y(((ViewGroup.MarginLayoutParams) eVar2).width);
                                if (((ViewGroup.MarginLayoutParams) eVar2).width == -2) {
                                    dVar6.w(i38);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) eVar2).width == -1) {
                                if (eVar2.f1632S) {
                                    dVar6.w(3);
                                } else {
                                    dVar6.w(4);
                                }
                                dVar6.g(2).f483e = ((ViewGroup.MarginLayoutParams) eVar2).leftMargin;
                                dVar6.g(4).f483e = ((ViewGroup.MarginLayoutParams) eVar2).rightMargin;
                            } else {
                                dVar6.w(3);
                                dVar6.y(0);
                            }
                            if (eVar2.f1636W) {
                                i23 = -1;
                                dVar6.x(1);
                                dVar6.v(((ViewGroup.MarginLayoutParams) eVar2).height);
                                if (((ViewGroup.MarginLayoutParams) eVar2).height == -2) {
                                    dVar6.x(2);
                                }
                            } else {
                                i23 = -1;
                                if (((ViewGroup.MarginLayoutParams) eVar2).height == -1) {
                                    if (eVar2.f1633T) {
                                        dVar6.x(3);
                                    } else {
                                        dVar6.x(4);
                                    }
                                    dVar6.g(3).f483e = ((ViewGroup.MarginLayoutParams) eVar2).topMargin;
                                    dVar6.g(5).f483e = ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin;
                                } else {
                                    dVar6.x(3);
                                    dVar6.v(0);
                                }
                            }
                            String str2 = eVar2.f1616B;
                            if (str2 == null || str2.length() == 0) {
                                dVar6.f497L = 0.0f;
                            } else {
                                int length = str2.length();
                                int indexOf3 = str2.indexOf(44);
                                if (indexOf3 <= 0 || indexOf3 >= length - 1) {
                                    i25 = i23;
                                    i26 = 0;
                                } else {
                                    String substring = str2.substring(0, indexOf3);
                                    i25 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : i23;
                                    i26 = indexOf3 + 1;
                                }
                                int indexOf4 = str2.indexOf(58);
                                if (indexOf4 < 0 || indexOf4 >= length - 1) {
                                    String substring2 = str2.substring(i26);
                                    if (substring2.length() > 0) {
                                        parseFloat = Float.parseFloat(substring2);
                                    }
                                    parseFloat = 0.0f;
                                } else {
                                    String substring3 = str2.substring(i26, indexOf4);
                                    String substring4 = str2.substring(indexOf4 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat2 = Float.parseFloat(substring3);
                                            float parseFloat3 = Float.parseFloat(substring4);
                                            if (parseFloat2 > 0.0f && parseFloat3 > 0.0f) {
                                                parseFloat = i25 == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                    parseFloat = 0.0f;
                                }
                                if (parseFloat > 0.0f) {
                                    dVar6.f497L = parseFloat;
                                    dVar6.f498M = i25;
                                }
                            }
                            float f13 = eVar2.f1618D;
                            float[] fArr = dVar6.f510Z;
                            fArr[0] = f13;
                            fArr[1] = eVar2.f1619E;
                            dVar6.f508X = eVar2.f1620F;
                            dVar6.f509Y = eVar2.f1621G;
                            int i54 = eVar2.f1622H;
                            int i55 = eVar2.f1624J;
                            int i56 = eVar2.f1626L;
                            float f14 = eVar2.f1628N;
                            dVar6.f523j = i54;
                            dVar6.m = i55;
                            if (i56 == Integer.MAX_VALUE) {
                                i56 = 0;
                            }
                            dVar6.f525n = i56;
                            dVar6.f526o = f14;
                            if (f14 > 0.0f && f14 < 1.0f && i54 == 0) {
                                dVar6.f523j = 2;
                            }
                            int i57 = eVar2.f1623I;
                            int i58 = eVar2.f1625K;
                            int i59 = eVar2.f1627M;
                            float f15 = eVar2.f1629O;
                            dVar6.f524k = i57;
                            dVar6.f527p = i58;
                            if (i59 == Integer.MAX_VALUE) {
                                i59 = 0;
                            }
                            dVar6.f528q = i59;
                            dVar6.f529r = f15;
                            if (f15 <= 0.0f || f15 >= 1.0f || i57 != 0) {
                                i24 = 2;
                            } else {
                                i24 = 2;
                                dVar6.f524k = 2;
                            }
                        }
                        i38 = i24;
                        i41 = i12 + 1;
                        isInEditMode = z10;
                        z16 = true;
                    }
                    i12 = i41;
                    z10 = isInEditMode;
                    i24 = i38;
                    i38 = i24;
                    i41 = i12 + 1;
                    isInEditMode = z10;
                    z16 = true;
                }
            } else {
                z9 = z8;
            }
            if (z9) {
                ArrayList arrayList2 = (ArrayList) eVar.f538e0.f14912b;
                arrayList2.clear();
                int size2 = eVar.d0.size();
                for (int i60 = 0; i60 < size2; i60++) {
                    d dVar16 = (d) eVar.d0.get(i60);
                    int[] iArr = dVar16.f516c0;
                    int i61 = iArr[0];
                    if (i61 == 3 || i61 == 4 || (i11 = iArr[1]) == 3 || i11 == 4) {
                        arrayList2.add(dVar16);
                    }
                }
                eVar.f539f0.f1205a = true;
            }
        }
        e(eVar, this.f8778v, i9, i10);
        int l = eVar.l();
        int i62 = eVar.i();
        boolean z18 = eVar.f550q0;
        boolean z19 = eVar.f551r0;
        f fVar = this.f8769B;
        int i63 = fVar.f1677d;
        int resolveSizeAndState = View.resolveSizeAndState(l + fVar.f1676c, i9, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i62 + i63, i10, 0) & 16777215;
        int min = Math.min(this.f8775f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f8776t, resolveSizeAndState2);
        if (z18) {
            min |= 16777216;
        }
        if (z19) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        d b9 = b(view);
        if ((view instanceof p) && !(b9 instanceof C.h)) {
            E.e eVar = (E.e) view.getLayoutParams();
            C.h hVar = new C.h();
            eVar.f1660k0 = hVar;
            eVar.f1638Y = true;
            hVar.B(eVar.f1631R);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.g();
            ((E.e) view.getLayoutParams()).f1639Z = true;
            ArrayList arrayList = this.f8771b;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
        }
        this.f8770a.put(view.getId(), view);
        this.f8777u = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f8770a.remove(view.getId());
        d b9 = b(view);
        this.f8772c.d0.remove(b9);
        b9.f494I = null;
        this.f8771b.remove(view);
        this.f8777u = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f8777u = true;
        super.requestLayout();
    }

    public void setConstraintSet(n nVar) {
        this.f8779w = nVar;
    }

    @Override // android.view.View
    public void setId(int i9) {
        int id = getId();
        SparseArray sparseArray = this.f8770a;
        sparseArray.remove(id);
        super.setId(i9);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i9) {
        if (i9 == this.f8776t) {
            return;
        }
        this.f8776t = i9;
        requestLayout();
    }

    public void setMaxWidth(int i9) {
        if (i9 == this.f8775f) {
            return;
        }
        this.f8775f = i9;
        requestLayout();
    }

    public void setMinHeight(int i9) {
        if (i9 == this.f8774e) {
            return;
        }
        this.f8774e = i9;
        requestLayout();
    }

    public void setMinWidth(int i9) {
        if (i9 == this.f8773d) {
            return;
        }
        this.f8773d = i9;
        requestLayout();
    }

    public void setOnConstraintsChanged(o oVar) {
        l lVar = this.f8780x;
        if (lVar != null) {
            lVar.getClass();
        }
    }

    public void setOptimizationLevel(int i9) {
        this.f8778v = i9;
        this.f8772c.f549p0 = i9;
        B.e.f192p = (i9 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8770a = new SparseArray();
        this.f8771b = new ArrayList(4);
        this.f8772c = new e();
        this.f8773d = 0;
        this.f8774e = 0;
        this.f8775f = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f8776t = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f8777u = true;
        this.f8778v = 263;
        this.f8779w = null;
        this.f8780x = null;
        this.f8781y = -1;
        this.f8782z = new HashMap();
        this.f8768A = new SparseArray();
        this.f8769B = new f(this);
        c(attributeSet, i9);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        E.e eVar = new E.e(layoutParams);
        eVar.f1640a = -1;
        eVar.f1642b = -1;
        eVar.f1644c = -1.0f;
        eVar.f1646d = -1;
        eVar.f1647e = -1;
        eVar.f1649f = -1;
        eVar.f1651g = -1;
        eVar.f1653h = -1;
        eVar.f1655i = -1;
        eVar.f1657j = -1;
        eVar.f1659k = -1;
        eVar.l = -1;
        eVar.m = -1;
        eVar.f1661n = 0;
        eVar.f1662o = 0.0f;
        eVar.f1663p = -1;
        eVar.f1664q = -1;
        eVar.f1665r = -1;
        eVar.f1666s = -1;
        eVar.f1667t = -1;
        eVar.f1668u = -1;
        eVar.f1669v = -1;
        eVar.f1670w = -1;
        eVar.f1671x = -1;
        eVar.f1672y = -1;
        eVar.f1673z = 0.5f;
        eVar.f1615A = 0.5f;
        eVar.f1616B = null;
        eVar.f1617C = 1;
        eVar.f1618D = -1.0f;
        eVar.f1619E = -1.0f;
        eVar.f1620F = 0;
        eVar.f1621G = 0;
        eVar.f1622H = 0;
        eVar.f1623I = 0;
        eVar.f1624J = 0;
        eVar.f1625K = 0;
        eVar.f1626L = 0;
        eVar.f1627M = 0;
        eVar.f1628N = 1.0f;
        eVar.f1629O = 1.0f;
        eVar.P = -1;
        eVar.f1630Q = -1;
        eVar.f1631R = -1;
        eVar.f1632S = false;
        eVar.f1633T = false;
        eVar.f1634U = null;
        eVar.f1635V = true;
        eVar.f1636W = true;
        eVar.f1637X = false;
        eVar.f1638Y = false;
        eVar.f1639Z = false;
        eVar.f1641a0 = -1;
        eVar.f1643b0 = -1;
        eVar.f1645c0 = -1;
        eVar.d0 = -1;
        eVar.f1648e0 = -1;
        eVar.f1650f0 = -1;
        eVar.f1652g0 = 0.5f;
        eVar.f1660k0 = new d();
        return eVar;
    }
}
