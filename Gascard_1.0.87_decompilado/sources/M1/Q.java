package M1;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class Q implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2022a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f2022a) {
            case 0:
                return Pattern.matches("cpu[0-9]+", str);
            case 1:
                G5.i.e("name", str);
                Pattern compile = Pattern.compile(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3)));
                G5.i.e("compile(...)", compile);
                return compile.matcher(str).matches();
            case 2:
                G5.i.e("name", str);
                Pattern compile2 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1)));
                G5.i.e("compile(...)", compile2);
                return compile2.matcher(str).matches();
            case 3:
                G5.i.e("name", str);
                Pattern compile3 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1)));
                G5.i.e("compile(...)", compile3);
                return compile3.matcher(str).matches();
            case 4:
                G5.i.e("name", str);
                Pattern compile4 = Pattern.compile(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1)));
                G5.i.e("compile(...)", compile4);
                return compile4.matcher(str).matches();
            default:
                return str.endsWith(".envelope");
        }
    }
}
