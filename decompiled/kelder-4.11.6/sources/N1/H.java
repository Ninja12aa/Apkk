package N1;

import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2589a;

    public /* synthetic */ H(int i5) {
        this.f2589a = i5;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String name) {
        boolean lambda$static$1;
        boolean isNormalPriorityEventFile;
        switch (this.f2589a) {
            case 0:
                return Pattern.matches("cpu[0-9]+", name);
            case 1:
                kotlin.jvm.internal.l.e(name, "name");
                Pattern compile = Pattern.compile(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3)));
                kotlin.jvm.internal.l.e(compile, "compile(...)");
                return compile.matcher(name).matches();
            case 2:
                kotlin.jvm.internal.l.e(name, "name");
                Pattern compile2 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1)));
                kotlin.jvm.internal.l.e(compile2, "compile(...)");
                return compile2.matcher(name).matches();
            case 3:
                kotlin.jvm.internal.l.e(name, "name");
                Pattern compile3 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1)));
                kotlin.jvm.internal.l.e(compile3, "compile(...)");
                return compile3.matcher(name).matches();
            case 4:
                kotlin.jvm.internal.l.e(name, "name");
                Pattern compile4 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1)));
                kotlin.jvm.internal.l.e(compile4, "compile(...)");
                return compile4.matcher(name).matches();
            case 5:
                lambda$static$1 = CrashlyticsReportPersistence.lambda$static$1(file, name);
                return lambda$static$1;
            default:
                isNormalPriorityEventFile = CrashlyticsReportPersistence.isNormalPriorityEventFile(file, name);
                return isNormalPriorityEventFile;
        }
    }
}
