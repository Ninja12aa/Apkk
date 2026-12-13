package a1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o1.C1027e;
import v0.C1340C;
import v0.InterfaceC1339B;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f8400c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f8401a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f8402b = -1;

    public final boolean a(String str) {
        Matcher matcher = f8400c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = AbstractC1527v.f17731a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f8401a = parseInt;
            this.f8402b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(C1340C c1340c) {
        int i9 = 0;
        while (true) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            if (i9 >= interfaceC1339BArr.length) {
                return;
            }
            InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i9];
            if (interfaceC1339B instanceof C1027e) {
                C1027e c1027e = (C1027e) interfaceC1339B;
                if ("iTunSMPB".equals(c1027e.f14514c) && a(c1027e.f14515d)) {
                    return;
                }
            } else if (interfaceC1339B instanceof o1.l) {
                o1.l lVar = (o1.l) interfaceC1339B;
                if ("com.apple.iTunes".equals(lVar.f14527b) && "iTunSMPB".equals(lVar.f14528c) && a(lVar.f14529d)) {
                    return;
                }
            } else {
                continue;
            }
            i9++;
        }
    }
}
