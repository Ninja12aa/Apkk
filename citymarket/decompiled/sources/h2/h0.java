package h2;

import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    static int f28505a;

    /* renamed from: b, reason: collision with root package name */
    static String f28506b;

    public static int GetLastErrCode() {
        return f28505a;
    }

    public static String GetLastErrDescription() {
        return f28506b;
    }

    public static boolean IsMatch(String str, String str2) {
        a();
        try {
            return (str.indexOf(g.v1()) > 0 ? Pattern.compile(str2, 8) : l6.v.f30577y ? Pattern.compile(str2, 256) : Pattern.compile(str2)).matcher(str).find();
        } catch (PatternSyntaxException e10) {
            b(1, e10.getMessage());
            return false;
        }
    }

    public static j0 Matches(String str, String str2) {
        j0 j0Var = new j0();
        try {
            a();
            Matcher matcher = (str.indexOf(g.v1()) > 0 ? Pattern.compile(str2, 8) : Pattern.compile(str2)).matcher(str);
            while (matcher.find()) {
                String group = matcher.group(0);
                s6.m mVar = new s6.m();
                for (int i10 = 1; i10 <= matcher.groupCount(); i10++) {
                    mVar.b(matcher.group(i10) == null ? "" : matcher.group(i10));
                }
                j0Var.add(new i0(group, mVar));
            }
            return j0Var;
        } catch (PatternSyntaxException e10) {
            b(1, e10.getMessage());
            return j0Var;
        }
    }

    public static String Replace(String str, String str2, String str3) {
        a();
        try {
            return (str.indexOf(g.v1()) > 0 ? Pattern.compile(str2, 8) : Pattern.compile(str2)).matcher(str).replaceAll(str3);
        } catch (PatternSyntaxException e10) {
            b(1, e10.getMessage());
            return str;
        }
    }

    public static Vector<String> Split(String str, String str2) {
        Vector<String> vector = new Vector<>();
        a();
        try {
            String[] split = (str.indexOf(g.v1()) > 0 ? Pattern.compile(str2, 8) : Pattern.compile(str2)).split(str);
            for (String str3 : split) {
                vector.addElement(str3);
            }
            return vector;
        } catch (PatternSyntaxException e10) {
            b(1, e10.getMessage());
            return vector;
        }
    }

    static void a() {
        f28505a = 0;
        f28506b = "";
    }

    static void b(int i10, String str) {
        f28505a = i10;
        f28506b = str;
    }
}
