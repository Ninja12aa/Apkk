package f5;

import B.AbstractC0025m0;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0976Q {

    /* renamed from: a, reason: collision with root package name */
    public final String f7532a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7533b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7534c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7535d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7536e;

    public C0976Q(String str, int i6, int i7, int i8, int i9) {
        if ((i6 == -1 && i7 == -1) || (i6 >= 0 && i7 >= 0)) {
            if ((i8 == -1 && i9 == -1) || (i8 >= 0 && i8 <= i9)) {
                if (i9 <= str.length()) {
                    if (i6 <= str.length()) {
                        if (i7 <= str.length()) {
                            this.f7532a = str;
                            this.f7533b = i6;
                            this.f7534c = i7;
                            this.f7535d = i8;
                            this.f7536e = i9;
                            return;
                        }
                        throw new IndexOutOfBoundsException(AbstractC0025m0.i(i7, "invalid selection end: "));
                    }
                    throw new IndexOutOfBoundsException(AbstractC0025m0.i(i6, "invalid selection start: "));
                }
                throw new IndexOutOfBoundsException(AbstractC0025m0.i(i8, "invalid composing start: "));
            }
            throw new IndexOutOfBoundsException("invalid composing range: (" + i8 + ", " + i9 + ")");
        }
        throw new IndexOutOfBoundsException("invalid selection: (" + i6 + ", " + i7 + ")");
    }

    public static C0976Q a(JSONObject jSONObject) {
        return new C0976Q(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}
