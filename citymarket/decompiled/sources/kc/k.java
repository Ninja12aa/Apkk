package kc;

import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    protected String f30300a;

    /* renamed from: b, reason: collision with root package name */
    protected String f30301b;

    /* renamed from: c, reason: collision with root package name */
    protected String f30302c;

    /* renamed from: d, reason: collision with root package name */
    protected InputStream f30303d;

    /* renamed from: e, reason: collision with root package name */
    protected Reader f30304e;

    /* renamed from: f, reason: collision with root package name */
    protected String f30305f;

    public k(String str, String str2, String str3) {
        this.f30300a = str;
        this.f30301b = str2;
        this.f30302c = str3;
    }

    public String a() {
        return this.f30302c;
    }

    public InputStream b() {
        return this.f30303d;
    }

    public Reader c() {
        return this.f30304e;
    }

    public String d() {
        return this.f30305f;
    }

    public String e() {
        return this.f30300a;
    }

    public String f() {
        return this.f30301b;
    }

    public void g(InputStream inputStream) {
        this.f30303d = inputStream;
    }

    public void h(Reader reader) {
        this.f30304e = reader;
    }

    public void i(String str) {
        this.f30305f = str;
    }

    public void j(String str) {
        this.f30301b = str;
    }

    public k(String str, String str2, String str3, InputStream inputStream, String str4) {
        this.f30300a = str;
        this.f30301b = str2;
        this.f30302c = str3;
        this.f30303d = inputStream;
        this.f30305f = str4;
    }

    public k(String str, String str2, String str3, Reader reader, String str4) {
        this.f30300a = str;
        this.f30301b = str2;
        this.f30302c = str3;
        this.f30304e = reader;
        this.f30305f = str4;
    }
}
