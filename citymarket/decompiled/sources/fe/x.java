package fe;

import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
class x implements g0 {

    /* renamed from: a, reason: collision with root package name */
    private final Pattern f28010a = Pattern.compile("_");

    private Locale c(String[] strArr) {
        String[] strArr2 = {"", "", ""};
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 < strArr.length) {
                strArr2[i10] = strArr[i10];
            }
        }
        return new Locale(strArr2[0], strArr2[1], strArr2[2]);
    }

    @Override // fe.g0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Locale a(String str) {
        String[] split = this.f28010a.split(str);
        if (split.length >= 1) {
            return c(split);
        }
        throw new w("Invalid locale %s", str);
    }
}
