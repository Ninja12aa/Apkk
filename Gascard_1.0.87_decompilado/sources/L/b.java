package L;

import B.L0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f1698a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1699b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f1700c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f1701d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f1702e;

    /* renamed from: f, reason: collision with root package name */
    public final T.e f1703f;

    /* renamed from: g, reason: collision with root package name */
    public final L0 f1704g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1705h;

    /* renamed from: i, reason: collision with root package name */
    public final j f1706i;
    public final j j;

    public b(LinkedHashSet linkedHashSet, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, T.e eVar, L0 l02, HashMap hashMap, j jVar, j jVar2) {
        G5.i.f("primaryStreamSpecResult", jVar);
        this.f1698a = linkedHashSet;
        this.f1699b = arrayList;
        this.f1700c = arrayList2;
        this.f1701d = arrayList3;
        this.f1702e = arrayList4;
        this.f1703f = eVar;
        this.f1704g = l02;
        this.f1705h = hashMap;
        this.f1706i = jVar;
        this.j = jVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!this.f1698a.equals(bVar.f1698a) || !this.f1699b.equals(bVar.f1699b) || !this.f1700c.equals(bVar.f1700c) || !this.f1701d.equals(bVar.f1701d) || !this.f1702e.equals(bVar.f1702e) || !G5.i.a(this.f1703f, bVar.f1703f) || !G5.i.a(this.f1704g, bVar.f1704g) || !this.f1705h.equals(bVar.f1705h) || !G5.i.a(this.f1706i, bVar.f1706i) || !G5.i.a(this.j, bVar.j)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f1702e.hashCode() + ((this.f1701d.hashCode() + ((this.f1700c.hashCode() + ((this.f1699b.hashCode() + (this.f1698a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        int i6 = 0;
        T.e eVar = this.f1703f;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i7 = (hashCode3 + hashCode) * 31;
        L0 l02 = this.f1704g;
        if (l02 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l02.hashCode();
        }
        int hashCode4 = (this.f1706i.hashCode() + ((this.f1705h.hashCode() + ((i7 + hashCode2) * 31)) * 31)) * 31;
        j jVar = this.j;
        if (jVar != null) {
            i6 = jVar.hashCode();
        }
        return hashCode4 + i6;
    }

    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.f1698a + ", cameraUseCases=" + this.f1699b + ", cameraUseCasesToAttach=" + this.f1700c + ", cameraUseCasesToKeep=" + this.f1701d + ", cameraUseCasesToDetach=" + this.f1702e + ", streamSharing=" + this.f1703f + ", placeholderForExtensions=" + this.f1704g + ", useCaseConfigs=" + this.f1705h + ", primaryStreamSpecResult=" + this.f1706i + ", secondaryStreamSpecResult=" + this.j + ')';
    }
}
