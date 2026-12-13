package n1;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import u7.AbstractC1330t;
import v0.C1383z;
import v0.InterfaceC1339B;
import y0.AbstractC1506a;

/* renamed from: n1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1004b implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final int f14336a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14337b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14338c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14339d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14340e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14341f;

    public C1004b(int i9, String str, String str2, String str3, boolean z8, int i10) {
        AbstractC1506a.c(i10 == -1 || i10 > 0);
        this.f14336a = i9;
        this.f14337b = str;
        this.f14338c = str2;
        this.f14339d = str3;
        this.f14340e = z8;
        this.f14341f = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1004b d(Map map) {
        boolean z8;
        int i9;
        List list;
        String str;
        List list2;
        String str2;
        List list3;
        String str3;
        List list4;
        boolean z9;
        List list5;
        int i10;
        List list6 = (List) map.get("icy-br");
        boolean z10 = true;
        int i11 = -1;
        if (list6 != null) {
            String str4 = (String) list6.get(0);
            try {
                i10 = Integer.parseInt(str4) * PipesIterator.DEFAULT_QUEUE_SIZE;
                if (i10 > 0) {
                    z8 = true;
                } else {
                    try {
                        AbstractC1506a.A("IcyHeaders", "Invalid bitrate: " + str4);
                        z8 = false;
                        i10 = -1;
                    } catch (NumberFormatException unused) {
                        AbstractC1330t.j("Invalid bitrate header: ", str4, "IcyHeaders");
                        z8 = false;
                        i9 = i10;
                        list = (List) map.get("icy-genre");
                        if (list == null) {
                        }
                        list2 = (List) map.get("icy-name");
                        if (list2 == null) {
                        }
                        list3 = (List) map.get("icy-url");
                        if (list3 == null) {
                        }
                        list4 = (List) map.get("icy-pub");
                        if (list4 == null) {
                        }
                        list5 = (List) map.get("icy-metaint");
                        if (list5 != null) {
                        }
                        int i12 = i11;
                        if (z8) {
                        }
                    }
                }
            } catch (NumberFormatException unused2) {
                i10 = -1;
            }
            i9 = i10;
        } else {
            z8 = false;
            i9 = -1;
        }
        list = (List) map.get("icy-genre");
        if (list == null) {
            str = (String) list.get(0);
            z8 = true;
        } else {
            str = null;
        }
        list2 = (List) map.get("icy-name");
        if (list2 == null) {
            str2 = (String) list2.get(0);
            z8 = true;
        } else {
            str2 = null;
        }
        list3 = (List) map.get("icy-url");
        if (list3 == null) {
            str3 = (String) list3.get(0);
            z8 = true;
        } else {
            str3 = null;
        }
        list4 = (List) map.get("icy-pub");
        if (list4 == null) {
            z9 = ((String) list4.get(0)).equals("1");
            z8 = true;
        } else {
            z9 = false;
        }
        list5 = (List) map.get("icy-metaint");
        if (list5 != null) {
            String str5 = (String) list5.get(0);
            try {
                int parseInt = Integer.parseInt(str5);
                if (parseInt > 0) {
                    i11 = parseInt;
                } else {
                    try {
                        AbstractC1506a.A("IcyHeaders", "Invalid metadata interval: " + str5);
                        z10 = z8;
                    } catch (NumberFormatException unused3) {
                        i11 = parseInt;
                        AbstractC1330t.j("Invalid metadata interval: ", str5, "IcyHeaders");
                        int i122 = i11;
                        if (z8) {
                        }
                    }
                }
                z8 = z10;
            } catch (NumberFormatException unused4) {
            }
        }
        int i1222 = i11;
        if (z8) {
            return new C1004b(i9, str, str2, str3, z9, i1222);
        }
        return null;
    }

    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        String str = this.f14338c;
        if (str != null) {
            c1383z.f17038x = str;
        }
        String str2 = this.f14337b;
        if (str2 != null) {
            c1383z.f17037w = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1004b.class == obj.getClass()) {
            C1004b c1004b = (C1004b) obj;
            if (this.f14336a == c1004b.f14336a && Objects.equals(this.f14337b, c1004b.f14337b) && Objects.equals(this.f14338c, c1004b.f14338c) && Objects.equals(this.f14339d, c1004b.f14339d) && this.f14340e == c1004b.f14340e && this.f14341f == c1004b.f14341f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = (527 + this.f14336a) * 31;
        String str = this.f14337b;
        int hashCode = (i9 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14338c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14339d;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f14340e ? 1 : 0)) * 31) + this.f14341f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f14338c + "\", genre=\"" + this.f14337b + "\", bitrate=" + this.f14336a + ", metadataInterval=" + this.f14341f;
    }
}
