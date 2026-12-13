package o1;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import v0.C1383z;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class o extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14537b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1451L f14538c;

    public o(String str, String str2, i0 i0Var) {
        super(str);
        AbstractC1506a.c(!i0Var.isEmpty());
        this.f14537b = str2;
        AbstractC1451L D8 = AbstractC1451L.D(i0Var);
        this.f14538c = D8;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        char c3;
        String str = this.f14525a;
        AbstractC1451L abstractC1451L = this.f14538c;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c3 = 14;
                    break;
                }
                c3 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c3 = 15;
                    break;
                }
                c3 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c3 = 16;
                    break;
                }
                c3 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c3 = 17;
                    break;
                }
                c3 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c3 = 18;
                    break;
                }
                c3 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c3 = 19;
                    break;
                }
                c3 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c3 = 20;
                    break;
                }
                c3 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c3 = 21;
                    break;
                }
                c3 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c3 = 22;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        try {
            switch (c3) {
                case 0:
                case '\n':
                    c1383z.f17019c = (CharSequence) abstractC1451L.get(0);
                    break;
                case 1:
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    c1383z.f17033s = (CharSequence) abstractC1451L.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) abstractC1451L.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    c1383z.m = Integer.valueOf(parseInt);
                    c1383z.f17028n = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    c1383z.f17018b = (CharSequence) abstractC1451L.get(0);
                    break;
                case 4:
                case 19:
                    c1383z.f17020d = (CharSequence) abstractC1451L.get(0);
                    break;
                case 5:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    c1383z.f17034t = (CharSequence) abstractC1451L.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) abstractC1451L.get(0);
                    String str4 = AbstractC1527v.f17731a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    Integer valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    c1383z.f17024h = Integer.valueOf(parseInt3);
                    c1383z.f17025i = valueOf;
                    break;
                case 7:
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    c1383z.f17017a = (CharSequence) abstractC1451L.get(0);
                    break;
                case '\b':
                case 16:
                    c1383z.f17032r = (CharSequence) abstractC1451L.get(0);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                case 22:
                    c1383z.l = Integer.valueOf(Integer.parseInt((String) abstractC1451L.get(0)));
                    break;
                case '\f':
                    Integer c02 = D3.c.c0((String) abstractC1451L.get(0));
                    if (c02 != null) {
                        String a2 = k.a(c02.intValue());
                        if (a2 != null) {
                            c1383z.f17037w = a2;
                            break;
                        }
                    } else {
                        c1383z.f17037w = (CharSequence) abstractC1451L.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList d4 = d((String) abstractC1451L.get(0));
                    int size = d4.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c1383z.f17028n = (Integer) d4.get(2);
                            }
                        }
                        c1383z.m = (Integer) d4.get(1);
                    }
                    c1383z.l = (Integer) d4.get(0);
                    break;
                case 15:
                    ArrayList d7 = d((String) abstractC1451L.get(0));
                    int size2 = d7.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c1383z.f17031q = (Integer) d7.get(2);
                            }
                        }
                        c1383z.f17030p = (Integer) d7.get(1);
                    }
                    c1383z.f17029o = (Integer) d7.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (Objects.equals(this.f14525a, oVar.f14525a) && Objects.equals(this.f14537b, oVar.f14537b) && this.f14538c.equals(oVar.f14538c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int a2 = AbstractC1330t.a(527, 31, this.f14525a);
        String str = this.f14537b;
        return this.f14538c.hashCode() + ((a2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": description=" + this.f14537b + ": values=" + this.f14538c;
    }
}
