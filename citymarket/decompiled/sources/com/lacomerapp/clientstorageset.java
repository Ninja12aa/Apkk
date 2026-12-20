package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class clientstorageset extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17776i;

    /* renamed from: j, reason: collision with root package name */
    private String f17777j;

    public clientstorageset(int i10) {
        super(i10, new u0(clientstorageset.class), "");
    }

    private void k(String str, String str2) {
        this.f17777j = str;
        this.f17776i = str2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k(PropertyTypeAPI.PROPERTY_KEY), hVar.k(PropertyTypeAPI.PROPERTY_VALUE));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2) {
        k(str, str2);
    }

    public void l() {
    }

    protected void m() {
        new SdtClientStorage(this.f28598a, this.f28599b).m(this.f17777j, this.f17776i);
        i();
    }

    public clientstorageset(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
