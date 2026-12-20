package com.genexuscore.genexus.sd;

import a2.a;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtPrinter extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8266a = new HashMap();

    public SdtPrinter() {
        this(new u0(SdtPrinter.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8266a.get(str);
    }

    public short getgxTv_SdtPrinter_Dpi() {
        return ((Number) a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "getDpi", null)).shortValue();
    }

    public String getgxTv_SdtPrinter_Printername() {
        return (String) a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "getPrinterName", null);
    }

    public short getgxTv_SdtPrinter_Width() {
        return ((Number) a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "getWidth", null)).shortValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        return (short) 1;
    }

    public void setgxTv_SdtPrinter_Dpi(short s10) {
        a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "setDpi", new Object[]{Short.valueOf(s10)});
    }

    public void setgxTv_SdtPrinter_Printername(String str) {
        a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "setPrinterName", new Object[]{str});
    }

    public void setgxTv_SdtPrinter_Width(short s10) {
        a.c("GeneXus.SD.Printer", "com.genexus.android.printer.PrinterAPIOffline", "setWidth", new Object[]{Short.valueOf(s10)});
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
    }

    public SdtPrinter(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPrinter");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPrinter(u0 u0Var) {
        super(u0Var, "SdtPrinter");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}
