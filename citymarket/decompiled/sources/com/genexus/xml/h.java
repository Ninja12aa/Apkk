package com.genexus.xml;

import java.util.Stack;
import java.util.Vector;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    Vector f7838a = new Vector();

    /* renamed from: b, reason: collision with root package name */
    Stack f7839b = new Stack();

    h() {
    }

    void a(Object obj) {
        this.f7838a.addElement(obj);
    }

    void b(Object obj) {
        this.f7839b.push(obj);
    }

    Object c() {
        if (this.f7839b.empty()) {
            return null;
        }
        return this.f7839b.pop();
    }
}
