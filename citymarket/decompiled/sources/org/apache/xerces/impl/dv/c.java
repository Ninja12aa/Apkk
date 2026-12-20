package org.apache.xerces.impl.dv;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes3.dex */
public abstract class c extends Exception {

    /* renamed from: a, reason: collision with root package name */
    protected final String f32441a;

    /* renamed from: b, reason: collision with root package name */
    protected final Object[] f32442b;

    public c(String str, Object[] objArr) {
        super(str);
        this.f32441a = str;
        this.f32442b = objArr;
    }

    public Object[] a() {
        return this.f32442b;
    }

    public String b() {
        return this.f32441a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ResourceBundle bundle = ResourceBundle.getBundle("org.apache.xerces.impl.msg.XMLSchemaMessages");
        if (bundle == null) {
            throw new MissingResourceException("Property file not found!", "org.apache.xerces.impl.msg.XMLSchemaMessages", this.f32441a);
        }
        String string = bundle.getString(this.f32441a);
        if (string == null) {
            throw new MissingResourceException(bundle.getString("BadMessageKey"), "org.apache.xerces.impl.msg.XMLSchemaMessages", this.f32441a);
        }
        Object[] objArr = this.f32442b;
        if (objArr == null) {
            return string;
        }
        try {
            return MessageFormat.format(string, objArr);
        } catch (Exception unused) {
            return bundle.getString("FormatFailed") + " " + bundle.getString(this.f32441a);
        }
    }
}
