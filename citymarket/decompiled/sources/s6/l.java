package s6;

import java.util.Vector;

/* loaded from: classes.dex */
public class l extends Vector implements h {

    /* renamed from: a, reason: collision with root package name */
    m9.c f33951a = new m9.c();

    /* renamed from: b, reason: collision with root package name */
    final byte f33952b = 1;

    /* renamed from: c, reason: collision with root package name */
    final byte f33953c = 0;

    /* renamed from: d, reason: collision with root package name */
    final String f33954d = "SuccessfullyAdded";

    /* renamed from: e, reason: collision with root package name */
    final String f33955e = "SuccessfullyUpdated";

    /* renamed from: f, reason: collision with root package name */
    final String f33956f = "SuccessfullyDeleted";

    /* renamed from: g, reason: collision with root package name */
    private short f33957g = 1;

    public void A() {
        this.f33951a = new m9.c();
        for (int i10 = 0; i10 < t(); i10++) {
            l(elementAt(i10));
        }
    }

    @Override // s6.h
    public void FromJSONObject(m9.b bVar) {
    }

    @Override // s6.h, s6.i
    public Object GetJSONObject() {
        A();
        return this.f33951a;
    }

    public void l(Object obj) {
        m9.c cVar;
        Object obj2;
        if (obj instanceof h) {
            cVar = this.f33951a;
            obj2 = ((h) obj).GetJSONObject();
        } else {
            cVar = this.f33951a;
            obj2 = obj.toString();
        }
        cVar.n(obj2);
    }

    public void m(String str, int i10, String str2) {
        addElement(new k(str, "", i10, str2));
    }

    public void o(String str, int i10, String str2, boolean z10) {
        addElement(new k(str, "", i10, str2, z10));
    }

    public void q(String str, String str2, int i10, String str3) {
        addElement(new k(str, str2, i10, str3));
    }

    public void s(String str, String str2, int i10, String str3, boolean z10) {
        addElement(new k(str, str2, i10, str3, z10));
    }

    public int t() {
        return size();
    }

    public String x(int i10) {
        return ((k) elementAt(i10 - 1)).c();
    }

    public short y(int i10) {
        return (short) ((k) elementAt(i10 - 1)).e();
    }

    public void z() {
        removeAllElements();
    }

    @Override // s6.h
    public Object GetJSONObject(boolean z10) {
        return GetJSONObject();
    }
}
