package j4;

import com.google.gson.FieldNamingStrategy;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b implements FieldNamingStrategy {

    /* renamed from: b, reason: collision with root package name */
    public static final b f12995b;

    /* renamed from: e, reason: collision with root package name */
    public static final b f12996e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f12997f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f12998g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f12999h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f13000i;

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ b[] f13001j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum a extends b {
        a(String str, int i6) {
            super(str, i6, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f12995b = aVar;
        b bVar = new b("UPPER_CAMEL_CASE", 1) { // from class: j4.b.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.FieldNamingStrategy
            public String a(Field field) {
                return b.c(field.getName());
            }
        };
        f12996e = bVar;
        b bVar2 = new b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: j4.b.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.FieldNamingStrategy
            public String a(Field field) {
                return b.c(b.b(field.getName(), " "));
            }
        };
        f12997f = bVar2;
        b bVar3 = new b("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: j4.b.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.FieldNamingStrategy
            public String a(Field field) {
                return b.b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        f12998g = bVar3;
        b bVar4 = new b("LOWER_CASE_WITH_DASHES", 4) { // from class: j4.b.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.FieldNamingStrategy
            public String a(Field field) {
                return b.b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f12999h = bVar4;
        b bVar5 = new b("LOWER_CASE_WITH_DOTS", 5) { // from class: j4.b.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.FieldNamingStrategy
            public String a(Field field) {
                return b.b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        f13000i = bVar5;
        f13001j = new b[]{aVar, bVar, bVar2, bVar3, bVar4, bVar5};
    }

    private b(String str, int i6) {
    }

    static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    static String c(String str) {
        int length = str.length() - 1;
        int i6 = 0;
        while (!Character.isLetter(str.charAt(i6)) && i6 < length) {
            i6++;
        }
        char charAt = str.charAt(i6);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i6 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i6) + upperCase + str.substring(i6 + 1);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f13001j.clone();
    }

    /* synthetic */ b(String str, int i6, a aVar) {
        this(str, i6);
    }
}
