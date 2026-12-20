package y3;

/* loaded from: classes.dex */
abstract class x {
    public static String a(String str, String str2) {
        String str3;
        str.hashCode();
        if (!str.equals("99/99/9999")) {
            str3 = str.equals("99/99/99") ? "yy" : "yyyy";
            return str2.replaceFirst("[d]+", "dd").replaceFirst("[M]+", "MM");
        }
        str2 = str2.replaceFirst("[y]+", str3);
        return str2.replaceFirst("[d]+", "dd").replaceFirst("[M]+", "MM");
    }

    public static String b(String str, boolean z10) {
        char c10;
        StringBuilder sb2;
        int hashCode = str.hashCode();
        if (hashCode == -1155293429) {
            if (str.equals("99:99:99.999")) {
                c10 = 4;
            }
            c10 = 65535;
        } else if (hashCode == 1824) {
            if (str.equals("99")) {
                c10 = 0;
            }
            c10 = 65535;
        } else if (hashCode != 54396346) {
            if (hashCode == 1318930656 && str.equals("99:99:99")) {
                c10 = 3;
            }
            c10 = 65535;
        } else {
            if (str.equals("99:99")) {
                c10 = 1;
            }
            c10 = 65535;
        }
        String str2 = c10 != 0 ? c10 != 3 ? c10 != 4 ? ":mm" : ":mm:ss.SSS" : ":mm:ss" : "";
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("HH");
        } else {
            sb2 = new StringBuilder();
            sb2.append("hh");
            sb2.append(str2);
            str2 = " a";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
