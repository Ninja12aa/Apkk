package e3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class p0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f27179a;

    /* renamed from: b, reason: collision with root package name */
    private String f27180b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f27181c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f27182d = new ArrayList();

    public String a() {
        return this.f27179a;
    }

    public List b() {
        return this.f27182d;
    }

    public List c() {
        return this.f27181c;
    }

    public void d(String str) {
        this.f27179a = str;
    }

    public void setName(String str) {
        this.f27180b = str;
    }
}
