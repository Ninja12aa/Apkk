package com.genexuscore.genexus.sd.media;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtAudioPlayerSettings extends c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f8287l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8288a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8289b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8290c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8291d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8292e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8293f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8294g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8295h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8296i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8297j;

    /* renamed from: k, reason: collision with root package name */
    protected p f8298k;

    public SdtAudioPlayerSettings() {
        this(new u0(SdtAudioPlayerSettings.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8287l.get(str);
    }

    public p getgxTv_SdtAudioPlayerSettings_Customactions() {
        if (this.f8298k == null) {
            this.f8298k = new p(SdtAudioPlayerCustomAction.class, "AudioPlayerCustomAction", "GeneXus", this.remoteHandle);
        }
        this.f8289b = (byte) 0;
        this.f8288a = (byte) 0;
        return this.f8298k;
    }

    public boolean getgxTv_SdtAudioPlayerSettings_Customactions_IsNull() {
        return this.f8298k == null;
    }

    public byte getgxTv_SdtAudioPlayerSettings_Customactions_N() {
        return this.f8289b;
    }

    public boolean getgxTv_SdtAudioPlayerSettings_Supportsfavorite() {
        return this.f8293f;
    }

    public boolean getgxTv_SdtAudioPlayerSettings_Supportsrepeat() {
        return this.f8294g;
    }

    public boolean getgxTv_SdtAudioPlayerSettings_Supportsshuffle() {
        return this.f8295h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8288a = (byte) 1;
        this.f8289b = (byte) 1;
        this.f8292e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8297j = false;
        this.f8292e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8291d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8292e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8290c = (short) 0;
                this.f8296i = false;
                if (d0.strcmp2(jVar.h0(), "SupportsFavorite")) {
                    this.f8293f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8296i = true;
                    if (t02 > 0) {
                        this.f8290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SupportsRepeat")) {
                    this.f8294g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8296i = true;
                    if (t02 > 0) {
                        this.f8290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SupportsShuffle")) {
                    this.f8295h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8296i = true;
                    if (t02 > 0) {
                        this.f8290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CustomActions")) {
                    if (this.f8298k == null) {
                        this.f8298k = new p(SdtAudioPlayerCustomAction.class, "AudioPlayerCustomAction", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8298k.T(jVar, "CustomActions", "CustomAction");
                    }
                    this.f8296i = true;
                    if (t02 > 0) {
                        this.f8290c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "CustomActions")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8296i) {
                    this.f8290c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8291d = (short) (this.f8291d + 1);
                if (this.f8290c == 0 || this.f8297j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8292e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8291d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAudioPlayerSettings_Customactions(p pVar) {
        this.f8289b = (byte) 0;
        this.f8288a = (byte) 0;
        this.f8298k = pVar;
    }

    public void setgxTv_SdtAudioPlayerSettings_Customactions_SetNull() {
        this.f8289b = (byte) 1;
        this.f8298k = null;
    }

    public void setgxTv_SdtAudioPlayerSettings_Supportsfavorite(boolean z10) {
        this.f8288a = (byte) 0;
        this.f8293f = z10;
    }

    public void setgxTv_SdtAudioPlayerSettings_Supportsrepeat(boolean z10) {
        this.f8288a = (byte) 0;
        this.f8294g = z10;
    }

    public void setgxTv_SdtAudioPlayerSettings_Supportsshuffle(boolean z10) {
        this.f8288a = (byte) 0;
        this.f8295h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "AudioPlayerSettings";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("SupportsFavorite", d0.booltostr(this.f8293f));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("SupportsRepeat", d0.booltostr(this.f8294g));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("SupportsShuffle", d0.booltostr(this.f8295h));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8298k != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8298k.f0(kVar, "CustomActions", str3, "CustomAction", str3);
        }
        kVar.t();
    }

    public SdtAudioPlayerSettings(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAudioPlayerSettings");
        this.f8298k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAudioPlayerSettings(u0 u0Var) {
        super(u0Var, "SdtAudioPlayerSettings");
        this.f8298k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("SupportsFavorite", Boolean.valueOf(this.f8293f), false, false);
        AddObjectProperty("SupportsRepeat", Boolean.valueOf(this.f8294g), false, false);
        AddObjectProperty("SupportsShuffle", Boolean.valueOf(this.f8295h), false, false);
        p pVar = this.f8298k;
        if (pVar != null) {
            AddObjectProperty("CustomActions", pVar, false, false);
        }
    }
}
