package v6;

import java.io.File;
import org.springframework.core.io.ClassPathResource;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private File f34746a;

    /* renamed from: b, reason: collision with root package name */
    private ClassPathResource f34747b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f34748c;

    public m(File file) {
        this(file, false);
    }

    public String a(String str) {
        return l6.v.f30553a.a(this.f34746a, h2.g.x1(str));
    }

    public m(File file, boolean z10) {
        if (h2.c.b().i() && !file.exists() && !file.getPath().equals("")) {
            this.f34747b = new ClassPathResource(file.getPath());
        }
        this.f34746a = file;
        this.f34748c = z10;
    }
}
