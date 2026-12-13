package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f1774d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1775e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1776a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1777b = true;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f1778c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1775e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(102, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(104, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] c(a aVar, String str) {
        int i9;
        String[] split = str.split(",");
        Context context = aVar.getContext();
        int[] iArr = new int[split.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < split.length) {
            String trim = split[i10].trim();
            Object obj = null;
            try {
                i9 = q.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i9 = 0;
            }
            if (i9 == 0) {
                i9 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i9 == 0 && aVar.isInEditMode() && (aVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) aVar.getParent();
                if (trim != null) {
                    HashMap hashMap = constraintLayout.f8782z;
                    if (hashMap != null && hashMap.containsKey(trim)) {
                        obj = constraintLayout.f8782z.get(trim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    i9 = ((Integer) obj).intValue();
                }
            }
            iArr[i11] = i9;
            i10++;
            i11++;
        }
        return i11 != split.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    public static i d(Context context, AttributeSet attributeSet) {
        i iVar = new i();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f1779a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            l lVar = iVar.f1691b;
            k kVar = iVar.f1692c;
            m mVar = iVar.f1694e;
            j jVar = iVar.f1693d;
            if (index != 1 && 23 != index && 24 != index) {
                kVar.getClass();
                jVar.getClass();
                mVar.getClass();
            }
            SparseIntArray sparseIntArray = f1775e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    jVar.f1742o = f(obtainStyledAttributes, index, jVar.f1742o);
                    break;
                case 2:
                    jVar.f1702F = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1702F);
                    break;
                case 3:
                    jVar.f1741n = f(obtainStyledAttributes, index, jVar.f1741n);
                    break;
                case 4:
                    jVar.m = f(obtainStyledAttributes, index, jVar.m);
                    break;
                case 5:
                    jVar.f1749v = obtainStyledAttributes.getString(index);
                    break;
                case 6:
                    jVar.f1753z = obtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1753z);
                    break;
                case 7:
                    jVar.f1697A = obtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1697A);
                    break;
                case 8:
                    jVar.f1703G = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1703G);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    jVar.f1746s = f(obtainStyledAttributes, index, jVar.f1746s);
                    break;
                case 10:
                    jVar.f1745r = f(obtainStyledAttributes, index, jVar.f1745r);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    jVar.f1708L = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1708L);
                    break;
                case 12:
                    jVar.f1709M = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1709M);
                    break;
                case 13:
                    jVar.f1705I = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1705I);
                    break;
                case 14:
                    jVar.f1707K = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1707K);
                    break;
                case 15:
                    jVar.f1710N = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1710N);
                    break;
                case 16:
                    jVar.f1706J = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1706J);
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    jVar.f1728d = obtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1728d);
                    break;
                case 18:
                    jVar.f1729e = obtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1729e);
                    break;
                case 19:
                    jVar.f1731f = obtainStyledAttributes.getFloat(index, jVar.f1731f);
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    jVar.f1747t = obtainStyledAttributes.getFloat(index, jVar.f1747t);
                    break;
                case 21:
                    jVar.f1726c = obtainStyledAttributes.getLayoutDimension(index, jVar.f1726c);
                    break;
                case 22:
                    int i10 = obtainStyledAttributes.getInt(index, lVar.f1759a);
                    lVar.f1759a = i10;
                    lVar.f1759a = f1774d[i10];
                    break;
                case 23:
                    jVar.f1724b = obtainStyledAttributes.getLayoutDimension(index, jVar.f1724b);
                    break;
                case 24:
                    jVar.f1699C = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1699C);
                    break;
                case 25:
                    jVar.f1733g = f(obtainStyledAttributes, index, jVar.f1733g);
                    break;
                case 26:
                    jVar.f1735h = f(obtainStyledAttributes, index, jVar.f1735h);
                    break;
                case 27:
                    jVar.f1698B = obtainStyledAttributes.getInt(index, jVar.f1698B);
                    break;
                case 28:
                    jVar.f1700D = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1700D);
                    break;
                case 29:
                    jVar.f1737i = f(obtainStyledAttributes, index, jVar.f1737i);
                    break;
                case 30:
                    jVar.f1739j = f(obtainStyledAttributes, index, jVar.f1739j);
                    break;
                case 31:
                    jVar.f1704H = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1704H);
                    break;
                case 32:
                    jVar.f1743p = f(obtainStyledAttributes, index, jVar.f1743p);
                    break;
                case 33:
                    jVar.f1744q = f(obtainStyledAttributes, index, jVar.f1744q);
                    break;
                case 34:
                    jVar.f1701E = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1701E);
                    break;
                case 35:
                    jVar.l = f(obtainStyledAttributes, index, jVar.l);
                    break;
                case 36:
                    jVar.f1740k = f(obtainStyledAttributes, index, jVar.f1740k);
                    break;
                case 37:
                    jVar.f1748u = obtainStyledAttributes.getFloat(index, jVar.f1748u);
                    break;
                case 38:
                    iVar.f1690a = obtainStyledAttributes.getResourceId(index, iVar.f1690a);
                    break;
                case 39:
                    jVar.P = obtainStyledAttributes.getFloat(index, jVar.P);
                    break;
                case 40:
                    jVar.f1711O = obtainStyledAttributes.getFloat(index, jVar.f1711O);
                    break;
                case 41:
                    jVar.f1712Q = obtainStyledAttributes.getInt(index, jVar.f1712Q);
                    break;
                case 42:
                    jVar.f1713R = obtainStyledAttributes.getInt(index, jVar.f1713R);
                    break;
                case 43:
                    lVar.f1761c = obtainStyledAttributes.getFloat(index, lVar.f1761c);
                    break;
                case 44:
                    mVar.f1773k = true;
                    mVar.l = obtainStyledAttributes.getDimension(index, mVar.l);
                    break;
                case 45:
                    mVar.f1764b = obtainStyledAttributes.getFloat(index, mVar.f1764b);
                    break;
                case 46:
                    mVar.f1765c = obtainStyledAttributes.getFloat(index, mVar.f1765c);
                    break;
                case 47:
                    mVar.f1766d = obtainStyledAttributes.getFloat(index, mVar.f1766d);
                    break;
                case 48:
                    mVar.f1767e = obtainStyledAttributes.getFloat(index, mVar.f1767e);
                    break;
                case 49:
                    mVar.f1768f = obtainStyledAttributes.getDimension(index, mVar.f1768f);
                    break;
                case 50:
                    mVar.f1769g = obtainStyledAttributes.getDimension(index, mVar.f1769g);
                    break;
                case 51:
                    mVar.f1770h = obtainStyledAttributes.getDimension(index, mVar.f1770h);
                    break;
                case 52:
                    mVar.f1771i = obtainStyledAttributes.getDimension(index, mVar.f1771i);
                    break;
                case 53:
                    mVar.f1772j = obtainStyledAttributes.getDimension(index, mVar.f1772j);
                    break;
                case 54:
                    jVar.f1714S = obtainStyledAttributes.getInt(index, jVar.f1714S);
                    break;
                case 55:
                    jVar.f1715T = obtainStyledAttributes.getInt(index, jVar.f1715T);
                    break;
                case 56:
                    jVar.f1716U = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1716U);
                    break;
                case 57:
                    jVar.f1717V = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1717V);
                    break;
                case 58:
                    jVar.f1718W = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1718W);
                    break;
                case 59:
                    jVar.f1719X = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1719X);
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    mVar.f1763a = obtainStyledAttributes.getFloat(index, mVar.f1763a);
                    break;
                case 61:
                    jVar.f1750w = f(obtainStyledAttributes, index, jVar.f1750w);
                    break;
                case 62:
                    jVar.f1751x = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1751x);
                    break;
                case 63:
                    jVar.f1752y = obtainStyledAttributes.getFloat(index, jVar.f1752y);
                    break;
                case 64:
                    kVar.f1755a = f(obtainStyledAttributes, index, kVar.f1755a);
                    break;
                case 65:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        kVar.getClass();
                        break;
                    } else {
                        String str = A.a.f0a[obtainStyledAttributes.getInteger(index, 0)];
                        kVar.getClass();
                        break;
                    }
                case 66:
                    obtainStyledAttributes.getInt(index, 0);
                    kVar.getClass();
                    break;
                case 67:
                    kVar.f1758d = obtainStyledAttributes.getFloat(index, kVar.f1758d);
                    break;
                case 68:
                    lVar.f1762d = obtainStyledAttributes.getFloat(index, lVar.f1762d);
                    break;
                case 69:
                    jVar.f1720Y = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    jVar.f1721Z = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    jVar.f1723a0 = obtainStyledAttributes.getInt(index, jVar.f1723a0);
                    break;
                case 73:
                    jVar.f1725b0 = obtainStyledAttributes.getDimensionPixelSize(index, jVar.f1725b0);
                    break;
                case 74:
                    jVar.f1730e0 = obtainStyledAttributes.getString(index);
                    break;
                case 75:
                    jVar.f1738i0 = obtainStyledAttributes.getBoolean(index, jVar.f1738i0);
                    break;
                case 76:
                    kVar.f1756b = obtainStyledAttributes.getInt(index, kVar.f1756b);
                    break;
                case 77:
                    jVar.f1732f0 = obtainStyledAttributes.getString(index);
                    break;
                case 78:
                    lVar.f1760b = obtainStyledAttributes.getInt(index, lVar.f1760b);
                    break;
                case 79:
                    kVar.f1757c = obtainStyledAttributes.getFloat(index, kVar.f1757c);
                    break;
                case 80:
                    jVar.f1734g0 = obtainStyledAttributes.getBoolean(index, jVar.f1734g0);
                    break;
                case 81:
                    jVar.f1736h0 = obtainStyledAttributes.getBoolean(index, jVar.f1736h0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        obtainStyledAttributes.recycle();
        return iVar;
    }

    public static int f(TypedArray typedArray, int i9, int i10) {
        int resourceId = typedArray.getResourceId(i9, i10);
        return resourceId == -1 ? typedArray.getInt(i9, -1) : resourceId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        int i9;
        HashSet hashSet;
        HashSet hashSet2;
        String str;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = nVar.f1778c;
        HashSet hashSet3 = new HashSet(hashMap.keySet());
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (nVar.f1777b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (hashMap.containsKey(Integer.valueOf(id))) {
                        hashSet3.remove(Integer.valueOf(id));
                        i iVar = (i) hashMap.get(Integer.valueOf(id));
                        if (childAt instanceof a) {
                            iVar.f1693d.f1727c0 = 1;
                        }
                        int i11 = iVar.f1693d.f1727c0;
                        if (i11 != -1 && i11 == 1) {
                            a aVar = (a) childAt;
                            aVar.setId(id);
                            j jVar = iVar.f1693d;
                            aVar.setType(jVar.f1723a0);
                            aVar.setMargin(jVar.f1725b0);
                            aVar.setAllowsGoneWidget(jVar.f1738i0);
                            int[] iArr = jVar.d0;
                            if (iArr != null) {
                                aVar.setReferencedIds(iArr);
                            } else {
                                String str2 = jVar.f1730e0;
                                if (str2 != null) {
                                    int[] c3 = c(aVar, str2);
                                    jVar.d0 = c3;
                                    aVar.setReferencedIds(c3);
                                }
                            }
                        }
                        e eVar = (e) childAt.getLayoutParams();
                        eVar.a();
                        iVar.a(eVar);
                        HashMap hashMap2 = iVar.f1695f;
                        Class<?> cls = childAt.getClass();
                        for (String str3 : hashMap2.keySet()) {
                            b bVar = (b) hashMap2.get(str3);
                            String h9 = U4.e.h("set", str3);
                            int i12 = childCount;
                            try {
                                int d4 = B.j.d(bVar.f1602a);
                                Class cls2 = Integer.TYPE;
                                Class cls3 = Float.TYPE;
                                switch (d4) {
                                    case 0:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(h9, cls2).invoke(childAt, Integer.valueOf(bVar.f1603b));
                                        break;
                                    case 1:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(h9, cls3).invoke(childAt, Float.valueOf(bVar.f1604c));
                                        break;
                                    case 2:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(h9, cls2).invoke(childAt, Integer.valueOf(bVar.f1607f));
                                        break;
                                    case 3:
                                        Method method = cls.getMethod(h9, Drawable.class);
                                        hashSet2 = hashSet3;
                                        try {
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(bVar.f1607f);
                                            method.invoke(childAt, colorDrawable);
                                        } catch (IllegalAccessException e9) {
                                            e = e9;
                                            StringBuilder l = h.e.l(" Custom Attribute \"", str3, "\" not found on ");
                                            l.append(cls.getName());
                                            Log.e("TransitionLayout", l.toString());
                                            e.printStackTrace();
                                            childCount = i12;
                                            hashSet3 = hashSet2;
                                        } catch (NoSuchMethodException e10) {
                                            e = e10;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + h9);
                                            childCount = i12;
                                            hashSet3 = hashSet2;
                                        } catch (InvocationTargetException e11) {
                                            e = e11;
                                            StringBuilder l8 = h.e.l(" Custom Attribute \"", str3, "\" not found on ");
                                            l8.append(cls.getName());
                                            Log.e("TransitionLayout", l8.toString());
                                            e.printStackTrace();
                                            childCount = i12;
                                            hashSet3 = hashSet2;
                                        }
                                    case 4:
                                        cls.getMethod(h9, CharSequence.class).invoke(childAt, bVar.f1605d);
                                        hashSet2 = hashSet3;
                                        break;
                                    case 5:
                                        cls.getMethod(h9, Boolean.TYPE).invoke(childAt, Boolean.valueOf(bVar.f1606e));
                                        hashSet2 = hashSet3;
                                        break;
                                    case 6:
                                        cls.getMethod(h9, cls3).invoke(childAt, Float.valueOf(bVar.f1604c));
                                        hashSet2 = hashSet3;
                                        break;
                                    default:
                                        hashSet2 = hashSet3;
                                        break;
                                }
                            } catch (IllegalAccessException e12) {
                                e = e12;
                                hashSet2 = hashSet3;
                            } catch (NoSuchMethodException e13) {
                                e = e13;
                                hashSet2 = hashSet3;
                            } catch (InvocationTargetException e14) {
                                e = e14;
                                hashSet2 = hashSet3;
                            }
                            childCount = i12;
                            hashSet3 = hashSet2;
                        }
                        i9 = childCount;
                        hashSet = hashSet3;
                        childAt.setLayoutParams(eVar);
                        l lVar = iVar.f1691b;
                        if (lVar.f1760b == 0) {
                            childAt.setVisibility(lVar.f1759a);
                        }
                        childAt.setAlpha(lVar.f1761c);
                        m mVar = iVar.f1694e;
                        childAt.setRotation(mVar.f1763a);
                        childAt.setRotationX(mVar.f1764b);
                        childAt.setRotationY(mVar.f1765c);
                        childAt.setScaleX(mVar.f1766d);
                        childAt.setScaleY(mVar.f1767e);
                        if (!Float.isNaN(mVar.f1768f)) {
                            childAt.setPivotX(mVar.f1768f);
                        }
                        if (!Float.isNaN(mVar.f1769g)) {
                            childAt.setPivotY(mVar.f1769g);
                        }
                        childAt.setTranslationX(mVar.f1770h);
                        childAt.setTranslationY(mVar.f1771i);
                        childAt.setTranslationZ(mVar.f1772j);
                        if (mVar.f1773k) {
                            childAt.setElevation(mVar.l);
                        }
                    } else {
                        i9 = childCount;
                        hashSet = hashSet3;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i10++;
                    nVar = this;
                    childCount = i9;
                    hashSet3 = hashSet;
                }
            }
            i9 = childCount;
            hashSet = hashSet3;
            i10++;
            nVar = this;
            childCount = i9;
            hashSet3 = hashSet;
        }
        Iterator it = hashSet3.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            i iVar2 = (i) hashMap.get(num);
            j jVar2 = iVar2.f1693d;
            int i13 = jVar2.f1727c0;
            if (i13 != -1 && i13 == 1) {
                Context context = constraintLayout.getContext();
                a aVar2 = new a(context);
                aVar2.f1608a = new int[32];
                aVar2.f1613f = new HashMap();
                aVar2.f1610c = context;
                C.a aVar3 = new C.a();
                aVar3.f461f0 = 0;
                aVar3.f462g0 = true;
                aVar3.f463h0 = 0;
                aVar2.f1601v = aVar3;
                aVar2.f1611d = aVar3;
                aVar2.g();
                aVar2.setVisibility(8);
                aVar2.setId(num.intValue());
                int[] iArr2 = jVar2.d0;
                if (iArr2 != null) {
                    aVar2.setReferencedIds(iArr2);
                } else {
                    String str4 = jVar2.f1730e0;
                    if (str4 != null) {
                        int[] c9 = c(aVar2, str4);
                        jVar2.d0 = c9;
                        aVar2.setReferencedIds(c9);
                    }
                }
                aVar2.setType(jVar2.f1723a0);
                aVar2.setMargin(jVar2.f1725b0);
                e a2 = ConstraintLayout.a();
                aVar2.g();
                iVar2.a(a2);
                constraintLayout.addView(aVar2, a2);
            }
            if (jVar2.f1722a) {
                View pVar = new p(constraintLayout.getContext());
                pVar.setId(num.intValue());
                e a4 = ConstraintLayout.a();
                iVar2.a(a4);
                constraintLayout.addView(pVar, a4);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i9;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = nVar.f1778c;
        hashMap.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            int id = childAt.getId();
            if (nVar.f1777b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new i());
            }
            i iVar = (i) hashMap.get(Integer.valueOf(id));
            HashMap hashMap2 = nVar.f1776a;
            HashMap hashMap3 = new HashMap();
            Class<?> cls = childAt.getClass();
            for (String str : hashMap2.keySet()) {
                b bVar = (b) hashMap2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        hashMap3.put(str, new b(bVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        i9 = childCount;
                    } else {
                        i9 = childCount;
                        try {
                            hashMap3.put(str, new b(bVar, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e9) {
                            e = e9;
                            e.printStackTrace();
                            childCount = i9;
                        } catch (NoSuchMethodException e10) {
                            e = e10;
                            e.printStackTrace();
                            childCount = i9;
                        } catch (InvocationTargetException e11) {
                            e = e11;
                            e.printStackTrace();
                            childCount = i9;
                        }
                    }
                } catch (IllegalAccessException e12) {
                    e = e12;
                    i9 = childCount;
                } catch (NoSuchMethodException e13) {
                    e = e13;
                    i9 = childCount;
                } catch (InvocationTargetException e14) {
                    e = e14;
                    i9 = childCount;
                }
                childCount = i9;
            }
            int i11 = childCount;
            iVar.f1695f = hashMap3;
            iVar.f1690a = id;
            int i12 = eVar.f1646d;
            j jVar = iVar.f1693d;
            jVar.f1733g = i12;
            jVar.f1735h = eVar.f1647e;
            jVar.f1737i = eVar.f1649f;
            jVar.f1739j = eVar.f1651g;
            jVar.f1740k = eVar.f1653h;
            jVar.l = eVar.f1655i;
            jVar.m = eVar.f1657j;
            jVar.f1741n = eVar.f1659k;
            jVar.f1742o = eVar.l;
            jVar.f1743p = eVar.f1663p;
            jVar.f1744q = eVar.f1664q;
            jVar.f1745r = eVar.f1665r;
            jVar.f1746s = eVar.f1666s;
            jVar.f1747t = eVar.f1673z;
            jVar.f1748u = eVar.f1615A;
            jVar.f1749v = eVar.f1616B;
            jVar.f1750w = eVar.m;
            jVar.f1751x = eVar.f1661n;
            jVar.f1752y = eVar.f1662o;
            jVar.f1753z = eVar.P;
            jVar.f1697A = eVar.f1630Q;
            jVar.f1698B = eVar.f1631R;
            jVar.f1731f = eVar.f1644c;
            jVar.f1728d = eVar.f1640a;
            jVar.f1729e = eVar.f1642b;
            jVar.f1724b = ((ViewGroup.MarginLayoutParams) eVar).width;
            jVar.f1726c = ((ViewGroup.MarginLayoutParams) eVar).height;
            jVar.f1699C = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            jVar.f1700D = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            jVar.f1701E = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            jVar.f1702F = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            jVar.f1711O = eVar.f1619E;
            jVar.P = eVar.f1618D;
            jVar.f1713R = eVar.f1621G;
            jVar.f1712Q = eVar.f1620F;
            jVar.f1734g0 = eVar.f1632S;
            jVar.f1736h0 = eVar.f1633T;
            jVar.f1714S = eVar.f1622H;
            jVar.f1715T = eVar.f1623I;
            jVar.f1716U = eVar.f1626L;
            jVar.f1717V = eVar.f1627M;
            jVar.f1718W = eVar.f1624J;
            jVar.f1719X = eVar.f1625K;
            jVar.f1720Y = eVar.f1628N;
            jVar.f1721Z = eVar.f1629O;
            jVar.f1732f0 = eVar.f1634U;
            jVar.f1706J = eVar.f1668u;
            jVar.f1708L = eVar.f1670w;
            jVar.f1705I = eVar.f1667t;
            jVar.f1707K = eVar.f1669v;
            jVar.f1710N = eVar.f1671x;
            jVar.f1709M = eVar.f1672y;
            jVar.f1703G = eVar.getMarginEnd();
            jVar.f1704H = eVar.getMarginStart();
            int visibility = childAt.getVisibility();
            l lVar = iVar.f1691b;
            lVar.f1759a = visibility;
            lVar.f1761c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            m mVar = iVar.f1694e;
            mVar.f1763a = rotation;
            mVar.f1764b = childAt.getRotationX();
            mVar.f1765c = childAt.getRotationY();
            mVar.f1766d = childAt.getScaleX();
            mVar.f1767e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                mVar.f1768f = pivotX;
                mVar.f1769g = pivotY;
            }
            mVar.f1770h = childAt.getTranslationX();
            mVar.f1771i = childAt.getTranslationY();
            mVar.f1772j = childAt.getTranslationZ();
            if (mVar.f1773k) {
                mVar.l = childAt.getElevation();
            }
            if (childAt instanceof a) {
                a aVar = (a) childAt;
                jVar.f1738i0 = aVar.f1601v.f462g0;
                jVar.d0 = aVar.getReferencedIds();
                jVar.f1723a0 = aVar.getType();
                jVar.f1725b0 = aVar.getMargin();
            }
            i10++;
            nVar = this;
            childCount = i11;
        }
    }

    public final void e(Context context, int i9) {
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    i d4 = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        d4.f1693d.f1722a = true;
                    }
                    this.f1778c.put(Integer.valueOf(d4.f1690a), d4);
                }
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }
}
