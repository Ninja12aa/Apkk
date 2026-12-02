package j$.time;

import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f12127a;
    private static final long serialVersionUID = 8352817235686L;

    public abstract j$.time.zone.f B();

    public abstract void F(DataOutput dataOutput);

    public abstract String getId();

    static {
        Map.Entry[] entryArr = {j$.com.android.tools.r8.a.B("ACT", "Australia/Darwin"), j$.com.android.tools.r8.a.B("AET", "Australia/Sydney"), j$.com.android.tools.r8.a.B("AGT", "America/Argentina/Buenos_Aires"), j$.com.android.tools.r8.a.B("ART", "Africa/Cairo"), j$.com.android.tools.r8.a.B("AST", "America/Anchorage"), j$.com.android.tools.r8.a.B("BET", "America/Sao_Paulo"), j$.com.android.tools.r8.a.B("BST", "Asia/Dhaka"), j$.com.android.tools.r8.a.B("CAT", "Africa/Harare"), j$.com.android.tools.r8.a.B("CNT", "America/St_Johns"), j$.com.android.tools.r8.a.B("CST", "America/Chicago"), j$.com.android.tools.r8.a.B("CTT", "Asia/Shanghai"), j$.com.android.tools.r8.a.B("EAT", "Africa/Addis_Ababa"), j$.com.android.tools.r8.a.B("ECT", "Europe/Paris"), j$.com.android.tools.r8.a.B("IET", "America/Indiana/Indianapolis"), j$.com.android.tools.r8.a.B("IST", "Asia/Kolkata"), j$.com.android.tools.r8.a.B("JST", "Asia/Tokyo"), j$.com.android.tools.r8.a.B("MIT", "Pacific/Apia"), j$.com.android.tools.r8.a.B("NET", "Asia/Yerevan"), j$.com.android.tools.r8.a.B("NST", "Pacific/Auckland"), j$.com.android.tools.r8.a.B("PLT", "Asia/Karachi"), j$.com.android.tools.r8.a.B("PNT", "America/Phoenix"), j$.com.android.tools.r8.a.B("PRT", "America/Puerto_Rico"), j$.com.android.tools.r8.a.B("PST", "America/Los_Angeles"), j$.com.android.tools.r8.a.B("SST", "Pacific/Guadalcanal"), j$.com.android.tools.r8.a.B("VST", "Asia/Ho_Chi_Minh"), j$.com.android.tools.r8.a.B("EST", "-05:00"), j$.com.android.tools.r8.a.B("MST", "-07:00"), j$.com.android.tools.r8.a.B("HST", "-10:00")};
        HashMap hashMap = new HashMap(28);
        for (int i6 = 0; i6 < 28; i6++) {
            Map.Entry entry = entryArr[i6];
            Object requireNonNull = Objects.requireNonNull(entry.getKey());
            if (hashMap.put(requireNonNull, Objects.requireNonNull(entry.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + requireNonNull);
            }
        }
        f12127a = Collections.unmodifiableMap(hashMap);
    }

    public static ZoneId systemDefault() {
        String id = TimeZone.getDefault().getID();
        Map map = f12127a;
        Objects.requireNonNull(id, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        Object obj = (String) map.get(id);
        if (obj == null) {
            obj = Objects.requireNonNull(id, "defaultObj");
        }
        return C((String) obj, true);
    }

    public static ZoneId D(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.f12132b != 0) {
            str = str.concat(zoneOffset.f12133c);
        }
        return new w(str, zoneOffset.B());
    }

    public static ZoneId C(String str, boolean z6) {
        Objects.requireNonNull(str, "zoneId");
        if (str.length() <= 1 || str.startsWith("+") || str.startsWith("-")) {
            return ZoneOffset.G(str);
        }
        if (str.startsWith("UTC") || str.startsWith("GMT")) {
            return E(str, 3, z6);
        }
        if (str.startsWith("UT")) {
            return E(str, 2, z6);
        }
        return w.G(str, z6);
    }

    public static ZoneId E(String str, int i6, boolean z6) {
        String substring = str.substring(0, i6);
        if (str.length() == i6) {
            return D(substring, ZoneOffset.UTC);
        }
        if (str.charAt(i6) != '+' && str.charAt(i6) != '-') {
            return w.G(str, z6);
        }
        try {
            ZoneOffset G = ZoneOffset.G(str.substring(i6));
            if (G == ZoneOffset.UTC) {
                return D(substring, G);
            }
            return D(substring, G);
        } catch (a e6) {
            throw new RuntimeException("Invalid ID for offset-based ZoneId: ".concat(str), e6);
        }
    }

    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != w.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return getId().equals(((ZoneId) obj).getId());
        }
        return false;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public String toString() {
        return getId();
    }

    private Object writeReplace() {
        return new r((byte) 7, this);
    }
}
