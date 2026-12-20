package g3;

import com.google.android.gms.auth.api.credentials.CredentialsApi;
import g3.q;
import java.util.Calendar;
import java.util.HashMap;

/* loaded from: classes.dex */
public class g extends h {
    public g(t3.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r11.contains("-") != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q.b b(String str) {
        String str2;
        int i10;
        String[] split;
        if (!x3.v.d(str)) {
            return q.b.f28082e;
        }
        if (!str.startsWith("#") || !str.endsWith("#")) {
            return q.b.f28082e;
        }
        q.a aVar = q.a.UNKNOWN;
        String substring = str.substring(1, str.length() - 1);
        int indexOf = substring.indexOf(" ");
        if (indexOf != -1) {
            str2 = substring.substring(0, indexOf);
            substring = substring.substring(indexOf + 1, substring.length());
        } else {
            str2 = null;
        }
        String str3 = str2;
        str2 = substring;
        substring = str3;
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        if (x3.v.d(substring)) {
            String[] split2 = substring.split("-", -1);
            aVar = q.a.DATE;
            if (split2.length > 0) {
                int t10 = u3.g0.f34473r.t(split2[0], 0);
                if (t10 < 100) {
                    t10 += CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
                }
                calendar.set(1, t10);
            }
            if (split2.length > 1) {
                calendar.set(2, u3.g0.f34473r.t(split2[1], 1) - 1);
            }
            if (split2.length > 2) {
                calendar.set(5, u3.g0.f34473r.t(split2[2], 1));
            }
        }
        if (x3.v.d(str2)) {
            aVar = aVar == q.a.DATE ? q.a.DATETIME : q.a.TIME;
            String substring2 = str2.substring(str2.length() - 1);
            if (substring2.equalsIgnoreCase("A") || substring2.equalsIgnoreCase("P")) {
                str2 = str2.substring(0, str2.length() - 1);
                if (substring2.equalsIgnoreCase("P")) {
                    i10 = 12;
                    split = str2.split(":", -1);
                    if (split.length > 0) {
                        calendar.set(10, u3.g0.f34473r.t(split[0], 0) + i10);
                    }
                    if (split.length > 1) {
                        calendar.set(12, u3.g0.f34473r.t(split[1], 0));
                    }
                    if (split.length > 2) {
                        calendar.set(13, u3.g0.f34473r.t(split[1], 0));
                    }
                }
            }
            i10 = 0;
            split = str2.split(":", -1);
            if (split.length > 0) {
            }
            if (split.length > 1) {
            }
            if (split.length > 2) {
            }
        }
        return new q.b(aVar, calendar.getTime());
    }

    @Override // g3.h, g3.q
    public /* bridge */ /* synthetic */ void C(HashMap hashMap) {
        super.C(hashMap);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        return b(a());
    }

    @Override // g3.h, g3.q
    public /* bridge */ /* synthetic */ boolean U0() {
        return super.U0();
    }

    @Override // g3.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
