package Y6;

import org.json.JSONObject;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f8091a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8092b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8093c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8094d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8095e;

    public n(String str, int i9, int i10, int i11, int i12) {
        if (!(i9 == -1 && i10 == -1) && (i9 < 0 || i10 < 0)) {
            throw new IndexOutOfBoundsException(AbstractC1330t.b("invalid selection: (", i9, ", ", i10, ")"));
        }
        if (!(i11 == -1 && i12 == -1) && (i11 < 0 || i11 > i12)) {
            throw new IndexOutOfBoundsException(AbstractC1330t.b("invalid composing range: (", i11, ", ", i12, ")"));
        }
        if (i12 > str.length()) {
            throw new IndexOutOfBoundsException(h.e.i(i11, "invalid composing start: "));
        }
        if (i9 > str.length()) {
            throw new IndexOutOfBoundsException(h.e.i(i9, "invalid selection start: "));
        }
        if (i10 > str.length()) {
            throw new IndexOutOfBoundsException(h.e.i(i10, "invalid selection end: "));
        }
        this.f8091a = str;
        this.f8092b = i9;
        this.f8093c = i10;
        this.f8094d = i11;
        this.f8095e = i12;
    }

    public static n a(JSONObject jSONObject) {
        return new n(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}
