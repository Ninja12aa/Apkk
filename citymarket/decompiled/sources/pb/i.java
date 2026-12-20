package pb;

import hc.w;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class i extends w implements jc.b {

    /* renamed from: f, reason: collision with root package name */
    protected String f32756f;

    /* renamed from: g, reason: collision with root package name */
    protected ArrayList f32757g;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f32756f = null;
        this.f32757g = null;
        m(str, str2, str3, str4);
        this.f32756f = str5;
        this.f32757g = null;
    }

    @Override // jc.c
    public String b() {
        return "http://www.w3.org/TR/REC-xml";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof jc.c) || !b().equals(((jc.c) obj).b())) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.f32756f;
        if (str != null) {
            String str2 = iVar.f32756f;
            if (str2 != null && !str2.equals(str)) {
                return false;
            }
            ArrayList arrayList = iVar.f32757g;
            if (arrayList != null && !arrayList.contains(this.f32756f)) {
                return false;
            }
        } else {
            ArrayList arrayList2 = this.f32757g;
            if (arrayList2 != null) {
                String str3 = iVar.f32756f;
                if (str3 == null) {
                    if (iVar.f32757g == null) {
                        return false;
                    }
                    int size = arrayList2.size();
                    boolean z10 = false;
                    for (int i10 = 0; i10 < size; i10++) {
                        z10 = iVar.f32757g.contains((String) this.f32757g.get(i10));
                        if (z10) {
                            break;
                        }
                    }
                    if (!z10) {
                        return false;
                    }
                } else if (!arrayList2.contains(str3)) {
                    return false;
                }
            }
        }
        String str4 = this.f28834d;
        if (str4 != null) {
            if (!str4.equals(iVar.f28834d)) {
                return false;
            }
        } else if (iVar.f28834d != null) {
            return false;
        }
        String str5 = this.f28831a;
        String str6 = iVar.f28831a;
        return str5 != null ? str5.equals(str6) : str6 == null;
    }

    @Override // hc.w
    public int hashCode() {
        String str = this.f28834d;
        if (str != null) {
            return str.hashCode();
        }
        String str2 = this.f28831a;
        if (str2 != null) {
            return str2.hashCode();
        }
        return 0;
    }

    public void o(ArrayList arrayList) {
        this.f32757g = arrayList;
    }

    public void p(String str) {
        this.f32756f = str;
        this.f32757g = null;
    }

    @Override // jc.b
    public String v() {
        return this.f32756f;
    }
}
