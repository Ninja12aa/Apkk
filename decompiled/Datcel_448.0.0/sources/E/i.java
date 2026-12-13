package E;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f1690a;

    /* renamed from: b, reason: collision with root package name */
    public final l f1691b;

    /* renamed from: c, reason: collision with root package name */
    public final k f1692c;

    /* renamed from: d, reason: collision with root package name */
    public final j f1693d;

    /* renamed from: e, reason: collision with root package name */
    public final m f1694e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f1695f;

    public i() {
        l lVar = new l();
        lVar.f1759a = 0;
        lVar.f1760b = 0;
        lVar.f1761c = 1.0f;
        lVar.f1762d = Float.NaN;
        this.f1691b = lVar;
        k kVar = new k();
        kVar.f1755a = -1;
        kVar.f1756b = -1;
        kVar.f1757c = Float.NaN;
        kVar.f1758d = Float.NaN;
        this.f1692c = kVar;
        j jVar = new j();
        jVar.f1722a = false;
        jVar.f1728d = -1;
        jVar.f1729e = -1;
        jVar.f1731f = -1.0f;
        jVar.f1733g = -1;
        jVar.f1735h = -1;
        jVar.f1737i = -1;
        jVar.f1739j = -1;
        jVar.f1740k = -1;
        jVar.l = -1;
        jVar.m = -1;
        jVar.f1741n = -1;
        jVar.f1742o = -1;
        jVar.f1743p = -1;
        jVar.f1744q = -1;
        jVar.f1745r = -1;
        jVar.f1746s = -1;
        jVar.f1747t = 0.5f;
        jVar.f1748u = 0.5f;
        jVar.f1749v = null;
        jVar.f1750w = -1;
        jVar.f1751x = 0;
        jVar.f1752y = 0.0f;
        jVar.f1753z = -1;
        jVar.f1697A = -1;
        jVar.f1698B = -1;
        jVar.f1699C = -1;
        jVar.f1700D = -1;
        jVar.f1701E = -1;
        jVar.f1702F = -1;
        jVar.f1703G = -1;
        jVar.f1704H = -1;
        jVar.f1705I = -1;
        jVar.f1706J = -1;
        jVar.f1707K = -1;
        jVar.f1708L = -1;
        jVar.f1709M = -1;
        jVar.f1710N = -1;
        jVar.f1711O = -1.0f;
        jVar.P = -1.0f;
        jVar.f1712Q = 0;
        jVar.f1713R = 0;
        jVar.f1714S = 0;
        jVar.f1715T = 0;
        jVar.f1716U = -1;
        jVar.f1717V = -1;
        jVar.f1718W = -1;
        jVar.f1719X = -1;
        jVar.f1720Y = 1.0f;
        jVar.f1721Z = 1.0f;
        jVar.f1723a0 = -1;
        jVar.f1725b0 = 0;
        jVar.f1727c0 = -1;
        jVar.f1734g0 = false;
        jVar.f1736h0 = false;
        jVar.f1738i0 = true;
        this.f1693d = jVar;
        m mVar = new m();
        mVar.f1763a = 0.0f;
        mVar.f1764b = 0.0f;
        mVar.f1765c = 0.0f;
        mVar.f1766d = 1.0f;
        mVar.f1767e = 1.0f;
        mVar.f1768f = Float.NaN;
        mVar.f1769g = Float.NaN;
        mVar.f1770h = 0.0f;
        mVar.f1771i = 0.0f;
        mVar.f1772j = 0.0f;
        mVar.f1773k = false;
        mVar.l = 0.0f;
        this.f1694e = mVar;
        this.f1695f = new HashMap();
    }

    public final void a(e eVar) {
        j jVar = this.f1693d;
        eVar.f1646d = jVar.f1733g;
        eVar.f1647e = jVar.f1735h;
        eVar.f1649f = jVar.f1737i;
        eVar.f1651g = jVar.f1739j;
        eVar.f1653h = jVar.f1740k;
        eVar.f1655i = jVar.l;
        eVar.f1657j = jVar.m;
        eVar.f1659k = jVar.f1741n;
        eVar.l = jVar.f1742o;
        eVar.f1663p = jVar.f1743p;
        eVar.f1664q = jVar.f1744q;
        eVar.f1665r = jVar.f1745r;
        eVar.f1666s = jVar.f1746s;
        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = jVar.f1699C;
        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = jVar.f1700D;
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = jVar.f1701E;
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = jVar.f1702F;
        eVar.f1671x = jVar.f1710N;
        eVar.f1672y = jVar.f1709M;
        eVar.f1668u = jVar.f1706J;
        eVar.f1670w = jVar.f1708L;
        eVar.f1673z = jVar.f1747t;
        eVar.f1615A = jVar.f1748u;
        eVar.m = jVar.f1750w;
        eVar.f1661n = jVar.f1751x;
        eVar.f1662o = jVar.f1752y;
        eVar.f1616B = jVar.f1749v;
        eVar.P = jVar.f1753z;
        eVar.f1630Q = jVar.f1697A;
        eVar.f1619E = jVar.f1711O;
        eVar.f1618D = jVar.P;
        eVar.f1621G = jVar.f1713R;
        eVar.f1620F = jVar.f1712Q;
        eVar.f1632S = jVar.f1734g0;
        eVar.f1633T = jVar.f1736h0;
        eVar.f1622H = jVar.f1714S;
        eVar.f1623I = jVar.f1715T;
        eVar.f1626L = jVar.f1716U;
        eVar.f1627M = jVar.f1717V;
        eVar.f1624J = jVar.f1718W;
        eVar.f1625K = jVar.f1719X;
        eVar.f1628N = jVar.f1720Y;
        eVar.f1629O = jVar.f1721Z;
        eVar.f1631R = jVar.f1698B;
        eVar.f1644c = jVar.f1731f;
        eVar.f1640a = jVar.f1728d;
        eVar.f1642b = jVar.f1729e;
        ((ViewGroup.MarginLayoutParams) eVar).width = jVar.f1724b;
        ((ViewGroup.MarginLayoutParams) eVar).height = jVar.f1726c;
        String str = jVar.f1732f0;
        if (str != null) {
            eVar.f1634U = str;
        }
        eVar.setMarginStart(jVar.f1704H);
        eVar.setMarginEnd(jVar.f1703G);
        eVar.a();
    }

    public final Object clone() {
        i iVar = new i();
        j jVar = iVar.f1693d;
        jVar.getClass();
        j jVar2 = this.f1693d;
        jVar.f1722a = jVar2.f1722a;
        jVar.f1724b = jVar2.f1724b;
        jVar.f1726c = jVar2.f1726c;
        jVar.f1728d = jVar2.f1728d;
        jVar.f1729e = jVar2.f1729e;
        jVar.f1731f = jVar2.f1731f;
        jVar.f1733g = jVar2.f1733g;
        jVar.f1735h = jVar2.f1735h;
        jVar.f1737i = jVar2.f1737i;
        jVar.f1739j = jVar2.f1739j;
        jVar.f1740k = jVar2.f1740k;
        jVar.l = jVar2.l;
        jVar.m = jVar2.m;
        jVar.f1741n = jVar2.f1741n;
        jVar.f1742o = jVar2.f1742o;
        jVar.f1743p = jVar2.f1743p;
        jVar.f1744q = jVar2.f1744q;
        jVar.f1745r = jVar2.f1745r;
        jVar.f1746s = jVar2.f1746s;
        jVar.f1747t = jVar2.f1747t;
        jVar.f1748u = jVar2.f1748u;
        jVar.f1749v = jVar2.f1749v;
        jVar.f1750w = jVar2.f1750w;
        jVar.f1751x = jVar2.f1751x;
        jVar.f1752y = jVar2.f1752y;
        jVar.f1753z = jVar2.f1753z;
        jVar.f1697A = jVar2.f1697A;
        jVar.f1698B = jVar2.f1698B;
        jVar.f1699C = jVar2.f1699C;
        jVar.f1700D = jVar2.f1700D;
        jVar.f1701E = jVar2.f1701E;
        jVar.f1702F = jVar2.f1702F;
        jVar.f1703G = jVar2.f1703G;
        jVar.f1704H = jVar2.f1704H;
        jVar.f1705I = jVar2.f1705I;
        jVar.f1706J = jVar2.f1706J;
        jVar.f1707K = jVar2.f1707K;
        jVar.f1708L = jVar2.f1708L;
        jVar.f1709M = jVar2.f1709M;
        jVar.f1710N = jVar2.f1710N;
        jVar.f1711O = jVar2.f1711O;
        jVar.P = jVar2.P;
        jVar.f1712Q = jVar2.f1712Q;
        jVar.f1713R = jVar2.f1713R;
        jVar.f1714S = jVar2.f1714S;
        jVar.f1715T = jVar2.f1715T;
        jVar.f1716U = jVar2.f1716U;
        jVar.f1717V = jVar2.f1717V;
        jVar.f1718W = jVar2.f1718W;
        jVar.f1719X = jVar2.f1719X;
        jVar.f1720Y = jVar2.f1720Y;
        jVar.f1721Z = jVar2.f1721Z;
        jVar.f1723a0 = jVar2.f1723a0;
        jVar.f1725b0 = jVar2.f1725b0;
        jVar.f1727c0 = jVar2.f1727c0;
        jVar.f1732f0 = jVar2.f1732f0;
        int[] iArr = jVar2.d0;
        if (iArr != null) {
            jVar.d0 = Arrays.copyOf(iArr, iArr.length);
        } else {
            jVar.d0 = null;
        }
        jVar.f1730e0 = jVar2.f1730e0;
        jVar.f1734g0 = jVar2.f1734g0;
        jVar.f1736h0 = jVar2.f1736h0;
        jVar.f1738i0 = jVar2.f1738i0;
        k kVar = iVar.f1692c;
        kVar.getClass();
        k kVar2 = this.f1692c;
        kVar2.getClass();
        kVar.f1755a = kVar2.f1755a;
        kVar.f1756b = kVar2.f1756b;
        kVar.f1758d = kVar2.f1758d;
        kVar.f1757c = kVar2.f1757c;
        l lVar = iVar.f1691b;
        l lVar2 = this.f1691b;
        lVar.f1759a = lVar2.f1759a;
        lVar.f1761c = lVar2.f1761c;
        lVar.f1762d = lVar2.f1762d;
        lVar.f1760b = lVar2.f1760b;
        m mVar = iVar.f1694e;
        mVar.getClass();
        m mVar2 = this.f1694e;
        mVar2.getClass();
        mVar.f1763a = mVar2.f1763a;
        mVar.f1764b = mVar2.f1764b;
        mVar.f1765c = mVar2.f1765c;
        mVar.f1766d = mVar2.f1766d;
        mVar.f1767e = mVar2.f1767e;
        mVar.f1768f = mVar2.f1768f;
        mVar.f1769g = mVar2.f1769g;
        mVar.f1770h = mVar2.f1770h;
        mVar.f1771i = mVar2.f1771i;
        mVar.f1772j = mVar2.f1772j;
        mVar.f1773k = mVar2.f1773k;
        mVar.l = mVar2.l;
        iVar.f1690a = this.f1690a;
        return iVar;
    }
}
