package S3;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h IDENTITY;
    public static final h LOWER_CASE_WITH_DASHES;
    public static final h LOWER_CASE_WITH_DOTS;
    public static final h LOWER_CASE_WITH_UNDERSCORES;
    public static final h UPPER_CAMEL_CASE;
    public static final h UPPER_CAMEL_CASE_WITH_SPACES;
    public static final h UPPER_CASE_WITH_UNDERSCORES;

    static {
        h hVar = new h() { // from class: S3.a
            @Override // S3.h
            public final String b(Field field) {
                return field.getName();
            }
        };
        IDENTITY = hVar;
        h hVar2 = new h() { // from class: S3.b
            @Override // S3.h
            public final String b(Field field) {
                return h.c(field.getName());
            }
        };
        UPPER_CAMEL_CASE = hVar2;
        h hVar3 = new h() { // from class: S3.c
            @Override // S3.h
            public final String b(Field field) {
                return h.c(h.a(field.getName(), ' '));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = hVar3;
        h hVar4 = new h() { // from class: S3.d
            @Override // S3.h
            public final String b(Field field) {
                return h.a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        UPPER_CASE_WITH_UNDERSCORES = hVar4;
        h hVar5 = new h() { // from class: S3.e
            @Override // S3.h
            public final String b(Field field) {
                return h.a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = hVar5;
        h hVar6 = new h() { // from class: S3.f
            @Override // S3.h
            public final String b(Field field) {
                return h.a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = hVar6;
        h hVar7 = new h() { // from class: S3.g
            @Override // S3.h
            public final String b(Field field) {
                return h.a(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = hVar7;
        $VALUES = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7};
    }

    public static String a(String str, char c6) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(c6);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length();
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            char charAt = str.charAt(i6);
            if (Character.isLetter(charAt)) {
                if (!Character.isUpperCase(charAt)) {
                    char upperCase = Character.toUpperCase(charAt);
                    if (i6 == 0) {
                        return upperCase + str.substring(1);
                    }
                    return str.substring(0, i6) + upperCase + str.substring(i6 + 1);
                }
            } else {
                i6++;
            }
        }
        return str;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    public abstract String b(Field field);
}
