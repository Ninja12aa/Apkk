package u6;

import java.io.File;
import org.apache.commons.io.FileUtils;

/* loaded from: classes.dex */
public class e implements l6.d {
    @Override // l6.d
    public String a(File file, String str) {
        return FileUtils.readFileToString(file);
    }
}
