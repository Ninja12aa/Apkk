package J2;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3503a;

    public /* synthetic */ L(int i9) {
        this.f3503a = i9;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String name) {
        switch (this.f3503a) {
            case 0:
                return Pattern.matches("cpu[0-9]+", name);
            case 1:
                kotlin.jvm.internal.k.e(name, "name");
                Pattern compile = Pattern.compile(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3)));
                kotlin.jvm.internal.k.e(compile, "compile(...)");
                return compile.matcher(name).matches();
            case 2:
                kotlin.jvm.internal.k.e(name, "name");
                Pattern compile2 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1)));
                kotlin.jvm.internal.k.e(compile2, "compile(...)");
                return compile2.matcher(name).matches();
            case 3:
                kotlin.jvm.internal.k.e(name, "name");
                Pattern compile3 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1)));
                kotlin.jvm.internal.k.e(compile3, "compile(...)");
                return compile3.matcher(name).matches();
            default:
                kotlin.jvm.internal.k.e(name, "name");
                Pattern compile4 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1)));
                kotlin.jvm.internal.k.e(compile4, "compile(...)");
                return compile4.matcher(name).matches();
        }
    }
}
